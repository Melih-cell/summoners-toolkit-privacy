package com.myproject.summonerstoolkit.data.repository

import com.myproject.summonerstoolkit.data.local.ChampionDataProvider
import com.myproject.summonerstoolkit.data.mapper.toDomain
import com.myproject.summonerstoolkit.domain.model.ChampionRole
import com.myproject.summonerstoolkit.domain.model.TierListEntry
import com.myproject.summonerstoolkit.domain.repository.TierListRepository
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class TierListRepositoryImpl @Inject constructor(
    private val remoteConfigRepository: RemoteConfigRepository
) : TierListRepository {

    // Cache for tier list data
    private var cachedTierList: List<TierListEntry>? = null

    override fun getTierList(): Flow<Resource<List<TierListEntry>>> = flow {
        emit(Resource.Loading())
        try {
            // Try to get from remote config
            val remoteTierList = remoteConfigRepository.getTierList()
            if (remoteTierList != null && remoteTierList.entries.isNotEmpty()) {
                val domainTierList = remoteTierList.entries.map { it.toDomain() }
                cachedTierList = domainTierList
                emit(Resource.Success(domainTierList))
            } else {
                // Fallback to local data
                val fallbackData = ChampionDataProvider.getTierList()
                cachedTierList = fallbackData
                emit(Resource.Success(fallbackData))
            }
        } catch (e: Exception) {
            // On error, return fallback data
            val fallbackData = ChampionDataProvider.getTierList()
            cachedTierList = fallbackData
            emit(Resource.Success(fallbackData))
        }
    }

    override fun getTierListByRole(role: ChampionRole): Flow<Resource<List<TierListEntry>>> = flow {
        emit(Resource.Loading())
        try {
            // Use cached data if available
            val tierList = cachedTierList ?: run {
                val remoteTierList = remoteConfigRepository.getTierList()
                if (remoteTierList != null && remoteTierList.entries.isNotEmpty()) {
                    remoteTierList.entries.map { it.toDomain() }
                } else {
                    ChampionDataProvider.getTierList()
                }
            }

            val filteredList = tierList.filter { it.role == role }
            emit(Resource.Success(filteredList))
        } catch (e: Exception) {
            val fallbackData = ChampionDataProvider.getTierList().filter { it.role == role }
            emit(Resource.Success(fallbackData))
        }
    }

    override suspend fun refreshTierList(): Boolean {
        return try {
            val remoteTierList = remoteConfigRepository.getTierList(forceRefresh = true)
            if (remoteTierList != null && remoteTierList.entries.isNotEmpty()) {
                cachedTierList = remoteTierList.entries.map { it.toDomain() }
                true
            } else {
                false
            }
        } catch (e: Exception) {
            false
        }
    }
}
