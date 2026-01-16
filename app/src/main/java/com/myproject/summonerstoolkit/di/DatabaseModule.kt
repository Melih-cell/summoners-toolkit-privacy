package com.myproject.summonerstoolkit.di

import android.content.Context
import androidx.room.Room
import com.myproject.summonerstoolkit.data.local.AppDatabase
import com.myproject.summonerstoolkit.data.local.dao.CacheDao
import com.myproject.summonerstoolkit.data.local.dao.FavoriteDao
import com.myproject.summonerstoolkit.data.local.dao.RemoteConfigDao
import com.myproject.summonerstoolkit.util.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            Constants.DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideFavoriteDao(database: AppDatabase): FavoriteDao {
        return database.favoriteDao()
    }

    @Provides
    @Singleton
    fun provideRemoteConfigDao(database: AppDatabase): RemoteConfigDao {
        return database.remoteConfigDao()
    }

    @Provides
    @Singleton
    fun provideCacheDao(database: AppDatabase): CacheDao {
        return database.cacheDao()
    }
}
