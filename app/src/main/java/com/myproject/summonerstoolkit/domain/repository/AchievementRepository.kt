package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.Achievement
import com.myproject.summonerstoolkit.domain.model.AchievementId
import kotlinx.coroutines.flow.Flow

interface AchievementRepository {
    fun observeAll(): Flow<List<Achievement>>
    suspend fun increment(id: AchievementId, by: Int = 1)
    suspend fun setProgress(id: AchievementId, value: Int)
}
