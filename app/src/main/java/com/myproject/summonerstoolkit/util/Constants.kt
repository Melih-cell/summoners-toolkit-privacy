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

        // Config keys for local cache
        const val KEY_PATCH_NOTES = "patch_notes"
        const val KEY_TIER_LIST = "tier_list"
        const val KEY_SYNERGY = "synergy"
        const val KEY_CONFIG_INDEX = "config_index"
    }
}
