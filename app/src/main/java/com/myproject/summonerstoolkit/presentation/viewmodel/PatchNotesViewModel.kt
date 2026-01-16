package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.domain.model.PatchNote
import com.myproject.summonerstoolkit.domain.repository.PatchNotesRepository
import com.myproject.summonerstoolkit.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class PatchNotesViewModel @Inject constructor(
    private val patchNotesRepository: PatchNotesRepository
) : ViewModel() {

    private val _patchNotesState = MutableStateFlow<PatchNotesState>(PatchNotesState.Loading)
    val patchNotesState: StateFlow<PatchNotesState> = _patchNotesState.asStateFlow()

    private val _selectedPatch = MutableStateFlow<PatchNote?>(null)
    val selectedPatch: StateFlow<PatchNote?> = _selectedPatch.asStateFlow()

    init {
        loadPatchNotes()
    }

    fun loadPatchNotes() {
        patchNotesRepository.getPatchNotes().onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _patchNotesState.value = PatchNotesState.Loading
                }
                is Resource.Success -> {
                    _patchNotesState.value = PatchNotesState.Success(result.data ?: emptyList())
                }
                is Resource.Error -> {
                    _patchNotesState.value = PatchNotesState.Error(
                        result.message ?: "Yama notları yüklenemedi"
                    )
                }
            }
        }.launchIn(viewModelScope)
    }

    fun selectPatch(patch: PatchNote?) {
        _selectedPatch.value = patch
    }
}

sealed class PatchNotesState {
    data object Loading : PatchNotesState()
    data class Success(val patchNotes: List<PatchNote>) : PatchNotesState()
    data class Error(val message: String) : PatchNotesState()
}
