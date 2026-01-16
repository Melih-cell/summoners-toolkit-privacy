package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.RunePath
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow

interface RuneRepository {
    fun getRunes(): Flow<Resource<List<RunePath>>>
    fun getRunePathByKey(key: String): Flow<Resource<RunePath>>
}
