package com.myproject.summonerstoolkit.data.mapper

import com.myproject.summonerstoolkit.data.remote.dto.RuneDto
import com.myproject.summonerstoolkit.data.remote.dto.RunePathDto
import com.myproject.summonerstoolkit.data.remote.dto.RuneSlotDto
import com.myproject.summonerstoolkit.domain.model.Rune
import com.myproject.summonerstoolkit.domain.model.RunePath
import com.myproject.summonerstoolkit.domain.model.RuneSlot
import com.myproject.summonerstoolkit.util.Constants

fun RunePathDto.toDomain(): RunePath {
    return RunePath(
        id = id,
        key = key,
        name = name,
        icon = icon,
        iconUrl = Constants.getRuneImageUrl(icon),
        slots = slots.map { it.toDomain() }
    )
}

fun RuneSlotDto.toDomain(): RuneSlot {
    return RuneSlot(
        runes = runes.map { it.toDomain() }
    )
}

fun RuneDto.toDomain(): Rune {
    return Rune(
        id = id,
        key = key,
        name = name,
        shortDesc = shortDesc,
        longDesc = longDesc,
        iconUrl = Constants.getRuneImageUrl(icon)
    )
}
