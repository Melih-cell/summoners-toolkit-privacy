package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.FavoriteChampion
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    fun getAllFavorites(): Flow<List<FavoriteChampion>>
    fun isFavorite(championId: String): Flow<Boolean>
    suspend fun addFavorite(champion: FavoriteChampion)
    suspend fun removeFavorite(championId: String)
    suspend fun toggleFavorite(champion: FavoriteChampion)
}
