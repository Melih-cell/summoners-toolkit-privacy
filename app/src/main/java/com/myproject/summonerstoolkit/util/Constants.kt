package com.myproject.summonerstoolkit.util

object Constants {
    const val DATA_DRAGON_BASE_URL = "https://ddragon.leagueoflegends.com/"
    const val DATA_DRAGON_CDN_URL = "https://ddragon.leagueoflegends.com/cdn/"

    // Current game version - will be fetched from API
    const val DEFAULT_GAME_VERSION = "16.1.1"

    // Current season display - Updated for 2026
    const val CURRENT_SEASON = "S26"
    const val CURRENT_PATCH = "26.1"

    // Language
    const val LANGUAGE_TR = "tr_TR"
    const val LANGUAGE_EN = "en_US"

    // Image URLs
    fun getChampionImageUrl(version: String, championId: String): String {
        return "${DATA_DRAGON_CDN_URL}${version}/img/champion/${championId}.png"
    }

    fun getChampionSplashUrl(championId: String, skinNum: Int = 0): String {
        return "${DATA_DRAGON_CDN_URL}img/champion/splash/${championId}_${skinNum}.jpg"
    }

    fun getChampionLoadingUrl(championId: String, skinNum: Int = 0): String {
        return "${DATA_DRAGON_CDN_URL}img/champion/loading/${championId}_${skinNum}.jpg"
    }

    fun getSpellImageUrl(version: String, spellId: String): String {
        // spellId from API already includes .png extension (e.g., "AhriOrbofDeception.png")
        return "${DATA_DRAGON_CDN_URL}${version}/img/spell/${spellId}"
    }

    fun getPassiveImageUrl(version: String, passiveImage: String): String {
        return "${DATA_DRAGON_CDN_URL}${version}/img/passive/${passiveImage}"
    }

    fun getItemImageUrl(version: String, itemId: String): String {
        return "${DATA_DRAGON_CDN_URL}${version}/img/item/${itemId}.png"
    }

    fun getRuneImageUrl(runeIcon: String): String {
        return "${DATA_DRAGON_CDN_URL}img/${runeIcon}"
    }

    // Database
    const val DATABASE_NAME = "summoners_toolkit_db"

    // Cache
    const val CACHE_TIMEOUT_HOURS = 24
    const val REMOTE_CONFIG_CACHE_MINUTES = 30

    // Remote Config URLs
    // These can be hosted on GitHub raw, Firebase Hosting, or any static file host
    // Update these URLs to point to your hosted JSON files
    object RemoteConfig {
        // Base URL for remote config files
        private const val BASE_URL = "https://raw.githubusercontent.com/example/summoners-toolkit-data/main/"

        // Config index contains versions of all data files
        const val INDEX_URL = "${BASE_URL}config.json"

        // Individual data files
        const val PATCH_NOTES_URL = "${BASE_URL}patch_notes.json"
        const val TIER_LIST_URL = "${BASE_URL}tier_list.json"
        const val SYNERGY_URL = "${BASE_URL}synergy.json"
        const val AI_CONFIG_URL = "${BASE_URL}ai_config.json"
        const val PRO_BUILDS_URL = "${BASE_URL}pro_builds.json"

        // Config keys for local cache
        const val KEY_PATCH_NOTES = "patch_notes"
        const val KEY_TIER_LIST = "tier_list"
        const val KEY_SYNERGY = "synergy"
        const val KEY_CONFIG_INDEX = "config_index"
        const val KEY_AI_CONFIG = "ai_config"
        const val KEY_PRO_BUILDS = "pro_builds"
    }

    // Notification channels
    object Notifications {
        const val CHANNEL_DEFAULT = "summoners_default"
        const val CHANNEL_PATCH_ALERTS = "summoners_patch"
        const val CHANNEL_META_ALERTS = "summoners_meta"
        const val CHANNEL_REWARDS = "summoners_rewards"

        // FCM topic subscriptions
        const val TOPIC_PATCH_NOTES = "patch_notes"
        const val TOPIC_META_UPDATES = "meta_updates"
        const val TOPIC_DAILY_REWARDS = "daily_rewards"
        const val TOPIC_PROMOS = "promos"
    }

    // App Open Ads
    object Ads {
        const val APP_OPEN_AD_UNIT_ID = "ca-app-pub-7243391327243727/3419330589"
        const val NATIVE_AD_UNIT_ID = "ca-app-pub-7243391327243727/4732412258"
        // Show app open ad at most this often (ms)
        const val APP_OPEN_COOLDOWN_MS = 4 * 60 * 60 * 1000L // 4 hours
    }
}
