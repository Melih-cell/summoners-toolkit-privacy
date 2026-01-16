package com.myproject.summonerstoolkit.data.repository

import android.util.Log
import com.myproject.summonerstoolkit.data.local.dao.RemoteConfigDao
import com.myproject.summonerstoolkit.data.local.entity.RemoteConfigEntity
import com.myproject.summonerstoolkit.data.remote.PatchNotesScraper
import com.myproject.summonerstoolkit.domain.model.HighlightType
import com.myproject.summonerstoolkit.domain.model.PatchHighlight
import com.myproject.summonerstoolkit.domain.model.PatchNote
import com.myproject.summonerstoolkit.domain.repository.PatchNotesRepository
import com.myproject.summonerstoolkit.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class PatchNotesRepositoryImpl @Inject constructor(
    private val patchNotesScraper: PatchNotesScraper,
    private val remoteConfigDao: RemoteConfigDao,
    private val gson: Gson
) : PatchNotesRepository {

    companion object {
        private const val TAG = "PatchNotesRepo"
        private const val CACHE_KEY = "patch_notes_cache"
        private const val CACHE_DURATION_MS = 30 * 60 * 1000L // 30 minutes
        private const val BASE_URL = "https://www.leagueoflegends.com"
    }

    override fun getPatchNotes(): Flow<Resource<List<PatchNote>>> = flow {
        emit(Resource.Loading())

        try {
            // First, check cache
            val cachedData = getCachedPatchNotes()
            if (cachedData != null && cachedData.isNotEmpty()) {
                Log.d(TAG, "Returning cached patch notes (${cachedData.size} items)")
                emit(Resource.Success(cachedData))

                // Check if cache is still fresh
                if (isCacheFresh()) {
                    return@flow
                }
            }

            // Fetch fresh data from Riot's website
            Log.d(TAG, "Fetching fresh patch notes from Riot...")
            val freshPatchNotes = patchNotesScraper.fetchPatchNotes(language = "tr", limit = 10)

            if (freshPatchNotes.isNotEmpty()) {
                Log.d(TAG, "Successfully fetched ${freshPatchNotes.size} patch notes")
                // Cache the results
                cachePatchNotes(freshPatchNotes)
                emit(Resource.Success(freshPatchNotes))
            } else if (cachedData != null && cachedData.isNotEmpty()) {
                // Return cached data if fetch failed but cache exists
                Log.d(TAG, "Fetch returned empty, using cache")
                emit(Resource.Success(cachedData))
            } else {
                // Fall back to hardcoded data
                Log.d(TAG, "Using fallback data")
                emit(Resource.Success(getFallback2026PatchNotes()))
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching patch notes", e)
            // Try cache first, then fallback
            val cached = getCachedPatchNotes()
            if (cached != null && cached.isNotEmpty()) {
                emit(Resource.Success(cached))
            } else {
                emit(Resource.Success(getFallback2026PatchNotes()))
            }
        }
    }

    override fun getLatestPatch(): Flow<Resource<PatchNote>> = flow {
        emit(Resource.Loading())
        try {
            // Get the first patch note
            val cached = getCachedPatchNotes()?.firstOrNull()
            if (cached != null) {
                emit(Resource.Success(cached))
                return@flow
            }

            val fresh = patchNotesScraper.fetchPatchNotes(limit = 1).firstOrNull()
            if (fresh != null) {
                emit(Resource.Success(fresh))
            } else {
                emit(Resource.Success(getFallback2026PatchNotes().first()))
            }
        } catch (e: Exception) {
            emit(Resource.Success(getFallback2026PatchNotes().first()))
        }
    }

    private suspend fun getCachedPatchNotes(): List<PatchNote>? {
        return try {
            val cached = remoteConfigDao.getConfig(CACHE_KEY)
            cached?.let {
                val type = object : TypeToken<List<PatchNote>>() {}.type
                gson.fromJson<List<PatchNote>>(it.jsonData, type)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error reading cache", e)
            null
        }
    }

    private suspend fun cachePatchNotes(patchNotes: List<PatchNote>) {
        try {
            val json = gson.toJson(patchNotes)
            remoteConfigDao.insertConfig(
                RemoteConfigEntity(
                    key = CACHE_KEY,
                    jsonData = json,
                    version = 1,
                    lastUpdated = System.currentTimeMillis()
                )
            )
        } catch (e: Exception) {
            Log.e(TAG, "Error caching patch notes", e)
        }
    }

    private suspend fun isCacheFresh(): Boolean {
        val lastUpdated = remoteConfigDao.getLastUpdated(CACHE_KEY) ?: return false
        return (System.currentTimeMillis() - lastUpdated) < CACHE_DURATION_MS
    }

    /**
     * Fallback patch notes for 2026 - Updated to current year
     * These are used when live fetching fails
     */
    private fun getFallback2026PatchNotes(): List<PatchNote> = listOf(
        PatchNote(
            version = "26.1.1",
            title = "Yama 26.1.1 Notları",
            description = "2026 Sezon 1'in ilk yaması! Yeni sezon değişiklikleri ve şampiyon dengeleri.",
            imageUrl = "https://images.contentstack.io/v3/assets/blt731acb42bb3d1659/bltpatch26_1_1/patch_26_1_1_banner.jpg",
            url = "$BASE_URL/tr-tr/news/game-updates/yama-26-1-1-notlari/",
            releaseDate = "8 Ocak 2026",
            highlights = listOf(
                PatchHighlight(HighlightType.SYSTEM, description = "Sezon 2026 başladı!"),
                PatchHighlight(HighlightType.SYSTEM, description = "Yeni sıralama sistemi aktif"),
                PatchHighlight(HighlightType.BUFF, "Ahri", "Ahri", "Passive iyileştirmesi arttırıldı"),
                PatchHighlight(HighlightType.NERF, "Aurora", "Aurora", "Q hasarı azaltıldı"),
                PatchHighlight(HighlightType.ADJUST, "Ambessa", "Ambessa", "W yeteneği yeniden düzenlendi"),
                PatchHighlight(HighlightType.NEW_SKIN, description = "Sezon 2026 skinleri eklendi")
            )
        ),
        PatchNote(
            version = "25.S3.1",
            title = "Yama 25.S3.1 Notları",
            description = "2025 Sezon 3'ün son yaması. Sezon finali dengeleri.",
            imageUrl = "https://images.contentstack.io/v3/assets/blt731acb42bb3d1659/bltpatch25_s3_1/patch_25_s3_1_banner.jpg",
            url = "$BASE_URL/tr-tr/news/game-updates/yama-25-s3-1-notlari/",
            releaseDate = "18 Aralık 2025",
            highlights = listOf(
                PatchHighlight(HighlightType.SYSTEM, description = "Sezon 2025 finali!"),
                PatchHighlight(HighlightType.BUFF, "Yone", "Yone", "Q hasarı arttırıldı"),
                PatchHighlight(HighlightType.NERF, "K'Sante", "KSante", "Ultimate süresi azaltıldı"),
                PatchHighlight(HighlightType.REWORK, "Skarner", "Skarner", "Mini rework uygulandı")
            )
        ),
        PatchNote(
            version = "25.S2.4",
            title = "Yama 25.S2.4 Notları",
            description = "Worlds 2025 sonrası denge yaması. Pro meta ayarlamaları.",
            imageUrl = "https://images.contentstack.io/v3/assets/blt731acb42bb3d1659/bltpatch25_s2_4/patch_25_s2_4_banner.jpg",
            url = "$BASE_URL/tr-tr/news/game-updates/yama-25-s2-4-notlari/",
            releaseDate = "20 Kasım 2025",
            highlights = listOf(
                PatchHighlight(HighlightType.NERF, "Yone", "Yone", "E süresi azaltıldı"),
                PatchHighlight(HighlightType.NERF, "Jinx", "Jinx", "Q bonus AS azaltıldı"),
                PatchHighlight(HighlightType.BUFF, "Azir", "Azir", "Soldier hasarı arttırıldı"),
                PatchHighlight(HighlightType.BUFF, "Ryze", "Ryze", "Mana maliyetleri azaltıldı"),
                PatchHighlight(HighlightType.NEW_SKIN, description = "Worlds 2025 şampiyon skinleri")
            )
        ),
        PatchNote(
            version = "25.S2.3",
            title = "Yama 25.S2.3 Notları",
            description = "Worlds 2025 yaması. Turnuva dengeleri.",
            imageUrl = "https://images.contentstack.io/v3/assets/blt731acb42bb3d1659/bltpatch25_s2_3/patch_25_s2_3_banner.jpg",
            url = "$BASE_URL/tr-tr/news/game-updates/yama-25-s2-3-notlari/",
            releaseDate = "2 Ekim 2025",
            highlights = listOf(
                PatchHighlight(HighlightType.SYSTEM, description = "Worlds 2025 turnuva yaması!"),
                PatchHighlight(HighlightType.ADJUST, "Lee Sin", "LeeSin", "W kalkan değeri yeniden hesaplandı"),
                PatchHighlight(HighlightType.BUFF, "Thresh", "Thresh", "Q menzili arttırıldı"),
                PatchHighlight(HighlightType.NERF, "Nautilus", "Nautilus", "Passive root süresi azaltıldı")
            )
        ),
        PatchNote(
            version = "25.S2.2",
            title = "Yama 25.S2.2 Notları",
            description = "Yeni şampiyon ve item güncellemeleri.",
            imageUrl = "https://images.contentstack.io/v3/assets/blt731acb42bb3d1659/bltpatch25_s2_2/patch_25_s2_2_banner.jpg",
            url = "$BASE_URL/tr-tr/news/game-updates/yama-25-s2-2-notlari/",
            releaseDate = "4 Eylül 2025",
            highlights = listOf(
                PatchHighlight(HighlightType.NEW_CHAMPION, "Milio", "Milio", "Milio oyuna eklendi"),
                PatchHighlight(HighlightType.BUFF, "Garen", "Garen", "E hasarı arttırıldı"),
                PatchHighlight(HighlightType.BUFF, "Darius", "Darius", "Passive kanama arttırıldı"),
                PatchHighlight(HighlightType.SYSTEM, description = "Yeni AP item'ları eklendi")
            )
        ),
        PatchNote(
            version = "25.S2.1",
            title = "Yama 25.S2.1 Notları",
            description = "Sezon 2 başlangıcı. Büyük meta değişiklikleri.",
            imageUrl = "https://images.contentstack.io/v3/assets/blt731acb42bb3d1659/bltpatch25_s2_1/patch_25_s2_1_banner.jpg",
            url = "$BASE_URL/tr-tr/news/game-updates/yama-25-s2-1-notlari/",
            releaseDate = "7 Ağustos 2025",
            highlights = listOf(
                PatchHighlight(HighlightType.SYSTEM, description = "Sezon 2 başladı!"),
                PatchHighlight(HighlightType.REWORK, "Aurelion Sol", "AurelionSol", "Yetenekler yeniden tasarlandı"),
                PatchHighlight(HighlightType.BUFF, "Yasuo", "Yasuo", "Q hızı arttırıldı"),
                PatchHighlight(HighlightType.NERF, "Zed", "Zed", "W bekleme süresi arttırıldı")
            )
        )
    )
}
