package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.DailyReward
import com.myproject.summonerstoolkit.domain.model.DailyRewardState
import kotlinx.coroutines.flow.Flow

interface DailyRewardRepository {
    /**
     * Get the current daily reward state
     */
    val rewardState: Flow<DailyRewardState>

    /**
     * Check if user can claim today's reward
     */
    suspend fun canClaimToday(): Boolean

    /**
     * Claim today's reward
     * @return The claimed reward or null if already claimed
     */
    suspend fun claimDailyReward(): DailyReward?

    /**
     * Get the list of rewards for the current week
     */
    suspend fun getWeeklyRewards(): List<DailyReward>

    /**
     * Reset streak if user missed a day
     */
    suspend fun checkAndResetStreak()

    /**
     * Get time until next reward is available
     */
    suspend fun getTimeUntilNextReward(): Long
}
