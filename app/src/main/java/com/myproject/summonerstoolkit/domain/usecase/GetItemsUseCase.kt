package com.myproject.summonerstoolkit.domain.usecase

import com.myproject.summonerstoolkit.domain.model.GameMode
import com.myproject.summonerstoolkit.domain.model.Item
import com.myproject.summonerstoolkit.domain.repository.ItemRepository
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetItemsUseCase @Inject constructor(
    private val repository: ItemRepository
) {
    operator fun invoke(): Flow<Resource<List<Item>>> {
        return repository.getItems()
    }

    fun byGameMode(gameMode: GameMode): Flow<Resource<List<Item>>> {
        return repository.getItemsByGameMode(gameMode)
    }
}
