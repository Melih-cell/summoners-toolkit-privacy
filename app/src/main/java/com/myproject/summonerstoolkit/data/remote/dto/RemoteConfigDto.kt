package com.myproject.summonerstoolkit.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * Main config that contains version info for all data types
 */
data class RemoteConfigIndexDto(
    @SerializedName("patch_notes_version")
    val patchNotesVersion: Int,
    @SerializedName("tier_list_version")
    val tierListVersion: Int,
    @SerializedName("synergy_version")
    val synergyVersion: Int,
    @SerializedName("ai_config_version")
    val aiConfigVersion: Int = 0,
    @SerializedName("pro_builds_version")
    val proBuildsVersion: Int = 0,
    @SerializedName("last_game_patch")
    val lastGamePatch: String,
    @SerializedName("min_app_version")
    val minAppVersion: Int = 1
)

/**
 * AI assistant configuration that can be hot-updated without app release.
 * Lets us update meta knowledge after each new patch.
 */
data class RemoteAiConfigDto(
    val version: Int,
    @SerializedName("game_patch")
    val gamePatch: String,
    val season: String,
    @SerializedName("system_prompt")
    val systemPrompt: String,
    @SerializedName("quick_prompts")
    val quickPrompts: List<String> = emptyList(),
    val model: String? = null,
    val temperature: Double? = null,
    @SerializedName("max_tokens")
    val maxTokens: Int? = null
)

/**
 * Pro builds (live data from pro matches)
 */
data class RemoteProBuildsDto(
    val version: Int,
    @SerializedName("game_patch")
    val gamePatch: String,
    @SerializedName("updated_at")
    val updatedAt: String,
    val builds: List<RemoteProBuildDto>
)

data class RemoteProBuildDto(
    @SerializedName("champion_id")
    val championId: String,
    @SerializedName("champion_name")
    val championName: String,
    val role: String,
    val player: String,
    val team: String,
    val region: String,
    val result: String,
    val kda: String,
    @SerializedName("game_duration_min")
    val gameDurationMin: Int,
    @SerializedName("item_ids")
    val itemIds: List<String>,
    @SerializedName("starting_items")
    val startingItems: List<String> = emptyList(),
    @SerializedName("rune_keystone")
    val runeKeystone: String,
    @SerializedName("rune_primary")
    val runePrimary: String,
    @SerializedName("rune_secondary")
    val runeSecondary: String,
    @SerializedName("summoner_spells")
    val summonerSpells: List<String>,
    @SerializedName("skill_order")
    val skillOrder: String,
    @SerializedName("match_url")
    val matchUrl: String? = null,
    @SerializedName("played_at")
    val playedAt: String? = null
)

/**
 * Remote Patch Notes DTO
 */
data class RemotePatchNotesDto(
    val version: Int,
    @SerializedName("game_patch")
    val gamePatch: String,
    val patches: List<RemotePatchNoteDto>
)

data class RemotePatchNoteDto(
    val version: String,
    val title: String,
    val description: String,
    @SerializedName("image_url")
    val imageUrl: String,
    val url: String,
    @SerializedName("release_date")
    val releaseDate: String,
    val highlights: List<RemotePatchHighlightDto> = emptyList()
)

data class RemotePatchHighlightDto(
    val type: String,
    @SerializedName("champion_name")
    val championName: String? = null,
    @SerializedName("champion_id")
    val championId: String? = null,
    val description: String
)

/**
 * Remote Tier List DTO
 */
data class RemoteTierListDto(
    val version: Int,
    @SerializedName("game_patch")
    val gamePatch: String,
    val entries: List<RemoteTierEntryDto>
)

data class RemoteTierEntryDto(
    @SerializedName("champion_id")
    val championId: String,
    @SerializedName("champion_name")
    val championName: String,
    val role: String,
    val tier: String,
    @SerializedName("win_rate")
    val winRate: Double,
    @SerializedName("pick_rate")
    val pickRate: Double,
    @SerializedName("ban_rate")
    val banRate: Double,
    val trend: String
)

/**
 * Remote Synergy Data DTO
 */
data class RemoteSynergyDto(
    val version: Int,
    @SerializedName("game_patch")
    val gamePatch: String,
    @SerializedName("bot_lane")
    val botLane: List<RemoteBotLaneSynergyDto>,
    @SerializedName("mid_jungle")
    val midJungle: List<RemoteLaneSynergyDto>,
    @SerializedName("top_jungle")
    val topJungle: List<RemoteLaneSynergyDto>
)

data class RemoteBotLaneSynergyDto(
    @SerializedName("adc_id")
    val adcId: String,
    @SerializedName("adc_name")
    val adcName: String,
    @SerializedName("support_id")
    val supportId: String,
    @SerializedName("support_name")
    val supportName: String,
    @SerializedName("win_rate")
    val winRate: Double,
    @SerializedName("games_played")
    val gamesPlayed: Int,
    @SerializedName("synergy_score")
    val synergyScore: Int,
    val tier: String
)

data class RemoteLaneSynergyDto(
    @SerializedName("champion1_id")
    val champion1Id: String,
    @SerializedName("champion1_name")
    val champion1Name: String,
    @SerializedName("champion1_role")
    val champion1Role: String,
    @SerializedName("champion2_id")
    val champion2Id: String,
    @SerializedName("champion2_name")
    val champion2Name: String,
    @SerializedName("champion2_role")
    val champion2Role: String,
    @SerializedName("win_rate")
    val winRate: Double,
    @SerializedName("games_played")
    val gamesPlayed: Int,
    @SerializedName("synergy_score")
    val synergyScore: Int
)
