package com.myproject.summonerstoolkit.data.repository

import com.myproject.summonerstoolkit.data.mapper.toDomain
import com.myproject.summonerstoolkit.data.remote.api.DataDragonApi
import com.myproject.summonerstoolkit.domain.model.GameMode
import com.myproject.summonerstoolkit.domain.model.Item
import com.myproject.summonerstoolkit.domain.repository.ItemRepository
import com.myproject.summonerstoolkit.domain.repository.VersionRepository
import com.myproject.summonerstoolkit.util.Constants
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ItemRepositoryImpl @Inject constructor(
    private val api: DataDragonApi,
    private val versionRepository: VersionRepository
) : ItemRepository {

    private var cachedSummonersRiftItems: List<Item> = emptyList()
    private var cachedAramItems: List<Item> = emptyList()
    private var cachedItems: List<Item> = emptyList()

    override fun getItems(): Flow<Resource<List<Item>>> = flow {
        emit(Resource.Loading())
        try {
            val version = versionRepository.getCachedVersion()
            val response = api.getItems(version, Constants.LANGUAGE_TR)

            val allItems = response.data.map { (id, dto) -> dto.toDomain(id, version) }
                .filter { it.gold.purchasable }

            // Summoner's Rift items - remove duplicates by name, keep highest cost version
            cachedSummonersRiftItems = allItems
                .filter { it.isSummonersRift && !it.isAram }
                .groupBy { it.name }
                .map { (_, items) -> items.maxByOrNull { it.gold.total } ?: items.first() }
                .sortedBy { it.name }

            // ARAM only items (items that are ARAM but not in Summoner's Rift)
            cachedAramItems = allItems
                .filter { it.isAram && !it.isSummonersRift }
                .groupBy { it.name }
                .map { (_, items) -> items.maxByOrNull { it.gold.total } ?: items.first() }
                .sortedBy { it.name }

            // Default to Summoner's Rift items
            cachedItems = cachedSummonersRiftItems
            emit(Resource.Success(cachedSummonersRiftItems))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Eşyalar yüklenemedi"))
        }
    }

    override fun getItemsByGameMode(gameMode: GameMode): Flow<Resource<List<Item>>> = flow {
        val items = when (gameMode) {
            GameMode.SUMMONERS_RIFT -> cachedSummonersRiftItems
            GameMode.ARAM -> cachedAramItems
        }
        cachedItems = items
        emit(Resource.Success(items))
    }

    override fun getItemById(itemId: String): Flow<Resource<Item>> = flow {
        val item = cachedItems.find { it.id == itemId }
            ?: cachedSummonersRiftItems.find { it.id == itemId }
            ?: cachedAramItems.find { it.id == itemId }
        if (item != null) {
            emit(Resource.Success(item))
        } else {
            emit(Resource.Error("Eşya bulunamadı"))
        }
    }

    override fun searchItems(query: String): Flow<Resource<List<Item>>> = flow {
        val filtered = cachedItems.filter { item ->
            item.name.contains(query, ignoreCase = true) ||
            item.plaintext.contains(query, ignoreCase = true)
        }
        emit(Resource.Success(filtered))
    }

    override fun getItemsByCategory(tags: List<String>): Flow<Resource<List<Item>>> = flow {
        val filtered = if (tags.isEmpty()) {
            cachedItems
        } else {
            cachedItems.filter { item ->
                tags.any { tag -> item.tags.contains(tag) }
            }
        }
        emit(Resource.Success(filtered))
    }
}
