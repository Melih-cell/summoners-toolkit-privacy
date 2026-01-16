package com.myproject.summonerstoolkit.domain.model

/**
 * Represents the daily reward system data
 */
data class DailyRewardState(
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lastClaimDate: Long = 0L,
    val todaysClaimed: Boolean = false,
    val totalDaysClaimed: Int = 0,
    val currentReward: DailyReward? = null
)

/**
 * Individual daily reward
 */
data class DailyReward(
    val day: Int,
    val type: RewardType,
    val amount: Int,
    val isClaimed: Boolean = false,
    val isToday: Boolean = false,
    val isLocked: Boolean = true
)

/**
 * Types of rewards users can earn
 */
enum class RewardType(
    val displayName: String,
    val icon: String,
    val description: String
) {
    CHAT_MESSAGES(
        displayName = "AI Sohbet",
        icon = "💬",
        description = "Ekstra AI sohbet hakkı"
    ),
    PREMIUM_TRIAL(
        displayName = "Premium Deneme",
        icon = "⭐",
        description = "1 günlük premium erişim"
    ),
    EXCLUSIVE_TIP(
        displayName = "Pro İpucu",
        icon = "💡",
        description = "Özel oyun ipucu"
    ),
    MYSTERY_REWARD(
        displayName = "Gizemli Ödül",
        icon = "🎁",
        description = "Sürpriz ödül!"
    ),
    BONUS_XP(
        displayName = "Bonus XP",
        icon = "✨",
        description = "Ekstra deneyim puanı"
    )
}

/**
 * Weekly reward schedule
 */
object DailyRewardSchedule {
    val weeklyRewards = listOf(
        DailyReward(day = 1, type = RewardType.CHAT_MESSAGES, amount = 3),
        DailyReward(day = 2, type = RewardType.EXCLUSIVE_TIP, amount = 1),
        DailyReward(day = 3, type = RewardType.CHAT_MESSAGES, amount = 5),
        DailyReward(day = 4, type = RewardType.BONUS_XP, amount = 50),
        DailyReward(day = 5, type = RewardType.CHAT_MESSAGES, amount = 5),
        DailyReward(day = 6, type = RewardType.MYSTERY_REWARD, amount = 1),
        DailyReward(day = 7, type = RewardType.PREMIUM_TRIAL, amount = 1) // 7 gün streak = 1 gün premium
    )

    fun getRewardForDay(streakDay: Int): DailyReward {
        val dayIndex = (streakDay - 1) % 7
        return weeklyRewards[dayIndex].copy(day = streakDay)
    }
}
