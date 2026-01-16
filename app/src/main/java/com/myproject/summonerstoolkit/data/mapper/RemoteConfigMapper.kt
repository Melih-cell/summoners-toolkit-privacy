package com.myproject.summonerstoolkit.data.mapper

import com.myproject.summonerstoolkit.data.remote.dto.RemotePatchHighlightDto
import com.myproject.summonerstoolkit.data.remote.dto.RemotePatchNoteDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteTierEntryDto
import com.myproject.summonerstoolkit.domain.model.ChampionRole
import com.myproject.summonerstoolkit.domain.model.HighlightType
import com.myproject.summonerstoolkit.domain.model.PatchHighlight
import com.myproject.summonerstoolkit.domain.model.PatchNote
import com.myproject.summonerstoolkit.domain.model.Tier
import com.myproject.summonerstoolkit.domain.model.TierListEntry
import com.myproject.summonerstoolkit.domain.model.Trend

/**
 * Mappers for converting remote DTOs to domain models
 */

fun RemotePatchNoteDto.toDomain(): PatchNote {
    return PatchNote(
        version = version,
        title = title,
        description = description,
        imageUrl = imageUrl,
        url = url,
        releaseDate = releaseDate,
        highlights = highlights.map { it.toDomain() }
    )
}

fun RemotePatchHighlightDto.toDomain(): PatchHighlight {
    return PatchHighlight(
        type = parseHighlightType(type),
        championName = championName,
        championId = championId,
        description = description
    )
}

private fun parseHighlightType(type: String): HighlightType {
    return when (type.uppercase()) {
        "BUFF" -> HighlightType.BUFF
        "NERF" -> HighlightType.NERF
        "ADJUST" -> HighlightType.ADJUST
        "NEW_CHAMPION" -> HighlightType.NEW_CHAMPION
        "REWORK" -> HighlightType.REWORK
        "NEW_SKIN" -> HighlightType.NEW_SKIN
        "BUGFIX" -> HighlightType.BUGFIX
        "SYSTEM" -> HighlightType.SYSTEM
        else -> HighlightType.SYSTEM
    }
}

fun RemoteTierEntryDto.toDomain(): TierListEntry {
    return TierListEntry(
        championId = championId,
        championName = championName,
        role = parseChampionRole(role),
        tier = parseTier(tier),
        winRate = winRate.toFloat(),
        pickRate = pickRate.toFloat(),
        banRate = banRate.toFloat(),
        trend = parseTrend(trend)
    )
}

fun parseChampionRole(role: String): ChampionRole {
    return when (role.uppercase()) {
        "TOP" -> ChampionRole.TOP
        "JUNGLE" -> ChampionRole.JUNGLE
        "MID", "MIDDLE" -> ChampionRole.MID
        "ADC", "BOT", "BOTTOM" -> ChampionRole.ADC
        "SUPPORT", "SUP" -> ChampionRole.SUPPORT
        else -> ChampionRole.MID
    }
}

fun parseTier(tier: String): Tier {
    return when (tier.uppercase()) {
        "S+", "S_PLUS" -> Tier.S_PLUS
        "S" -> Tier.S
        "A" -> Tier.A
        "B" -> Tier.B
        "C" -> Tier.C
        "D" -> Tier.D
        else -> Tier.B
    }
}

fun parseTrend(trend: String): Trend {
    return when (trend.uppercase()) {
        "RISING", "UP" -> Trend.RISING
        "FALLING", "DOWN" -> Trend.FALLING
        "STABLE" -> Trend.STABLE
        else -> Trend.STABLE
    }
}
