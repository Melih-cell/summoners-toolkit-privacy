package com.myproject.summonerstoolkit.domain.model

data class Item(
    val id: String,
    val name: String,
    val description: String,
    val plaintext: String,
    val tags: List<String>,
    val gold: ItemGold,
    val stats: Map<String, Double>,
    val from: List<String>,
    val into: List<String>,
    val imageUrl: String,
    val isSummonersRift: Boolean,
    val isAram: Boolean = false
)

enum class GameMode(val displayName: String) {
    SUMMONERS_RIFT("Sihirdar Vadisi"),
    ARAM("ARAM")
}

data class ItemGold(
    val base: Int,
    val total: Int,
    val sell: Int,
    val purchasable: Boolean
)

enum class ItemCategory(
    val displayName: String,
    val emoji: String,
    val tags: List<String>
) {
    ALL("Tümü", "📦", emptyList()),

    // Attack Damage Items
    AD("AD", "⚔️", listOf("Damage")),
    CRIT("Kritik", "💥", listOf("CriticalStrike")),
    ATTACK_SPEED("Hız", "⚡", listOf("AttackSpeed")),
    LIFE_STEAL("Vampir", "🩸", listOf("LifeSteal")),
    LETHALITY("Öldürücü", "🗡️", listOf("ArmorPenetration")),

    // Ability Power Items
    AP("AP", "✨", listOf("SpellDamage")),
    MANA("Mana", "💧", listOf("Mana", "ManaRegen")),
    MAGIC_PEN("Büyü D.", "🔮", listOf("MagicPenetration")),

    // Tank Items
    HEALTH("Can", "❤️", listOf("Health", "HealthRegen")),
    ARMOR("Zırh", "🛡️", listOf("Armor")),
    MAGIC_RESIST("MR", "🔵", listOf("SpellBlock")),

    // Utility
    BOOTS("Bot", "👟", listOf("Boots")),
    SUPPORT("Destek", "🤝", listOf("GoldPer", "Aura")),
    CONSUMABLE("Sarf", "🧪", listOf("Consumable", "Trinket"))
}
