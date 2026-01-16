package com.myproject.summonerstoolkit.domain.usecase

import com.myproject.summonerstoolkit.domain.model.ChampionDetail
import com.myproject.summonerstoolkit.domain.repository.ChampionRepository
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetChampionDetailUseCase @Inject constructor(
    private val repository: ChampionRepository
) {
    operator fun invoke(championId: String): Flow<Resource<ChampionDetail>> {
        return repository.getChampionDetail(championId)
    }
}
