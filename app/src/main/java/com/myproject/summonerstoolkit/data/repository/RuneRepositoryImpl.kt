package com.myproject.summonerstoolkit.data.repository

import com.myproject.summonerstoolkit.data.mapper.toDomain
import com.myproject.summonerstoolkit.data.remote.api.DataDragonApi
import com.myproject.summonerstoolkit.domain.model.RunePath
import com.myproject.summonerstoolkit.domain.repository.RuneRepository
import com.myproject.summonerstoolkit.domain.repository.VersionRepository
import com.myproject.summonerstoolkit.util.Constants
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RuneRepositoryImpl @Inject constructor(
    private val api: DataDragonApi,
    private val versionRepository: VersionRepository
) : RuneRepository {

    private var cachedRunes: List<RunePath> = emptyList()

    override fun getRunes(): Flow<Resource<List<RunePath>>> = flow {
        emit(Resource.Loading())
        try {
            val version = versionRepository.getCachedVersion()
            val response = api.getRunes(version, Constants.LANGUAGE_TR)
            val runes = response.map { it.toDomain() }
            cachedRunes = runes
            emit(Resource.Success(runes))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Rünler yüklenemedi"))
        }
    }

    override fun getRunePathByKey(key: String): Flow<Resource<RunePath>> = flow {
        val runePath = cachedRunes.find { it.key == key }
        if (runePath != null) {
            emit(Resource.Success(runePath))
        } else {
            emit(Resource.Error("Rün yolu bulunamadı"))
        }
    }
}
