package com.myproject.summonerstoolkit.data.repository

import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.data.cache.CacheManager
import com.myproject.summonerstoolkit.data.local.dao.CacheDao
import com.myproject.summonerstoolkit.data.local.entity.ChampionCacheEntity
import com.myproject.summonerstoolkit.data.mapper.toCacheEntity
import com.myproject.summonerstoolkit.data.mapper.toDomain
import com.myproject.summonerstoolkit.data.remote.api.DataDragonApi
import com.myproject.summonerstoolkit.domain.model.Champion
import com.myproject.summonerstoolkit.domain.model.ChampionDetail
import com.myproject.summonerstoolkit.domain.repository.ChampionRepository
import com.myproject.summonerstoolkit.domain.repository.VersionRepository
import com.myproject.summonerstoolkit.util.Constants
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ChampionRepositoryImpl @Inject constructor(
    private val api: DataDragonApi,
    private val versionRepository: VersionRepository,
    private val cacheDao: CacheDao,
    private val cacheManager: CacheManager,
    private val analyticsManager: AnalyticsManager
) : ChampionRepository {

    // In-memory cache for faster access
    private var memoryCache: List<Champion> = emptyList()

    override fun getChampions(): Flow<Resource<List<Champion>>> = flow {
        emit(Resource.Loading())

        try {
            // First, try to load from Room cache
            val cachedChampions = withContext(Dispatchers.IO) {
                cacheDao.getAllChampionsList()
            }

            if (cachedChampions.isNotEmpty()) {
                val champions = cachedChampions.map { entity: ChampionCacheEntity ->
                    entity.toDomain()
                }.sortedBy { it.name }
                memoryCache = champions
                emit(Resource.Success(champions))

                // Check if cache is still valid
                val isCacheValid = cacheManager.isCacheValid(
                    CacheDao.CACHE_KEY_CHAMPIONS,
                    CacheManager.TTL_CHAMPIONS
                )

                if (isCacheValid) {
                    return@flow
                }
            }

            // Fetch fresh data from API
            val version = versionRepository.getCachedVersion()
            val response = api.getChampions(version, Constants.LANGUAGE_TR)
            val champions = response.data.values.map { it.toDomain(version) }
                .sortedBy { it.name }

            // Save to Room cache
            withContext(Dispatchers.IO) {
                cacheDao.syncChampions(
                    champions.map { it.toCacheEntity() },
                    version
                )
            }

            memoryCache = champions
            analyticsManager.logFeatureUsage("champions_loaded_from_api")
            emit(Resource.Success(champions))

        } catch (e: Exception) {
            analyticsManager.logError("ChampionRepository", "Failed to load champions", e)

            // Return memory cache or Room cache on error
            if (memoryCache.isNotEmpty()) {
                emit(Resource.Success(memoryCache))
            } else {
                val cachedChampions = withContext(Dispatchers.IO) {
                    cacheDao.getAllChampionsList()
                }
                if (cachedChampions.isNotEmpty()) {
                    val champions = cachedChampions.map { entity: ChampionCacheEntity ->
                        entity.toDomain()
                    }.sortedBy { it.name }
                    emit(Resource.Success(champions))
                } else {
                    emit(Resource.Error(e.message ?: "Şampiyonlar yüklenemedi"))
                }
            }
        }
    }

    override fun getChampionDetail(championId: String): Flow<Resource<ChampionDetail>> = flow {
        emit(Resource.Loading())
        try {
            val version = versionRepository.getCachedVersion()
            val response = api.getChampionDetail(version, championId, Constants.LANGUAGE_TR)
            val championDetail = response.data.values.first().toDomain(version)
            analyticsManager.logChampionView(championId, championDetail.name)
            emit(Resource.Success(championDetail))
        } catch (e: Exception) {
            analyticsManager.logError("ChampionRepository", "Failed to load champion detail: $championId", e)
            emit(Resource.Error(e.message ?: "Şampiyon detayları yüklenemedi"))
        }
    }

    override fun searchChampions(query: String): Flow<Resource<List<Champion>>> = flow {
        val searchList = if (memoryCache.isNotEmpty()) {
            memoryCache
        } else {
            withContext(Dispatchers.IO) {
                cacheDao.getAllChampionsList()
            }.map { entity: ChampionCacheEntity -> entity.toDomain() }
        }

        val filtered = searchList.filter { champion ->
            champion.name.contains(query, ignoreCase = true) ||
            champion.title.contains(query, ignoreCase = true)
        }
        emit(Resource.Success(filtered))
    }

    override fun getChampionsByTag(tag: String): Flow<Resource<List<Champion>>> = flow {
        val searchList = if (memoryCache.isNotEmpty()) {
            memoryCache
        } else {
            withContext(Dispatchers.IO) {
                cacheDao.getAllChampionsList()
            }.map { entity: ChampionCacheEntity -> entity.toDomain() }
        }

        val filtered = if (tag.isBlank()) {
            searchList
        } else {
            searchList.filter { it.tags.contains(tag) }
        }
        emit(Resource.Success(filtered))
    }
}
