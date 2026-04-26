package com.myproject.summonerstoolkit.data.remote.scraper

import android.util.Log
import com.myproject.summonerstoolkit.data.remote.dto.RemoteProBuildDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteProBuildsDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Best-effort scraper for pro player builds. The HTML structure of probuilds.net
 * changes frequently — when it breaks, the curated Remote Config (pro_builds.json)
 * is still the primary source, so this only acts as a fallback.
 *
 * Selectors below match the public DOM at the time of writing. Update as needed.
 */
@Singleton
class ProBuildsScraper @Inject constructor() {

    companion object {
        private const val TAG = "ProBuildsScraper"
        private const val BASE_URL = "https://www.probuilds.net/"
        private const val USER_AGENT =
            "Mozilla/5.0 (Linux; Android 14; SummonersToolkit) AppleWebKit/537.36"
        private const val TIMEOUT_MS = 10_000
        private const val MAX_BUILDS = 30
    }

    suspend fun scrapeRecentBuilds(): RemoteProBuildsDto? = withContext(Dispatchers.IO) {
        try {
            val doc = Jsoup.connect(BASE_URL)
                .userAgent(USER_AGENT)
                .timeout(TIMEOUT_MS)
                .get()

            val builds = doc.select("div.match-row, tr.match-row").take(MAX_BUILDS).mapNotNull { row ->
                runCatching { parseRow(row) }.getOrNull()
            }
            if (builds.isEmpty()) {
                Log.w(TAG, "Scraper found no match rows; layout may have changed")
                return@withContext null
            }

            RemoteProBuildsDto(
                version = 0,
                gamePatch = doc.select("meta[name=patch]").attr("content").ifBlank { "live" },
                updatedAt = Instant.now().toString(),
                builds = builds
            )
        } catch (e: Exception) {
            Log.w(TAG, "Pro builds scraping failed", e)
            null
        }
    }

    private fun parseRow(row: org.jsoup.nodes.Element): RemoteProBuildDto? {
        val champion = row.select("[data-champion]").attr("data-champion").ifBlank { return null }
        val player = row.select(".player-name").text().ifBlank { "Unknown" }
        val team = row.select(".team-name").text().ifBlank { "—" }
        val region = row.select(".region-name").text().ifBlank { "—" }
        val result = row.select(".result").text().ifBlank { "—" }
        val role = row.select(".role").text().ifBlank { "—" }
        val kda = row.select(".kda").text().ifBlank { "0/0/0" }
        val items = row.select(".item[data-item-id]").map { it.attr("data-item-id") }
        val keystone = row.select(".rune-keystone").attr("data-rune").ifBlank { "—" }
        val primaryRune = row.select(".rune-primary").attr("data-rune").ifBlank { "—" }
        val secondaryRune = row.select(".rune-secondary").attr("data-rune").ifBlank { "—" }
        val summonerSpells = row.select(".summoner-spell").map { it.attr("data-spell") }
        val matchUrl = row.select("a.match-link").attr("abs:href").ifBlank { null }

        return RemoteProBuildDto(
            championId = champion,
            championName = champion,
            role = role,
            player = player,
            team = team,
            region = region,
            result = result,
            kda = kda,
            gameDurationMin = 0,
            itemIds = items,
            startingItems = emptyList(),
            runeKeystone = keystone,
            runePrimary = primaryRune,
            runeSecondary = secondaryRune,
            summonerSpells = summonerSpells,
            skillOrder = "",
            matchUrl = matchUrl,
            playedAt = null
        )
    }
}
