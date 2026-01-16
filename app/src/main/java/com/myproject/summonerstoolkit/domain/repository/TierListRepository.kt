package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.ChampionRole
import com.myproject.summonerstoolkit.domain.model.TierListEntry
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow

interface TierListRepository {
    fun getTierList(): Flow<Resource<List<TierListEntry>>>
    fun getTierListByRole(role: ChampionRole): Flow<Resource<List<TierListEntry>>>
    suspend fun refreshTierList(): Boolean
}
