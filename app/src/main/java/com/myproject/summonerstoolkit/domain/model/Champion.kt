package com.myproject.summonerstoolkit.domain.model

data class Champion(
    val id: String,
    val key: String,
    val name: String,
    val title: String,
    val blurb: String,
    val tags: List<String>,
    val partype: String,
    val info: ChampionInfo,
    val stats: ChampionStats,
    val imageUrl: String
)

data class ChampionInfo(
    val attack: Int,
    val defense: Int,
    val magic: Int,
    val difficulty: Int
)

data class ChampionStats(
    val hp: Double,
    val hpPerLevel: Double,
    val mp: Double,
    val mpPerLevel: Double,
    val moveSpeed: Double,
    val armor: Double,
    val armorPerLevel: Double,
    val spellBlock: Double,
    val spellBlockPerLevel: Double,
    val attackRange: Double,
    val hpRegen: Double,
    val hpRegenPerLevel: Double,
    val mpRegen: Double,
    val mpRegenPerLevel: Double,
    val attackDamage: Double,
    val attackDamagePerLevel: Double,
    val attackSpeed: Double,
    val attackSpeedPerLevel: Double
)

data class ChampionDetail(
    val id: String,
    val key: String,
    val name: String,
    val title: String,
    val lore: String,
    val allyTips: List<String>,
    val enemyTips: List<String>,
    val tags: List<String>,
    val partype: String,
    val info: ChampionInfo,
    val stats: ChampionStats,
    val spells: List<Spell>,
    val passive: Passive,
    val skins: List<Skin>,
    val imageUrl: String,
    val splashUrl: String
)

data class Spell(
    val id: String,
    val name: String,
    val description: String,
    val cooldown: String,
    val cost: String,
    val range: String,
    val imageUrl: String
)

data class Passive(
    val name: String,
    val description: String,
    val imageUrl: String
)

data class Skin(
    val id: String,
    val num: Int,
    val name: String,
    val chromas: Boolean,
    val splashUrl: String,
    val loadingUrl: String,
    val rpPrice: Int,
    val skinTier: SkinTier
)

enum class SkinTier(val displayName: String, val color: Long) {
    DEFAULT("Klasik", 0xFF9E9E9E),
    BUDGET("Bütçe", 0xFF4CAF50),
    STANDARD("Standart", 0xFF2196F3),
    EPIC("Epik", 0xFF9C27B0),
    LEGENDARY("Efsanevi", 0xFFFF9800),
    ULTIMATE("Ultimate", 0xFFE84057),
    MYTHIC("Mitik", 0xFFC89B3C)
}
