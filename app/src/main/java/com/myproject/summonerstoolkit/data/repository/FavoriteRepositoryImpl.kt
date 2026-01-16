package com.myproject.summonerstoolkit.data.repository

import com.myproject.summonerstoolkit.data.local.dao.FavoriteDao
import com.myproject.summonerstoolkit.data.local.entity.FavoriteEntity
import com.myproject.summonerstoolkit.domain.model.FavoriteChampion
import com.myproject.summonerstoolkit.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FavoriteRepositoryImpl @Inject constructor(
    private val favoriteDao: FavoriteDao
) : FavoriteRepository {

    override fun getAllFavorites(): Flow<List<FavoriteChampion>> {
        return favoriteDao.getAllFavorites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun isFavorite(championId: String): Flow<Boolean> {
        return favoriteDao.isFavorite(championId)
    }

    override suspend fun addFavorite(champion: FavoriteChampion) {
        favoriteDao.insertFavorite(champion.toEntity())
    }

    override suspend fun removeFavorite(championId: String) {
        favoriteDao.deleteFavoriteById(championId)
    }

    override suspend fun toggleFavorite(champion: FavoriteChampion) {
        val existing = favoriteDao.getFavoriteById(champion.championId)
        if (existing != null) {
            favoriteDao.deleteFavoriteById(champion.championId)
        } else {
            favoriteDao.insertFavorite(champion.toEntity())
        }
    }

    private fun FavoriteEntity.toDomain() = FavoriteChampion(
        championId = championId,
        championName = championName,
        imageUrl = imageUrl,
        addedAt = addedAt
    )

    private fun FavoriteChampion.toEntity() = FavoriteEntity(
        championId = championId,
        championName = championName,
        imageUrl = imageUrl,
        addedAt = addedAt
    )
}
