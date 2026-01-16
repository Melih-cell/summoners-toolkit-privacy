package com.myproject.summonerstoolkit.data.repository

import com.myproject.summonerstoolkit.data.remote.api.DataDragonApi
import com.myproject.summonerstoolkit.domain.repository.VersionRepository
import com.myproject.summonerstoolkit.util.Constants
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VersionRepositoryImpl @Inject constructor(
    private val api: DataDragonApi
) : VersionRepository {

    private var cachedVersion: String = Constants.DEFAULT_GAME_VERSION

    override fun getLatestVersion(): Flow<Resource<String>> = flow {
        emit(Resource.Loading())
        try {
            val versions = api.getVersions()
            if (versions.isNotEmpty()) {
                cachedVersion = versions.first()
                emit(Resource.Success(cachedVersion))
            } else {
                emit(Resource.Success(Constants.DEFAULT_GAME_VERSION))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Failed to fetch version", Constants.DEFAULT_GAME_VERSION))
        }
    }

    override fun getCachedVersion(): String = cachedVersion
}
