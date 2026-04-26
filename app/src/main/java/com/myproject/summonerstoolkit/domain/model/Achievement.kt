package com.myproject.summonerstoolkit.domain.model

enum class AchievementId(val key: String, val target: Int) {
    FIRST_SEARCH("first_search", 1),
    HUNDRED_SEARCHES("hundred_searches", 100),
    FIRST_FAVORITE("first_favorite", 1),
    TEN_FAVORITES("ten_favorites", 10),
    FIRST_AI_CHAT("first_ai_chat", 1),
    FIFTY_AI_CHATS("fifty_ai_chats", 50),
    SEVEN_DAY_STREAK("seven_day_streak", 7),
    THIRTY_DAY_STREAK("thirty_day_streak", 30),
    FIRST_TIER_LIST_VIEW("first_tier_list_view", 1),
    PRO_BUILDS_VIEWED("pro_builds_viewed", 5),
    PREMIUM_UNLOCKED("premium_unlocked", 1)
}

data class Achievement(
    val id: AchievementId,
    val title: String,
    val description: String,
    val target: Int,
    val progress: Int,
    val unlockedAt: Long? = null
) {
    val isUnlocked: Boolean get() = progress >= target
    val progressFraction: Float get() = (progress.toFloat() / target).coerceIn(0f, 1f)
}
