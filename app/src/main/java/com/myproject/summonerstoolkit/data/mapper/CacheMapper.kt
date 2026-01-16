package com.myproject.summonerstoolkit.data.mapper

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.myproject.summonerstoolkit.data.local.entity.ChampionCacheEntity
import com.myproject.summonerstoolkit.data.local.entity.ItemCacheEntity
import com.myproject.summonerstoolkit.domain.model.Champion
import com.myproject.summonerstoolkit.domain.model.ChampionInfo
import com.myproject.summonerstoolkit.domain.model.ChampionStats
import com.myproject.summonerstoolkit.domain.model.Item
import com.myproject.summonerstoolkit.domain.model.ItemGold

private val gson = Gson()

// Champion -> ChampionCacheEntity
fun Champion.toCacheEntity(): ChampionCacheEntity {
    return ChampionCacheEntity(
        championId = id,
        championKey = key,
        name = name,
        title = title,
        blurb = blurb,
        tags = gson.toJson(tags),
        partype = partype,
        infoAttack = info.attack,
        infoDefense = info.defense,
        infoMagic = info.magic,
        infoDifficulty = info.difficulty,
        statsHp = stats.hp,
        statsHpPerLevel = stats.hpPerLevel,
        statsMp = stats.mp,
        statsMpPerLevel = stats.mpPerLevel,
        statsMoveSpeed = stats.moveSpeed,
        statsArmor = stats.armor,
        statsArmorPerLevel = stats.armorPerLevel,
        statsSpellBlock = stats.spellBlock,
        statsSpellBlockPerLevel = stats.spellBlockPerLevel,
        statsAttackRange = stats.attackRange,
        statsHpRegen = stats.hpRegen,
        statsHpRegenPerLevel = stats.hpRegenPerLevel,
        statsMpRegen = stats.mpRegen,
        statsMpRegenPerLevel = stats.mpRegenPerLevel,
        statsAttackDamage = stats.attackDamage,
        statsAttackDamagePerLevel = stats.attackDamagePerLevel,
        statsAttackSpeed = stats.attackSpeed,
        statsAttackSpeedPerLevel = stats.attackSpeedPerLevel,
        imageUrl = imageUrl,
        version = ""
    )
}

// ChampionCacheEntity -> Champion
fun ChampionCacheEntity.toDomain(): Champion {
    val tagsType = object : TypeToken<List<String>>() {}.type
    val tagsList: List<String> = gson.fromJson(tags, tagsType) ?: emptyList()

    return Champion(
        id = championId,
        key = championKey,
        name = name,
        title = title,
        blurb = blurb,
        tags = tagsList,
        partype = partype,
        info = ChampionInfo(
            attack = infoAttack,
            defense = infoDefense,
            magic = infoMagic,
            difficulty = infoDifficulty
        ),
        stats = ChampionStats(
            hp = statsHp,
            hpPerLevel = statsHpPerLevel,
            mp = statsMp,
            mpPerLevel = statsMpPerLevel,
            moveSpeed = statsMoveSpeed,
            armor = statsArmor,
            armorPerLevel = statsArmorPerLevel,
            spellBlock = statsSpellBlock,
            spellBlockPerLevel = statsSpellBlockPerLevel,
            attackRange = statsAttackRange,
            hpRegen = statsHpRegen,
            hpRegenPerLevel = statsHpRegenPerLevel,
            mpRegen = statsMpRegen,
            mpRegenPerLevel = statsMpRegenPerLevel,
            attackDamage = statsAttackDamage,
            attackDamagePerLevel = statsAttackDamagePerLevel,
            attackSpeed = statsAttackSpeed,
            attackSpeedPerLevel = statsAttackSpeedPerLevel
        ),
        imageUrl = imageUrl
    )
}

// Item -> ItemCacheEntity
fun Item.toCacheEntity(): ItemCacheEntity {
    return ItemCacheEntity(
        itemId = id,
        name = name,
        description = description,
        plaintext = plaintext,
        goldBase = gold.base,
        goldTotal = gold.total,
        goldSell = gold.sell,
        goldPurchasable = gold.purchasable,
        imageUrl = imageUrl,
        tags = gson.toJson(tags),
        stats = gson.toJson(stats),
        from = gson.toJson(from),
        into = gson.toJson(into),
        isSummonersRift = isSummonersRift,
        isAram = isAram,
        version = ""
    )
}

// ItemCacheEntity -> Item
fun ItemCacheEntity.toDomain(): Item {
    val tagsType = object : TypeToken<List<String>>() {}.type
    val statsType = object : TypeToken<Map<String, Double>>() {}.type
    val stringsType = object : TypeToken<List<String>>() {}.type

    val tagsList: List<String> = gson.fromJson(tags, tagsType) ?: emptyList()
    val statsMap: Map<String, Double> = gson.fromJson(stats, statsType) ?: emptyMap()
    val fromList: List<String> = gson.fromJson(from, stringsType) ?: emptyList()
    val intoList: List<String> = gson.fromJson(into, stringsType) ?: emptyList()

    return Item(
        id = itemId,
        name = name,
        description = description,
        plaintext = plaintext,
        gold = ItemGold(
            base = goldBase,
            total = goldTotal,
            sell = goldSell,
            purchasable = goldPurchasable
        ),
        tags = tagsList,
        stats = statsMap,
        from = fromList,
        into = intoList,
        imageUrl = imageUrl,
        isSummonersRift = isSummonersRift,
        isAram = isAram
    )
}
