package com.myproject.summonerstoolkit.util

import android.content.Intent
import android.net.Uri
import com.myproject.summonerstoolkit.presentation.ui.navigation.Screen

sealed class DeepLinkDestination {
    data object Home : DeepLinkDestination()
    data class Champion(val championId: String) : DeepLinkDestination()
    data object Statistics : DeepLinkDestination()
    data object Chat : DeepLinkDestination()
    data object TierList : DeepLinkDestination()
    data object Favorites : DeepLinkDestination()
    data object Subscription : DeepLinkDestination()
    data class Counter(val championId: String, val championName: String) : DeepLinkDestination()
}

object DeepLinkHandler {

    private const val SCHEME_APP = "summonerstoolkit"
    private const val SCHEME_HTTPS = "https"
    private const val HOST_WEB = "summonerstoolkit.app"

    fun parseIntent(intent: Intent?): DeepLinkDestination? {
        if (intent == null) return null

        val uri = intent.data ?: return null
        return parseUri(uri)
    }

    fun parseUri(uri: Uri): DeepLinkDestination? {
        val scheme = uri.scheme ?: return null
        val host = uri.host
        val pathSegments = uri.pathSegments

        return when {
            // App scheme: summonerstoolkit://path
            scheme == SCHEME_APP -> parseAppScheme(host, pathSegments, uri)

            // Web scheme: https://summonerstoolkit.app/path
            scheme == SCHEME_HTTPS && host == HOST_WEB -> parseWebScheme(pathSegments, uri)

            else -> null
        }
    }

    private fun parseAppScheme(
        host: String?,
        pathSegments: List<String>,
        uri: Uri
    ): DeepLinkDestination? {
        // summonerstoolkit://champion/Aatrox
        // summonerstoolkit://statistics
        // summonerstoolkit://chat

        return when (host) {
            "champion" -> {
                val championId = pathSegments.firstOrNull() ?: uri.getQueryParameter("id")
                championId?.let { DeepLinkDestination.Champion(it) }
            }
            "counter" -> {
                val championId = pathSegments.getOrNull(0) ?: uri.getQueryParameter("id")
                val championName = pathSegments.getOrNull(1) ?: uri.getQueryParameter("name") ?: championId
                championId?.let { DeepLinkDestination.Counter(it, championName ?: it) }
            }
            "statistics", "stats", "meta" -> DeepLinkDestination.Statistics
            "chat", "ai" -> DeepLinkDestination.Chat
            "tierlist", "tier-list" -> DeepLinkDestination.TierList
            "favorites", "favori" -> DeepLinkDestination.Favorites
            "subscription", "premium", "pro" -> DeepLinkDestination.Subscription
            "home", "" -> DeepLinkDestination.Home
            else -> null
        }
    }

    private fun parseWebScheme(
        pathSegments: List<String>,
        uri: Uri
    ): DeepLinkDestination? {
        // https://summonerstoolkit.app/champion/Aatrox
        // https://summonerstoolkit.app/statistics

        if (pathSegments.isEmpty()) return DeepLinkDestination.Home

        return when (pathSegments.first()) {
            "champion" -> {
                val championId = pathSegments.getOrNull(1) ?: uri.getQueryParameter("id")
                championId?.let { DeepLinkDestination.Champion(it) }
            }
            "counter" -> {
                val championId = pathSegments.getOrNull(1) ?: uri.getQueryParameter("id")
                val championName = pathSegments.getOrNull(2) ?: uri.getQueryParameter("name") ?: championId
                championId?.let { DeepLinkDestination.Counter(it, championName ?: it) }
            }
            "statistics", "stats", "meta" -> DeepLinkDestination.Statistics
            "chat", "ai" -> DeepLinkDestination.Chat
            "tierlist", "tier-list" -> DeepLinkDestination.TierList
            "favorites" -> DeepLinkDestination.Favorites
            "subscription", "premium" -> DeepLinkDestination.Subscription
            else -> DeepLinkDestination.Home
        }
    }

    fun getNavigationRoute(destination: DeepLinkDestination): String {
        return when (destination) {
            is DeepLinkDestination.Home -> Screen.Home.route
            is DeepLinkDestination.Champion -> Screen.ChampionDetail.createRoute(destination.championId)
            is DeepLinkDestination.Statistics -> Screen.Statistics.route
            is DeepLinkDestination.Chat -> Screen.AIChat.route
            is DeepLinkDestination.TierList -> Screen.TierList.route
            is DeepLinkDestination.Favorites -> Screen.Favorites.route
            is DeepLinkDestination.Subscription -> Screen.Subscription.route
            is DeepLinkDestination.Counter -> Screen.CounterPick.createRoute(
                destination.championId,
                destination.championName
            )
        }
    }

    // Generate shareable deep links
    fun createChampionShareLink(championId: String): String {
        return "https://summonerstoolkit.app/champion/$championId"
    }

    fun createCounterShareLink(championId: String, championName: String): String {
        return "https://summonerstoolkit.app/counter/$championId/$championName"
    }

    fun createStatisticsShareLink(): String {
        return "https://summonerstoolkit.app/statistics"
    }

    // App links for internal navigation
    fun createAppChampionLink(championId: String): String {
        return "summonerstoolkit://champion/$championId"
    }

    fun createAppStatisticsLink(): String {
        return "summonerstoolkit://statistics"
    }

    fun createAppChatLink(): String {
        return "summonerstoolkit://chat"
    }
}
