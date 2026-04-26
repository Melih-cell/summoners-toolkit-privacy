package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.ProBuildsSnapshot

interface ProBuildsRepository {
    suspend fun getProBuilds(forceRefresh: Boolean = false): ProBuildsSnapshot?
    suspend fun getProBuildsForChampion(championId: String, forceRefresh: Boolean = false): ProBuildsSnapshot?
}
