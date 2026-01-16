package com.myproject.summonerstoolkit.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.domain.model.DailyReward
import com.myproject.summonerstoolkit.domain.model.DailyRewardSchedule
import com.myproject.summonerstoolkit.domain.model.DailyRewardState
import com.myproject.summonerstoolkit.domain.model.RewardType
import com.myproject.summonerstoolkit.domain.repository.ChatLimitRepository
import com.myproject.summonerstoolkit.domain.repository.DailyRewardRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.util.Calendar
import java.util.TimeZone
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dailyRewardDataStore: DataStore<Preferences> by preferencesDataStore(name = "daily_rewards")

@Singleton
class DailyRewardRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val chatLimitRepository: ChatLimitRepository,
    private val analyticsManager: AnalyticsManager
) : DailyRewardRepository {

    private object PreferencesKeys {
        val CURRENT_STREAK = intPreferencesKey("current_streak")
        val LONGEST_STREAK = intPreferencesKey("longest_streak")
        val LAST_CLAIM_DATE = longPreferencesKey("last_claim_date")
        val TOTAL_DAYS_CLAIMED = intPreferencesKey("total_days_claimed")
        val LAST_CHECK_DATE = longPreferencesKey("last_check_date")
    }

    override val rewardState: Flow<DailyRewardState> = context.dailyRewardDataStore.data.map { prefs ->
        val currentStreak = prefs[PreferencesKeys.CURRENT_STREAK] ?: 0
        val longestStreak = prefs[PreferencesKeys.LONGEST_STREAK] ?: 0
        val lastClaimDate = prefs[PreferencesKeys.LAST_CLAIM_DATE] ?: 0L
        val totalDaysClaimed = prefs[PreferencesKeys.TOTAL_DAYS_CLAIMED] ?: 0

        val todaysClaimed = isClaimedToday(lastClaimDate)
        val nextRewardDay = if (todaysClaimed) currentStreak + 1 else currentStreak.coerceAtLeast(1)
        val currentReward = DailyRewardSchedule.getRewardForDay(nextRewardDay).copy(
            isClaimed = todaysClaimed,
            isToday = true,
            isLocked = false
        )

        DailyRewardState(
            currentStreak = currentStreak,
            longestStreak = longestStreak,
            lastClaimDate = lastClaimDate,
            todaysClaimed = todaysClaimed,
            totalDaysClaimed = totalDaysClaimed,
            currentReward = currentReward
        )
    }

    override suspend fun canClaimToday(): Boolean {
        val prefs = context.dailyRewardDataStore.data.first()
        val lastClaimDate = prefs[PreferencesKeys.LAST_CLAIM_DATE] ?: 0L
        return !isClaimedToday(lastClaimDate)
    }

    override suspend fun claimDailyReward(): DailyReward? {
        if (!canClaimToday()) return null

        val prefs = context.dailyRewardDataStore.data.first()
        var currentStreak = prefs[PreferencesKeys.CURRENT_STREAK] ?: 0
        var longestStreak = prefs[PreferencesKeys.LONGEST_STREAK] ?: 0
        val lastClaimDate = prefs[PreferencesKeys.LAST_CLAIM_DATE] ?: 0L
        var totalDaysClaimed = prefs[PreferencesKeys.TOTAL_DAYS_CLAIMED] ?: 0

        // Check if streak should be reset (missed more than 1 day)
        if (lastClaimDate > 0 && !isYesterday(lastClaimDate) && !isClaimedToday(lastClaimDate)) {
            currentStreak = 0
        }

        // Increment streak
        currentStreak++
        totalDaysClaimed++

        // Update longest streak
        if (currentStreak > longestStreak) {
            longestStreak = currentStreak
        }

        // Get the reward for current streak day
        val reward = DailyRewardSchedule.getRewardForDay(currentStreak)

        // Apply the reward
        applyReward(reward)

        // Save state
        context.dailyRewardDataStore.edit { preferences ->
            preferences[PreferencesKeys.CURRENT_STREAK] = currentStreak
            preferences[PreferencesKeys.LONGEST_STREAK] = longestStreak
            preferences[PreferencesKeys.LAST_CLAIM_DATE] = System.currentTimeMillis()
            preferences[PreferencesKeys.TOTAL_DAYS_CLAIMED] = totalDaysClaimed
        }

        // Log analytics
        analyticsManager.logFeatureUsage("daily_reward_claimed_streak_${currentStreak}_${reward.type.name}")

        return reward.copy(isClaimed = true, isToday = true, isLocked = false)
    }

    override suspend fun getWeeklyRewards(): List<DailyReward> {
        val state = rewardState.first()
        val currentStreak = state.currentStreak
        val todaysClaimed = state.todaysClaimed

        return (1..7).map { day ->
            val reward = DailyRewardSchedule.getRewardForDay(day)
            val actualDay = if (todaysClaimed) {
                (currentStreak - 1) % 7 + 1
            } else {
                currentStreak % 7 + 1
            }

            reward.copy(
                isClaimed = day < actualDay || (day == actualDay && todaysClaimed),
                isToday = day == actualDay,
                isLocked = day > actualDay
            )
        }
    }

    override suspend fun checkAndResetStreak() {
        val prefs = context.dailyRewardDataStore.data.first()
        val lastClaimDate = prefs[PreferencesKeys.LAST_CLAIM_DATE] ?: 0L

        // If last claim was more than 1 day ago and not today, reset streak
        if (lastClaimDate > 0 && !isYesterday(lastClaimDate) && !isClaimedToday(lastClaimDate)) {
            context.dailyRewardDataStore.edit { preferences ->
                preferences[PreferencesKeys.CURRENT_STREAK] = 0
            }
            analyticsManager.logFeatureUsage("streak_reset")
        }
    }

    override suspend fun getTimeUntilNextReward(): Long {
        val now = Calendar.getInstance(TimeZone.getDefault())
        val tomorrow = Calendar.getInstance(TimeZone.getDefault()).apply {
            add(Calendar.DAY_OF_YEAR, 1)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return tomorrow.timeInMillis - now.timeInMillis
    }

    private suspend fun applyReward(reward: DailyReward) {
        when (reward.type) {
            RewardType.CHAT_MESSAGES -> {
                chatLimitRepository.addBonusMessages(reward.amount)
            }
            RewardType.PREMIUM_TRIAL -> {
                // Premium trial handled separately through subscription
                analyticsManager.logFeatureUsage("premium_trial_reward")
            }
            RewardType.EXCLUSIVE_TIP -> {
                // Tips are displayed in UI
                analyticsManager.logFeatureUsage("tip_reward")
            }
            RewardType.MYSTERY_REWARD -> {
                // Mystery reward - give random bonus
                chatLimitRepository.addBonusMessages(5)
                analyticsManager.logFeatureUsage("mystery_reward")
            }
            RewardType.BONUS_XP -> {
                // XP system for future gamification
                analyticsManager.logFeatureUsage("xp_reward")
            }
        }
    }

    private fun isClaimedToday(timestamp: Long): Boolean {
        if (timestamp == 0L) return false

        val lastClaim = Calendar.getInstance().apply { timeInMillis = timestamp }
        val today = Calendar.getInstance()

        return lastClaim.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
                lastClaim.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)
    }

    private fun isYesterday(timestamp: Long): Boolean {
        if (timestamp == 0L) return false

        val lastClaim = Calendar.getInstance().apply { timeInMillis = timestamp }
        val yesterday = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, -1)
        }

        return lastClaim.get(Calendar.YEAR) == yesterday.get(Calendar.YEAR) &&
                lastClaim.get(Calendar.DAY_OF_YEAR) == yesterday.get(Calendar.DAY_OF_YEAR)
    }
}
