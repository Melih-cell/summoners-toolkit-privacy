package com.myproject.summonerstoolkit.domain.model

data class FavoriteChampion(
    val championId: String,
    val championName: String,
    val imageUrl: String,
    val addedAt: Long = System.currentTimeMillis()
)
