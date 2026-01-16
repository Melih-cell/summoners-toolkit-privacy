package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.Champion
import com.myproject.summonerstoolkit.domain.model.ChampionDetail
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow

interface ChampionRepository {
    fun getChampions(): Flow<Resource<List<Champion>>>
    fun getChampionDetail(championId: String): Flow<Resource<ChampionDetail>>
    fun searchChampions(query: String): Flow<Resource<List<Champion>>>
    fun getChampionsByTag(tag: String): Flow<Resource<List<Champion>>>
}
