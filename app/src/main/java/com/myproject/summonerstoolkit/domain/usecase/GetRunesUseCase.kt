package com.myproject.summonerstoolkit.domain.usecase

import com.myproject.summonerstoolkit.domain.model.RunePath
import com.myproject.summonerstoolkit.domain.repository.RuneRepository
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetRunesUseCase @Inject constructor(
    private val repository: RuneRepository
) {
    operator fun invoke(): Flow<Resource<List<RunePath>>> {
        return repository.getRunes()
    }
}
