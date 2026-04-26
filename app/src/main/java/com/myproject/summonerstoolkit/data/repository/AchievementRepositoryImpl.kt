package com.myproject.summonerstoolkit.data.repository

import com.myproject.summonerstoolkit.data.local.AchievementPreferences
import com.myproject.summonerstoolkit.domain.model.Achievement
import com.myproject.summonerstoolkit.domain.model.AchievementId
import com.myproject.summonerstoolkit.domain.repository.AchievementRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AchievementRepositoryImpl @Inject constructor(
    private val preferences: AchievementPreferences
) : AchievementRepository {

    private val catalog: List<Pair<AchievementId, Pair<String, String>>> = listOf(
        AchievementId.FIRST_SEARCH to ("İlk Arama" to "İlk şampiyon aramanı yap"),
        AchievementId.HUNDRED_SEARCHES to ("Sıkı Araştırmacı" to "100 arama yap"),
        AchievementId.FIRST_FAVORITE to ("İlk Favori" to "Bir şampiyonu favorile"),
        AchievementId.TEN_FAVORITES to ("Koleksiyoner" to "10 favori ekle"),
        AchievementId.FIRST_AI_CHAT to ("Akıllı Soru" to "AI'ya ilk sorunu sor"),
        AchievementId.FIFTY_AI_CHATS to ("AI Bağımlısı" to "AI ile 50 mesaj"),
        AchievementId.SEVEN_DAY_STREAK to ("Haftalık Sadakat" to "7 gün üst üste giriş"),
        AchievementId.THIRTY_DAY_STREAK to ("Aylık Efsane" to "30 gün üst üste giriş"),
        AchievementId.FIRST_TIER_LIST_VIEW to ("Meta Takipçisi" to "Tier list'i incele"),
        AchievementId.PRO_BUILDS_VIEWED to ("Pro İzleyici" to "5 pro build incele"),
        AchievementId.PREMIUM_UNLOCKED to ("Premium" to "Premium'a yükselt")
    )

    override fun observeAll(): Flow<List<Achievement>> {
        val flows = catalog.map { (id, _) ->
            combine(preferences.progressFlow(id), preferences.unlockedAtFlow(id)) { progress, unlocked ->
                progress to unlocked
            }
        }
        return combine(flows) { values ->
            catalog.mapIndexed { i, (id, meta) ->
                val (progress, unlockedAt) = values[i]
                Achievement(
                    id = id,
                    title = meta.first,
                    description = meta.second,
                    target = id.target,
                    progress = progress,
                    unlockedAt = unlockedAt
                )
            }
        }
    }

    override suspend fun increment(id: AchievementId, by: Int) = preferences.increment(id, by)
    override suspend fun setProgress(id: AchievementId, value: Int) = preferences.setProgress(id, value)
}
