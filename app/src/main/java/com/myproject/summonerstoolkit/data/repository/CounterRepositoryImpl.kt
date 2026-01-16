package com.myproject.summonerstoolkit.data.repository

import com.myproject.summonerstoolkit.data.local.CounterDataProvider
import com.myproject.summonerstoolkit.domain.model.CounterData
import com.myproject.summonerstoolkit.domain.repository.CounterRepository
import com.myproject.summonerstoolkit.util.Resource
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CounterRepositoryImpl @Inject constructor(
    private val counterDataProvider: CounterDataProvider
) : CounterRepository {

    override suspend fun getCounterData(championId: String): Resource<CounterData> {
        val data = counterDataProvider.getCounterData(championId)
        return if (data != null) {
            Resource.Success(data)
        } else {
            Resource.Error("Bu şampiyon için counter bilgisi bulunamadı")
        }
    }

    override fun hasCounterData(championId: String): Boolean {
        return counterDataProvider.getCounterData(championId) != null
    }
}
