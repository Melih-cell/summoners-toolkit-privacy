package com.myproject.summonerstoolkit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "remote_config")
data class RemoteConfigEntity(
    @PrimaryKey
    val key: String,
    val jsonData: String,
    val version: Int,
    val lastUpdated: Long = System.currentTimeMillis()
)
