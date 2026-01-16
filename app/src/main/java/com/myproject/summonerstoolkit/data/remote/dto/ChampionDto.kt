package com.myproject.summonerstoolkit.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ChampionsResponse(
    @SerializedName("type") val type: String,
    @SerializedName("format") val format: String,
    @SerializedName("version") val version: String,
    @SerializedName("data") val data: Map<String, ChampionDto>
)

data class ChampionDetailResponse(
    @SerializedName("type") val type: String,
    @SerializedName("format") val format: String,
    @SerializedName("version") val version: String,
    @SerializedName("data") val data: Map<String, ChampionDetailDto>
)

data class ChampionDto(
    @SerializedName("version") val version: String,
    @SerializedName("id") val id: String,
    @SerializedName("key") val key: String,
    @SerializedName("name") val name: String,
    @SerializedName("title") val title: String,
    @SerializedName("blurb") val blurb: String,
    @SerializedName("info") val info: ChampionInfoDto,
    @SerializedName("image") val image: ImageDto,
    @SerializedName("tags") val tags: List<String>,
    @SerializedName("partype") val partype: String,
    @SerializedName("stats") val stats: ChampionStatsDto
)

data class ChampionDetailDto(
    @SerializedName("id") val id: String,
    @SerializedName("key") val key: String,
    @SerializedName("name") val name: String,
    @SerializedName("title") val title: String,
    @SerializedName("lore") val lore: String,
    @SerializedName("blurb") val blurb: String,
    @SerializedName("allytips") val allyTips: List<String>,
    @SerializedName("enemytips") val enemyTips: List<String>,
    @SerializedName("tags") val tags: List<String>,
    @SerializedName("partype") val partype: String,
    @SerializedName("info") val info: ChampionInfoDto,
    @SerializedName("image") val image: ImageDto,
    @SerializedName("stats") val stats: ChampionStatsDto,
    @SerializedName("spells") val spells: List<SpellDto>,
    @SerializedName("passive") val passive: PassiveDto,
    @SerializedName("skins") val skins: List<SkinDto>
)

data class ChampionInfoDto(
    @SerializedName("attack") val attack: Int,
    @SerializedName("defense") val defense: Int,
    @SerializedName("magic") val magic: Int,
    @SerializedName("difficulty") val difficulty: Int
)

data class ChampionStatsDto(
    @SerializedName("hp") val hp: Double,
    @SerializedName("hpperlevel") val hpPerLevel: Double,
    @SerializedName("mp") val mp: Double,
    @SerializedName("mpperlevel") val mpPerLevel: Double,
    @SerializedName("movespeed") val moveSpeed: Double,
    @SerializedName("armor") val armor: Double,
    @SerializedName("armorperlevel") val armorPerLevel: Double,
    @SerializedName("spellblock") val spellBlock: Double,
    @SerializedName("spellblockperlevel") val spellBlockPerLevel: Double,
    @SerializedName("attackrange") val attackRange: Double,
    @SerializedName("hpregen") val hpRegen: Double,
    @SerializedName("hpregenperlevel") val hpRegenPerLevel: Double,
    @SerializedName("mpregen") val mpRegen: Double,
    @SerializedName("mpregenperlevel") val mpRegenPerLevel: Double,
    @SerializedName("crit") val crit: Double,
    @SerializedName("critperlevel") val critPerLevel: Double,
    @SerializedName("attackdamage") val attackDamage: Double,
    @SerializedName("attackdamageperlevel") val attackDamagePerLevel: Double,
    @SerializedName("attackspeedperlevel") val attackSpeedPerLevel: Double,
    @SerializedName("attackspeed") val attackSpeed: Double
)

data class SpellDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String,
    @SerializedName("tooltip") val tooltip: String,
    @SerializedName("maxrank") val maxRank: Int,
    @SerializedName("cooldownBurn") val cooldownBurn: String,
    @SerializedName("costBurn") val costBurn: String,
    @SerializedName("rangeBurn") val rangeBurn: String,
    @SerializedName("image") val image: ImageDto
)

data class PassiveDto(
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String,
    @SerializedName("image") val image: ImageDto
)

data class SkinDto(
    @SerializedName("id") val id: String,
    @SerializedName("num") val num: Int,
    @SerializedName("name") val name: String,
    @SerializedName("chromas") val chromas: Boolean
)

data class ImageDto(
    @SerializedName("full") val full: String,
    @SerializedName("sprite") val sprite: String,
    @SerializedName("group") val group: String,
    @SerializedName("x") val x: Int,
    @SerializedName("y") val y: Int,
    @SerializedName("w") val w: Int,
    @SerializedName("h") val h: Int
)
