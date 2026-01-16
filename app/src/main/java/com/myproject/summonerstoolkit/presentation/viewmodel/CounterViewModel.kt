package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.domain.model.CounterData
import com.myproject.summonerstoolkit.domain.repository.CounterRepository
import com.myproject.summonerstoolkit.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CounterUiState(
    val isLoading: Boolean = false,
    val counterData: CounterData? = null,
    val error: String? = null,
    val selectedTab: Int = 0 // 0: Counters, 1: Strong Against, 2: Synergies
)

@HiltViewModel
class CounterViewModel @Inject constructor(
    private val counterRepository: CounterRepository,
    private val analyticsManager: AnalyticsManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(CounterUiState())
    val uiState: StateFlow<CounterUiState> = _uiState.asStateFlow()

    fun loadCounterData(championId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            when (val result = counterRepository.getCounterData(championId)) {
                is Resource.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        counterData = result.data,
                        error = null
                    )
                    analyticsManager.logCounterPickView(championId)
                }
                is Resource.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
                is Resource.Loading -> {
                    _uiState.value = _uiState.value.copy(isLoading = true)
                }
            }
        }
    }

    fun selectTab(index: Int) {
        _uiState.value = _uiState.value.copy(selectedTab = index)
    }

    fun hasCounterData(championId: String): Boolean {
        return counterRepository.hasCounterData(championId)
    }
}
