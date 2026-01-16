package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.CounterData
import com.myproject.summonerstoolkit.util.Resource

interface CounterRepository {
    suspend fun getCounterData(championId: String): Resource<CounterData>
    fun hasCounterData(championId: String): Boolean
}
