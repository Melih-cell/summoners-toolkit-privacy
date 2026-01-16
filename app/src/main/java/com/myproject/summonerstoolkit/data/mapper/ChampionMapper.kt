package com.myproject.summonerstoolkit.data.mapper

import com.myproject.summonerstoolkit.data.local.SkinPriceData
import com.myproject.summonerstoolkit.data.remote.dto.ChampionDetailDto
import com.myproject.summonerstoolkit.data.remote.dto.ChampionDto
import com.myproject.summonerstoolkit.data.remote.dto.ChampionInfoDto
import com.myproject.summonerstoolkit.data.remote.dto.ChampionStatsDto
import com.myproject.summonerstoolkit.data.remote.dto.PassiveDto
import com.myproject.summonerstoolkit.data.remote.dto.SkinDto
import com.myproject.summonerstoolkit.data.remote.dto.SpellDto
import com.myproject.summonerstoolkit.domain.model.Champion
import com.myproject.summonerstoolkit.domain.model.ChampionDetail
import com.myproject.summonerstoolkit.domain.model.ChampionInfo
import com.myproject.summonerstoolkit.domain.model.ChampionStats
import com.myproject.summonerstoolkit.domain.model.Passive
import com.myproject.summonerstoolkit.domain.model.Skin
import com.myproject.summonerstoolkit.domain.model.SkinTier
import com.myproject.summonerstoolkit.domain.model.Spell
import com.myproject.summonerstoolkit.util.Constants

fun ChampionDto.toDomain(version: String): Champion {
    return Champion(
        id = id,
        key = key,
        name = name,
        title = title,
        blurb = blurb,
        tags = tags,
        partype = partype,
        info = info.toDomain(),
        stats = stats.toDomain(),
        imageUrl = Constants.getChampionImageUrl(version, id)
    )
}

fun ChampionDetailDto.toDomain(version: String): ChampionDetail {
    return ChampionDetail(
        id = id,
        key = key,
        name = name,
        title = title,
        lore = lore,
        allyTips = allyTips,
        enemyTips = enemyTips,
        tags = tags,
        partype = partype,
        info = info.toDomain(),
        stats = stats.toDomain(),
        spells = spells.mapIndexed { index, spell -> spell.toDomain(version, index) },
        passive = passive.toDomain(version),
        skins = skins.map { it.toDomain(id) },
        imageUrl = Constants.getChampionImageUrl(version, id),
        splashUrl = Constants.getChampionSplashUrl(id)
    )
}

fun ChampionInfoDto.toDomain(): ChampionInfo {
    return ChampionInfo(
        attack = attack,
        defense = defense,
        magic = magic,
        difficulty = difficulty
    )
}

fun ChampionStatsDto.toDomain(): ChampionStats {
    return ChampionStats(
        hp = hp,
        hpPerLevel = hpPerLevel,
        mp = mp,
        mpPerLevel = mpPerLevel,
        moveSpeed = moveSpeed,
        armor = armor,
        armorPerLevel = armorPerLevel,
        spellBlock = spellBlock,
        spellBlockPerLevel = spellBlockPerLevel,
        attackRange = attackRange,
        hpRegen = hpRegen,
        hpRegenPerLevel = hpRegenPerLevel,
        mpRegen = mpRegen,
        mpRegenPerLevel = mpRegenPerLevel,
        attackDamage = attackDamage,
        attackDamagePerLevel = attackDamagePerLevel,
        attackSpeed = attackSpeed,
        attackSpeedPerLevel = attackSpeedPerLevel
    )
}

fun SpellDto.toDomain(version: String, index: Int): Spell {
    val spellKey = when (index) {
        0 -> "Q"
        1 -> "W"
        2 -> "E"
        3 -> "R"
        else -> ""
    }
    return Spell(
        id = id,
        name = "[$spellKey] $name",
        description = description,
        cooldown = cooldownBurn,
        cost = costBurn,
        range = rangeBurn,
        imageUrl = Constants.getSpellImageUrl(version, image.full)
    )
}

fun PassiveDto.toDomain(version: String): Passive {
    return Passive(
        name = "[P] $name",
        description = description,
        imageUrl = Constants.getPassiveImageUrl(version, image.full)
    )
}

fun SkinDto.toDomain(championId: String): Skin {
    val skinName = if (name == "default") "Klasik" else name

    // Önce gerçek fiyat veritabanına bak
    val priceData = SkinPriceData.getSkinPrice(championId, num)
    val (tier, price) = priceData ?: estimateSkinTierAndPrice(skinName, num, chromas)

    return Skin(
        id = id,
        num = num,
        name = skinName,
        chromas = chromas,
        splashUrl = Constants.getChampionSplashUrl(championId, num),
        loadingUrl = Constants.getChampionLoadingUrl(championId, num),
        rpPrice = price,
        skinTier = tier
    )
}

/**
 * Veritabanında olmayan skinler için tahmini fiyat
 * Gerçek fiyat bilgisi yoksa kullanılır
 */
private fun estimateSkinTierAndPrice(skinName: String, skinNum: Int, hasChroma: Boolean): Pair<SkinTier, Int> {
    // Default skin is free
    if (skinNum == 0) {
        return Pair(SkinTier.DEFAULT, 0)
    }

    val lowerName = skinName.lowercase()

    // Ultimate skins (3250 RP)
    val ultimateSkins = listOf(
        "pulsefire ezreal", "spirit guard udyr", "dj sona",
        "elementalist lux", "gun goddess miss fortune", "k/da all out seraphine"
    )
    if (ultimateSkins.any { lowerName.contains(it) }) {
        return Pair(SkinTier.ULTIMATE, 3250)
    }

    // Mythic/Prestige skins (special - usually earned)
    if (lowerName.contains("prestige") || lowerName.contains("mythic") ||
        lowerName.contains("hextech") || lowerName.contains("crystalis")) {
        return Pair(SkinTier.MYTHIC, 0)
    }

    // Legendary skins (1820 RP)
    val legendaryKeywords = listOf(
        "god-king", "spirit blossom", "storm dragon", "galaxy slayer",
        "dark cosmic", "eclipse", "high noon", "dunkmaster", "final boss",
        "aether wing", "battle queen", "snow moon"
    )
    if (legendaryKeywords.any { lowerName.contains(it) }) {
        return Pair(SkinTier.LEGENDARY, 1820)
    }

    // Epic skins (1350 RP) - Most modern skins with chromas
    if (hasChroma) {
        return Pair(SkinTier.EPIC, 1350)
    }

    // Default to Epic for unknown skins
    return Pair(SkinTier.EPIC, 1350)
}
