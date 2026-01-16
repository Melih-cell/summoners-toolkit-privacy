package com.myproject.summonerstoolkit.domain.usecase

import com.myproject.summonerstoolkit.domain.model.Champion
import com.myproject.summonerstoolkit.domain.repository.ChampionRepository
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetChampionsUseCase @Inject constructor(
    private val repository: ChampionRepository
) {
    operator fun invoke(): Flow<Resource<List<Champion>>> {
        return repository.getChampions()
    }
}
