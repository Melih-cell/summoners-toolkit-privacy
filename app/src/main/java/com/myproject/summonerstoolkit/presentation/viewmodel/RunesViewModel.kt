package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.domain.model.RunePath
import com.myproject.summonerstoolkit.domain.usecase.GetRunesUseCase
import com.myproject.summonerstoolkit.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class RunesViewModel @Inject constructor(
    private val getRunesUseCase: GetRunesUseCase
) : ViewModel() {

    private val _runesState = MutableStateFlow<RunesState>(RunesState.Loading)
    val runesState: StateFlow<RunesState> = _runesState.asStateFlow()

    private val _selectedPathIndex = MutableStateFlow(0)
    val selectedPathIndex: StateFlow<Int> = _selectedPathIndex.asStateFlow()

    init {
        loadRunes()
    }

    fun loadRunes() {
        getRunesUseCase().onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _runesState.value = RunesState.Loading
                }
                is Resource.Success -> {
                    _runesState.value = RunesState.Success(result.data ?: emptyList())
                }
                is Resource.Error -> {
                    _runesState.value = RunesState.Error(
                        result.message ?: "Bilinmeyen hata"
                    )
                }
            }
        }.launchIn(viewModelScope)
    }

    fun onPathSelected(index: Int) {
        _selectedPathIndex.value = index
    }
}

sealed class RunesState {
    data object Loading : RunesState()
    data class Success(val runePaths: List<RunePath>) : RunesState()
    data class Error(val message: String) : RunesState()
}
