package com.myproject.summonerstoolkit.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.myproject.summonerstoolkit.data.local.dao.CacheDao
import com.myproject.summonerstoolkit.data.local.dao.FavoriteDao
import com.myproject.summonerstoolkit.data.local.dao.RemoteConfigDao
import com.myproject.summonerstoolkit.data.local.entity.ApiCacheEntity
import com.myproject.summonerstoolkit.data.local.entity.CacheMetadataEntity
import com.myproject.summonerstoolkit.data.local.entity.ChampionCacheEntity
import com.myproject.summonerstoolkit.data.local.entity.FavoriteEntity
import com.myproject.summonerstoolkit.data.local.entity.ItemCacheEntity
import com.myproject.summonerstoolkit.data.local.entity.RemoteConfigEntity

@Database(
    entities = [
        FavoriteEntity::class,
        RemoteConfigEntity::class,
        ChampionCacheEntity::class,
        ItemCacheEntity::class,
        ApiCacheEntity::class,
        CacheMetadataEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao
    abstract fun remoteConfigDao(): RemoteConfigDao
    abstract fun cacheDao(): CacheDao
}
