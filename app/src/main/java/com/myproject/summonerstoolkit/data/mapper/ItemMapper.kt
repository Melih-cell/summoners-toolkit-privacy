package com.myproject.summonerstoolkit.data.mapper

import com.myproject.summonerstoolkit.data.remote.dto.ItemDto
import com.myproject.summonerstoolkit.data.remote.dto.ItemGoldDto
import com.myproject.summonerstoolkit.domain.model.Item
import com.myproject.summonerstoolkit.domain.model.ItemGold
import com.myproject.summonerstoolkit.util.Constants

fun ItemDto.toDomain(itemId: String, version: String): Item {
    return Item(
        id = itemId,
        name = name,
        description = description,
        plaintext = plaintext,
        tags = tags,
        gold = gold.toDomain(),
        stats = stats,
        from = from ?: emptyList(),
        into = into ?: emptyList(),
        imageUrl = Constants.getItemImageUrl(version, itemId),
        isSummonersRift = maps["11"] == true,
        isAram = maps["12"] == true
    )
}

fun ItemGoldDto.toDomain(): ItemGold {
    return ItemGold(
        base = base,
        total = total,
        sell = sell,
        purchasable = purchasable
    )
}
