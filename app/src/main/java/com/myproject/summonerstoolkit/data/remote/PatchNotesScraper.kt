package com.myproject.summonerstoolkit.data.remote

import android.util.Log
import com.myproject.summonerstoolkit.domain.model.HighlightType
import com.myproject.summonerstoolkit.domain.model.PatchHighlight
import com.myproject.summonerstoolkit.domain.model.PatchNote
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Scraper that fetches live patch notes from Riot's official website.
 * This ensures the app always has the most up-to-date patch information.
 */
@Singleton
class PatchNotesScraper @Inject constructor() {

    companion object {
        private const val TAG = "PatchNotesScraper"

        // Riot's patch notes pages
        private const val PATCH_NOTES_URL_TR = "https://www.leagueoflegends.com/tr-tr/news/game-updates/"
        private const val PATCH_NOTES_URL_EN = "https://www.leagueoflegends.com/en-us/news/game-updates/"
        private const val BASE_URL = "https://www.leagueoflegends.com"

        // Timeout settings
        private const val TIMEOUT_MS = 15000

        // User agent to avoid being blocked
        private const val USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
    }

    /**
     * Fetches the latest patch notes from Riot's website.
     * @param language "tr" for Turkish, "en" for English
     * @param limit Maximum number of patches to fetch
     */
    suspend fun fetchPatchNotes(
        language: String = "tr",
        limit: Int = 10
    ): List<PatchNote> = withContext(Dispatchers.IO) {
        try {
            val url = if (language == "tr") PATCH_NOTES_URL_TR else PATCH_NOTES_URL_EN
            Log.d(TAG, "Fetching patch notes from: $url")

            val document = Jsoup.connect(url)
                .userAgent(USER_AGENT)
                .timeout(TIMEOUT_MS)
                .get()

            parsePatchNotesList(document, language).take(limit)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to fetch patch notes", e)
            emptyList()
        }
    }

    /**
     * Fetches details for a specific patch note by URL.
     */
    suspend fun fetchPatchDetails(patchUrl: String): List<PatchHighlight> = withContext(Dispatchers.IO) {
        try {
            Log.d(TAG, "Fetching patch details from: $patchUrl")

            val document = Jsoup.connect(patchUrl)
                .userAgent(USER_AGENT)
                .timeout(TIMEOUT_MS)
                .get()

            parsePatchHighlights(document)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to fetch patch details", e)
            emptyList()
        }
    }

    private fun parsePatchNotesList(document: Document, language: String): List<PatchNote> {
        val patchNotes = mutableListOf<PatchNote>()

        // Riot's website uses article cards for news items
        // Try multiple selectors as the site structure may vary
        val articleSelectors = listOf(
            "a[href*=patch][href*=notes]",
            "article a[href*=patch]",
            ".style__Wrapper a[href*=patch]",
            "[data-testid='card'] a",
            ".sc-ebe41d08-0 a",
            "a[href*=yama]",  // Turkish "yama" = patch
            "a[href*=game-updates]"
        )

        for (selector in articleSelectors) {
            val articles = document.select(selector)
            if (articles.isNotEmpty()) {
                Log.d(TAG, "Found ${articles.size} articles with selector: $selector")

                for (article in articles) {
                    try {
                        val patchNote = parseArticleElement(article, language)
                        if (patchNote != null && isPatchNote(patchNote)) {
                            patchNotes.add(patchNote)
                        }
                    } catch (e: Exception) {
                        Log.w(TAG, "Failed to parse article", e)
                    }
                }

                if (patchNotes.isNotEmpty()) break
            }
        }

        // Remove duplicates based on URL
        return patchNotes.distinctBy { it.url }
    }

    private fun parseArticleElement(element: Element, language: String): PatchNote? {
        // Get the link URL
        val href = element.attr("href")
        val fullUrl = if (href.startsWith("http")) href else "$BASE_URL$href"

        // Skip if not a patch notes URL
        if (!isPatchNotesUrl(fullUrl)) return null

        // Try to get the title
        val title = element.select("h2, h3, .title, [class*=title]").firstOrNull()?.text()
            ?: element.text().takeIf { it.isNotBlank() && it.length < 100 }
            ?: return null

        // Try to get the image
        val imageUrl = element.select("img").firstOrNull()?.let { img ->
            img.attr("src").takeIf { it.isNotBlank() }
                ?: img.attr("data-src").takeIf { it.isNotBlank() }
        } ?: ""

        // Try to get the date
        val dateText = element.select("time, .date, [class*=date]").firstOrNull()?.text()
            ?: element.parent()?.select("time, .date")?.firstOrNull()?.text()
            ?: ""

        // Extract version from title or URL
        val version = extractVersion(title, fullUrl)

        // Try to get description
        val description = element.select("p, .description, [class*=desc]").firstOrNull()?.text()
            ?: generateDescription(title, language)

        return PatchNote(
            version = version,
            title = title,
            description = description,
            imageUrl = imageUrl,
            url = fullUrl,
            releaseDate = formatDate(dateText, language),
            highlights = emptyList() // Will be fetched separately if needed
        )
    }

    private fun isPatchNotesUrl(url: String): Boolean {
        val lowerUrl = url.lowercase()
        return (lowerUrl.contains("patch") && lowerUrl.contains("note")) ||
                lowerUrl.contains("yama") || // Turkish
                (lowerUrl.contains("game-updates") && (lowerUrl.contains("patch") || lowerUrl.contains("yama")))
    }

    private fun isPatchNote(patchNote: PatchNote): Boolean {
        val titleLower = patchNote.title.lowercase()
        return titleLower.contains("patch") ||
                titleLower.contains("yama") ||
                titleLower.contains("hotfix") ||
                patchNote.version.isNotBlank()
    }

    private fun extractVersion(title: String, url: String): String {
        // Try to extract version number from title
        // Patterns: "Patch 26.1", "Yama 26.S1.1", "26.1 Notes", etc.
        val patterns = listOf(
            Regex("""(\d+\.\d+\.\d+)"""),           // 26.1.1
            Regex("""(\d+\.S\d+\.\d+)"""),          // 26.S1.1
            Regex("""(\d+\.\d+)"""),                 // 26.1
            Regex("""[Pp]atch\s+(\d+\.\d+)"""),     // Patch 26.1
            Regex("""[Yy]ama\s+(\d+\.\d+)"""),      // Yama 26.1
            Regex("""(\d+)-(\d+)""")                 // 26-1 from URL
        )

        for (pattern in patterns) {
            pattern.find(title)?.let { match ->
                return match.groupValues[1]
            }
        }

        // Try URL
        for (pattern in patterns) {
            pattern.find(url)?.let { match ->
                return match.groupValues[1]
            }
        }

        return ""
    }

    private fun generateDescription(title: String, language: String): String {
        return if (language == "tr") {
            "League of Legends $title - Güncel değişiklikler ve denge ayarları."
        } else {
            "League of Legends $title - Latest changes and balance updates."
        }
    }

    private fun formatDate(dateText: String, language: String): String {
        if (dateText.isBlank()) {
            // Return current date if no date found
            val now = LocalDate.now()
            val formatter = if (language == "tr") {
                DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("tr", "TR"))
            } else {
                DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH)
            }
            return now.format(formatter)
        }
        return dateText
    }

    private fun parsePatchHighlights(document: Document): List<PatchHighlight> {
        val highlights = mutableListOf<PatchHighlight>()

        // Look for champion change sections
        val changeSelectors = listOf(
            ".patch-change-block",
            "[class*=champion-change]",
            ".change-detail",
            "h3:contains(Buff), h3:contains(Nerf), h3:contains(Champions)",
            "h2 + div"
        )

        // Parse buff/nerf sections
        document.select("h3, h4").forEach { header ->
            val headerText = header.text().lowercase()
            when {
                headerText.contains("buff") || headerText.contains("güçlendirme") -> {
                    parseChampionSection(header, HighlightType.BUFF, highlights)
                }
                headerText.contains("nerf") || headerText.contains("zayıflatma") -> {
                    parseChampionSection(header, HighlightType.NERF, highlights)
                }
                headerText.contains("adjust") || headerText.contains("ayar") -> {
                    parseChampionSection(header, HighlightType.ADJUST, highlights)
                }
            }
        }

        // If no structured highlights found, try to extract from content
        if (highlights.isEmpty()) {
            extractHighlightsFromContent(document, highlights)
        }

        return highlights.take(10) // Limit to top 10 highlights
    }

    private fun parseChampionSection(
        header: Element,
        type: HighlightType,
        highlights: MutableList<PatchHighlight>
    ) {
        // Get the next sibling elements until next header
        var sibling = header.nextElementSibling()
        while (sibling != null && !sibling.tagName().matches(Regex("h[1-4]"))) {
            val text = sibling.text()
            if (text.isNotBlank() && text.length < 200) {
                // Try to extract champion name
                val championName = extractChampionName(text)
                highlights.add(
                    PatchHighlight(
                        type = type,
                        championName = championName,
                        championId = championName?.replace(" ", "")?.replace("'", ""),
                        description = text
                    )
                )
            }
            sibling = sibling.nextElementSibling()
        }
    }

    private fun extractChampionName(text: String): String? {
        // Common champion names at the start of text
        val match = Regex("""^([A-Z][a-z']+(?:\s[A-Z][a-z']+)?)""").find(text)
        return match?.groupValues?.get(1)
    }

    private fun extractHighlightsFromContent(document: Document, highlights: MutableList<PatchHighlight>) {
        // Look for any text mentioning buffs/nerfs
        val content = document.select("article, .content, main").text()

        // Simple keyword extraction
        val keywords = listOf(
            "buffed" to HighlightType.BUFF,
            "nerfed" to HighlightType.NERF,
            "güçlendirildi" to HighlightType.BUFF,
            "zayıflatıldı" to HighlightType.NERF,
            "increased" to HighlightType.BUFF,
            "decreased" to HighlightType.NERF,
            "arttırıldı" to HighlightType.BUFF,
            "azaltıldı" to HighlightType.NERF
        )

        // This is a simplified extraction - real implementation would be more sophisticated
    }
}
