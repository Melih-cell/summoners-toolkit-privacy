package com.myproject.summonerstoolkit.domain.repository

import kotlinx.coroutines.flow.Flow

interface ChatLimitRepository {
    companion object {
        const val FREE_DAILY_LIMIT = 10
        const val REWARDED_AD_BONUS = 5
        const val UNLIMITED = -1
    }

    fun getRemainingMessages(): Flow<Int>

    fun canSendMessage(): Flow<Boolean>

    suspend fun decrementMessageCount()

    suspend fun resetDailyLimit()

    suspend fun addBonusMessages(count: Int = REWARDED_AD_BONUS)

    suspend fun unlockUnlimited()
}
