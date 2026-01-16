package com.myproject.summonerstoolkit.data.local.dao

import androidx.room.*
import com.myproject.summonerstoolkit.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CacheDao {

    // Champion Cache
    @Query("SELECT * FROM champion_cache")
    fun getAllChampions(): Flow<List<ChampionCacheEntity>>

    @Query("SELECT * FROM champion_cache")
    suspend fun getAllChampionsList(): List<ChampionCacheEntity>

    @Query("SELECT * FROM champion_cache WHERE championId = :championId")
    suspend fun getChampion(championId: String): ChampionCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChampions(champions: List<ChampionCacheEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChampion(champion: ChampionCacheEntity)

    @Query("DELETE FROM champion_cache")
    suspend fun clearChampions()

    @Query("SELECT COUNT(*) FROM champion_cache")
    suspend fun getChampionCount(): Int

    @Query("SELECT MAX(cachedAt) FROM champion_cache")
    suspend fun getChampionLastCacheTime(): Long?

    // Item Cache
    @Query("SELECT * FROM item_cache")
    fun getAllItems(): Flow<List<ItemCacheEntity>>

    @Query("SELECT * FROM item_cache")
    suspend fun getAllItemsList(): List<ItemCacheEntity>

    @Query("SELECT * FROM item_cache WHERE itemId = :itemId")
    suspend fun getItem(itemId: String): ItemCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<ItemCacheEntity>)

    @Query("DELETE FROM item_cache")
    suspend fun clearItems()

    @Query("SELECT MAX(cachedAt) FROM item_cache")
    suspend fun getItemLastCacheTime(): Long?

    // API Cache (Generic)
    @Query("SELECT * FROM api_cache WHERE cacheKey = :key AND expiresAt > :currentTime")
    suspend fun getValidCache(key: String, currentTime: Long = System.currentTimeMillis()): ApiCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCache(cache: ApiCacheEntity)

    @Query("DELETE FROM api_cache WHERE cacheKey = :key")
    suspend fun deleteCache(key: String)

    @Query("DELETE FROM api_cache WHERE expiresAt < :currentTime")
    suspend fun clearExpiredCache(currentTime: Long = System.currentTimeMillis())

    // Cache Metadata
    @Query("SELECT * FROM cache_metadata WHERE `key` = :key")
    suspend fun getCacheMetadata(key: String): CacheMetadataEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCacheMetadata(metadata: CacheMetadataEntity)

    @Query("UPDATE cache_metadata SET isStale = 1 WHERE `key` = :key")
    suspend fun markCacheAsStale(key: String)

    @Query("DELETE FROM cache_metadata")
    suspend fun clearAllMetadata()

    // Transaction for full sync
    @Transaction
    suspend fun syncChampions(champions: List<ChampionCacheEntity>, version: String) {
        clearChampions()
        insertChampions(champions)
        insertCacheMetadata(
            CacheMetadataEntity(
                key = CACHE_KEY_CHAMPIONS,
                lastSyncAt = System.currentTimeMillis(),
                version = version,
                isStale = false
            )
        )
    }

    @Transaction
    suspend fun syncItems(items: List<ItemCacheEntity>, version: String) {
        clearItems()
        insertItems(items)
        insertCacheMetadata(
            CacheMetadataEntity(
                key = CACHE_KEY_ITEMS,
                lastSyncAt = System.currentTimeMillis(),
                version = version,
                isStale = false
            )
        )
    }

    companion object {
        const val CACHE_KEY_CHAMPIONS = "champions"
        const val CACHE_KEY_ITEMS = "items"
        const val CACHE_KEY_VERSION = "version"
    }
}
