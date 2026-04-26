package com.myproject.summonerstoolkit.presentation.ui.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Champions : Screen("champions")
    data object ChampionDetail : Screen("champion/{championId}") {
        fun createRoute(championId: String) = "champion/$championId"
    }
    data object Items : Screen("items")
    data object Runes : Screen("runes")
    data object TierList : Screen("tier_list")
    data object Favorites : Screen("favorites")
    data object BotLane : Screen("bot_lane")
    data object MidJungle : Screen("mid_jungle")
    data object TopJungle : Screen("top_jungle")
    data object AIChat : Screen("ai_chat")
    data object PatchNotes : Screen("patch_notes")
    data object Subscription : Screen("subscription")
    data object CounterPick : Screen("counter/{championId}/{championName}") {
        fun createRoute(championId: String, championName: String) = "counter/$championId/$championName"
    }
    data object Statistics : Screen("statistics")
    data object NotificationPreferences : Screen("notifications_preferences")
    data object Achievements : Screen("achievements")
    data object ProBuilds : Screen("pro_builds")
    data object SubscriptionManagement : Screen("subscription_management")
}
