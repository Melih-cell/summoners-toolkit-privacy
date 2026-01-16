package com.myproject.summonerstoolkit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.myproject.summonerstoolkit.data.local.entity.RemoteConfigEntity

@Dao
interface RemoteConfigDao {

    @Query("SELECT * FROM remote_config WHERE `key` = :key")
    suspend fun getConfig(key: String): RemoteConfigEntity?

    @Query("SELECT version FROM remote_config WHERE `key` = :key")
    suspend fun getVersion(key: String): Int?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConfig(config: RemoteConfigEntity)

    @Query("DELETE FROM remote_config WHERE `key` = :key")
    suspend fun deleteConfig(key: String)

    @Query("SELECT lastUpdated FROM remote_config WHERE `key` = :key")
    suspend fun getLastUpdated(key: String): Long?
}
