package com.myproject.summonerstoolkit.data.cache

import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.data.local.dao.CacheDao
import com.myproject.summonerstoolkit.data.local.entity.ApiCacheEntity
import com.myproject.summonerstoolkit.data.local.entity.CacheMetadataEntity
import com.myproject.summonerstoolkit.util.NetworkMonitor
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Cache strategy options for data fetching
 */
enum class CacheStrategy {
    /** Return cache if valid, otherwise fetch from network */
    CACHE_FIRST,
    /** Always try network first, fallback to cache on error */
    NETWORK_FIRST,
    /** Return cache immediately, then update from network */
    CACHE_THEN_NETWORK,
    /** Only return from cache, never fetch from network */
    CACHE_ONLY,
    /** Only fetch from network, never use cache */
    NETWORK_ONLY
}

@Singleton
class CacheManager @Inject constructor(
    private val cacheDao: CacheDao,
    private val analyticsManager: AnalyticsManager,
    private val networkMonitor: NetworkMonitor
) {
    companion object {
        // Cache TTL values
        const val TTL_CHAMPIONS = 24 * 60 * 60 * 1000L // 24 hours
        const val TTL_ITEMS = 24 * 60 * 60 * 1000L // 24 hours
        const val TTL_TIER_LIST = 6 * 60 * 60 * 1000L // 6 hours
        const val TTL_PATCH_NOTES = 12 * 60 * 60 * 1000L // 12 hours
        const val TTL_RUNES = 7 * 24 * 60 * 60 * 1000L // 7 days (runes change rarely)
        const val TTL_DEFAULT = 30 * 60 * 1000L // 30 minutes
    }

    /**
     * Fetches data using the specified cache strategy.
     * This is the primary method for offline-first data loading.
     */
    fun <T> fetchWithStrategy(
        cacheKey: String,
        ttl: Long = TTL_DEFAULT,
        strategy: CacheStrategy = CacheStrategy.CACHE_FIRST,
        fetchFromCache: suspend () -> T?,
        fetchFromNetwork: suspend () -> T,
        saveToCache: suspend (T) -> Unit
    ): Flow<Resource<T>> = flow {
        emit(Resource.Loading())

        when (strategy) {
            CacheStrategy.CACHE_ONLY -> {
                val cached = fetchFromCache()
                if (cached != null) {
                    emit(Resource.Success(cached))
                } else {
                    emit(Resource.Error("Önbellekte veri bulunamadı"))
                }
            }

            CacheStrategy.NETWORK_ONLY -> {
                try {
                    val data = fetchFromNetwork()
                    saveToCache(data)
                    emit(Resource.Success(data))
                } catch (e: Exception) {
                    emit(Resource.Error(e.message ?: "Ağ hatası"))
                }
            }

            CacheStrategy.CACHE_FIRST -> {
                // Check if cache is valid
                if (isCacheValid(cacheKey, ttl)) {
                    val cached = fetchFromCache()
                    if (cached != null) {
                        emit(Resource.Success(cached))
                        return@flow
                    }
                }

                // Cache invalid or empty, try network
                if (networkMonitor.isCurrentlyOnline()) {
                    try {
                        val data = fetchFromNetwork()
                        saveToCache(data)
                        updateCacheMetadata(cacheKey, "latest")
                        emit(Resource.Success(data))
                    } catch (e: Exception) {
                        // Network failed, try cache as fallback
                        val cached = fetchFromCache()
                        if (cached != null) {
                            emit(Resource.Success(cached))
                        } else {
                            emit(Resource.Error(e.message ?: "Veri yüklenemedi"))
                        }
                    }
                } else {
                    // Offline, use whatever cache we have
                    val cached = fetchFromCache()
                    if (cached != null) {
                        emit(Resource.Success(cached))
                    } else {
                        emit(Resource.Error("Çevrimdışı ve önbellekte veri yok"))
                    }
                }
            }

            CacheStrategy.NETWORK_FIRST -> {
                if (networkMonitor.isCurrentlyOnline()) {
                    try {
                        val data = fetchFromNetwork()
                        saveToCache(data)
                        updateCacheMetadata(cacheKey, "latest")
                        emit(Resource.Success(data))
                    } catch (e: Exception) {
                        // Network failed, try cache
                        val cached = fetchFromCache()
                        if (cached != null) {
                            emit(Resource.Success(cached))
                        } else {
                            emit(Resource.Error(e.message ?: "Veri yüklenemedi"))
                        }
                    }
                } else {
                    // Offline, use cache
                    val cached = fetchFromCache()
                    if (cached != null) {
                        emit(Resource.Success(cached))
                    } else {
                        emit(Resource.Error("Çevrimdışı ve önbellekte veri yok"))
                    }
                }
            }

            CacheStrategy.CACHE_THEN_NETWORK -> {
                // First emit cache if available
                val cached = fetchFromCache()
                if (cached != null) {
                    emit(Resource.Success(cached))
                }

                // Then try to update from network
                if (networkMonitor.isCurrentlyOnline()) {
                    try {
                        val data = fetchFromNetwork()
                        saveToCache(data)
                        updateCacheMetadata(cacheKey, "latest")
                        // Only emit if different from cache
                        if (data != cached) {
                            emit(Resource.Success(data))
                        }
                    } catch (e: Exception) {
                        // If we already emitted cache, don't emit error
                        if (cached == null) {
                            emit(Resource.Error(e.message ?: "Veri yüklenemedi"))
                        }
                    }
                }
            }
        }
    }

    /**
     * Determines the best cache strategy based on network state and data importance.
     */
    fun getBestStrategy(isImportant: Boolean = false): CacheStrategy {
        return when {
            !networkMonitor.isCurrentlyOnline() -> CacheStrategy.CACHE_ONLY
            networkMonitor.isConnectionMetered() && !isImportant -> CacheStrategy.CACHE_FIRST
            else -> CacheStrategy.CACHE_FIRST
        }
    }

    // Check if cache is valid
    suspend fun isCacheValid(key: String, ttl: Long = TTL_DEFAULT): Boolean {
        return withContext(Dispatchers.IO) {
            val metadata = cacheDao.getCacheMetadata(key)
            if (metadata == null || metadata.isStale) {
                return@withContext false
            }
            val age = System.currentTimeMillis() - metadata.lastSyncAt
            age < ttl
        }
    }

    // Get cache age in minutes
    suspend fun getCacheAgeMinutes(key: String): Long {
        return withContext(Dispatchers.IO) {
            val metadata = cacheDao.getCacheMetadata(key)
            if (metadata == null) return@withContext Long.MAX_VALUE
            (System.currentTimeMillis() - metadata.lastSyncAt) / (60 * 1000)
        }
    }

    // Mark cache as stale (needs refresh)
    suspend fun markAsStale(key: String) {
        withContext(Dispatchers.IO) {
            cacheDao.markCacheAsStale(key)
        }
    }

    // Update cache metadata
    suspend fun updateCacheMetadata(key: String, version: String) {
        withContext(Dispatchers.IO) {
            cacheDao.insertCacheMetadata(
                CacheMetadataEntity(
                    key = key,
                    lastSyncAt = System.currentTimeMillis(),
                    version = version,
                    isStale = false
                )
            )
        }
    }

    // Generic API cache
    suspend fun getCachedData(key: String): String? {
        return withContext(Dispatchers.IO) {
            cacheDao.getValidCache(key)?.data
        }
    }

    suspend fun cacheData(key: String, data: String, ttl: Long = TTL_DEFAULT) {
        withContext(Dispatchers.IO) {
            val expiresAt = System.currentTimeMillis() + ttl
            cacheDao.insertCache(
                ApiCacheEntity(
                    cacheKey = key,
                    data = data,
                    cachedAt = System.currentTimeMillis(),
                    expiresAt = expiresAt
                )
            )
        }
    }

    // Clear expired cache
    suspend fun clearExpiredCache() {
        withContext(Dispatchers.IO) {
            try {
                cacheDao.clearExpiredCache()
            } catch (e: Exception) {
                analyticsManager.logError("CacheManager", "Failed to clear expired cache", e)
            }
        }
    }

    // Clear all cache
    suspend fun clearAllCache() {
        withContext(Dispatchers.IO) {
            try {
                cacheDao.clearChampions()
                cacheDao.clearItems()
                cacheDao.clearAllMetadata()
            } catch (e: Exception) {
                analyticsManager.logError("CacheManager", "Failed to clear all cache", e)
            }
        }
    }

    // Get cache status for debugging/UI
    suspend fun getCacheStatus(): CacheStatus {
        return withContext(Dispatchers.IO) {
            val championsMetadata = cacheDao.getCacheMetadata(CacheDao.CACHE_KEY_CHAMPIONS)
            val itemsMetadata = cacheDao.getCacheMetadata(CacheDao.CACHE_KEY_ITEMS)

            CacheStatus(
                championsCount = cacheDao.getChampionCount(),
                championsCachedAt = championsMetadata?.lastSyncAt,
                championsVersion = championsMetadata?.version,
                championsStale = championsMetadata?.isStale ?: true,
                itemsCachedAt = itemsMetadata?.lastSyncAt,
                itemsVersion = itemsMetadata?.version,
                itemsStale = itemsMetadata?.isStale ?: true
            )
        }
    }
}

data class CacheStatus(
    val championsCount: Int,
    val championsCachedAt: Long?,
    val championsVersion: String?,
    val championsStale: Boolean,
    val itemsCachedAt: Long?,
    val itemsVersion: String?,
    val itemsStale: Boolean
) {
    fun getChampionsCacheAge(): String {
        if (championsCachedAt == null) return "Yok"
        val ageMinutes = (System.currentTimeMillis() - championsCachedAt) / (60 * 1000)
        return when {
            ageMinutes < 60 -> "${ageMinutes}dk önce"
            ageMinutes < 1440 -> "${ageMinutes / 60}sa önce"
            else -> "${ageMinutes / 1440}gün önce"
        }
    }

    fun getItemsCacheAge(): String {
        if (itemsCachedAt == null) return "Yok"
        val ageMinutes = (System.currentTimeMillis() - itemsCachedAt) / (60 * 1000)
        return when {
            ageMinutes < 60 -> "${ageMinutes}dk önce"
            ageMinutes < 1440 -> "${ageMinutes / 60}sa önce"
            else -> "${ageMinutes / 1440}gün önce"
        }
    }
}
