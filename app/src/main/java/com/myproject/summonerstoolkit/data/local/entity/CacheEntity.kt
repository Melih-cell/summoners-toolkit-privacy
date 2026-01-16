package com.myproject.summonerstoolkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "champion_cache")
data class ChampionCacheEntity(
    @PrimaryKey
    val championId: String,
    val championKey: String,
    val name: String,
    val title: String,
    val blurb: String,
    val tags: String, // JSON string of tags list
    val partype: String,
    val infoAttack: Int,
    val infoDefense: Int,
    val infoMagic: Int,
    val infoDifficulty: Int,
    val statsHp: Double,
    val statsHpPerLevel: Double,
    val statsMp: Double,
    val statsMpPerLevel: Double,
    val statsMoveSpeed: Double,
    val statsArmor: Double,
    val statsArmorPerLevel: Double,
    val statsSpellBlock: Double,
    val statsSpellBlockPerLevel: Double,
    val statsAttackRange: Double,
    val statsHpRegen: Double,
    val statsHpRegenPerLevel: Double,
    val statsMpRegen: Double,
    val statsMpRegenPerLevel: Double,
    val statsAttackDamage: Double,
    val statsAttackDamagePerLevel: Double,
    val statsAttackSpeed: Double,
    val statsAttackSpeedPerLevel: Double,
    val imageUrl: String,
    val version: String,
    val cachedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "item_cache")
data class ItemCacheEntity(
    @PrimaryKey
    val itemId: String,
    val name: String,
    val description: String,
    val plaintext: String,
    val goldBase: Int,
    val goldTotal: Int,
    val goldSell: Int,
    val goldPurchasable: Boolean,
    val imageUrl: String,
    val tags: String, // JSON string of tags list
    val stats: String, // JSON string of stats map
    val from: String, // JSON string of from list
    val into: String, // JSON string of into list
    val isSummonersRift: Boolean,
    val isAram: Boolean,
    val version: String,
    val cachedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "api_cache")
data class ApiCacheEntity(
    @PrimaryKey
    val cacheKey: String,
    val data: String, // JSON string
    val cachedAt: Long = System.currentTimeMillis(),
    val expiresAt: Long
)

@Entity(tableName = "cache_metadata")
data class CacheMetadataEntity(
    @PrimaryKey
    val key: String,
    val lastSyncAt: Long,
    val version: String,
    val isStale: Boolean = false
)
