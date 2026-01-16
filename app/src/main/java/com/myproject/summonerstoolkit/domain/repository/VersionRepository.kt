package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow

interface VersionRepository {
    fun getLatestVersion(): Flow<Resource<String>>
    fun getCachedVersion(): String
}
