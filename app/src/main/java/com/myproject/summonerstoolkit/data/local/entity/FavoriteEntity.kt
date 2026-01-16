package com.myproject.summonerstoolkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey
    val championId: String,
    val championName: String,
    val imageUrl: String,
    val addedAt: Long = System.currentTimeMillis()
)
