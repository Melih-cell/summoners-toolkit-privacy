package com.myproject.summonerstoolkit.domain.repository

import com.myproject.summonerstoolkit.domain.model.PatchNote
import com.myproject.summonerstoolkit.util.Resource
import kotlinx.coroutines.flow.Flow

interface PatchNotesRepository {
    fun getPatchNotes(): Flow<Resource<List<PatchNote>>>
    fun getLatestPatch(): Flow<Resource<PatchNote>>
}
