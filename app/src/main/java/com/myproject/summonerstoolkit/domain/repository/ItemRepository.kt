package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.GameMode
import com.myproject.summonerstoolkit.domain.model.Item
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow

interface ItemRepository {
    fun getItems(): Flow<Resource<List<Item>>>
    fun getItemsByGameMode(gameMode: GameMode): Flow<Resource<List<Item>>>
    fun getItemById(itemId: String): Flow<Resource<Item>>
    fun searchItems(query: String): Flow<Resource<List<Item>>>
    fun getItemsByCategory(tags: List<String>): Flow<Resource<List<Item>>>
}
