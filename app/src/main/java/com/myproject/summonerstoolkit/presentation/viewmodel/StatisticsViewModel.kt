package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.data.local.StatisticsDataProvider
import com.myproject.summonerstoolkit.domain.model.ChampionRole
import com.myproject.summonerstoolkit.domain.model.ChampionStatistics
import com.myproject.summonerstoolkit.domain.model.PatchStatistics
import com.myproject.summonerstoolkit.presentation.ui.screens.statistics.SortBy
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StatisticsUiState(
    val isLoading: Boolean = false,
    val patchStatistics: PatchStatistics? = null,
    val selectedRole: ChampionRole? = null,
    val sortBy: SortBy = SortBy.TIER,
    val filteredChampions: List<ChampionStatistics> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val statisticsDataProvider: StatisticsDataProvider,
    private val analyticsManager: AnalyticsManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatisticsUiState())
    val uiState: StateFlow<StatisticsUiState> = _uiState.asStateFlow()

    init {
        loadStatistics()
    }

    private fun loadStatistics() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            try {
                val patchStats = statisticsDataProvider.getPatchStatistics()
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        patchStatistics = patchStats,
                        filteredChampions = filterAndSort(
                            patchStats.roleStats.flatMap { it.champions },
                            state.selectedRole,
                            state.sortBy
                        )
                    )
                }
                analyticsManager.logScreenView("Statistics")
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
                analyticsManager.logError("StatisticsViewModel", "Failed to load statistics", e)
            }
        }
    }

    fun selectRole(role: ChampionRole?) {
        _uiState.update { state ->
            val allChampions = state.patchStatistics?.roleStats?.flatMap { it.champions } ?: emptyList()
            state.copy(
                selectedRole = role,
                filteredChampions = filterAndSort(allChampions, role, state.sortBy)
            )
        }

        role?.let {
            analyticsManager.logTierListView(it.name)
        }
    }

    fun setSortBy(sortBy: SortBy) {
        _uiState.update { state ->
            val allChampions = state.patchStatistics?.roleStats?.flatMap { it.champions } ?: emptyList()
            state.copy(
                sortBy = sortBy,
                filteredChampions = filterAndSort(allChampions, state.selectedRole, sortBy)
            )
        }
    }

    private fun filterAndSort(
        champions: List<ChampionStatistics>,
        role: ChampionRole?,
        sortBy: SortBy
    ): List<ChampionStatistics> {
        val filtered = if (role != null) {
            champions.filter { it.role == role }
        } else {
            champions
        }

        return when (sortBy) {
            SortBy.TIER -> filtered.sortedBy { it.tier.rank }
            SortBy.WIN_RATE -> filtered.sortedByDescending { it.winRate }
            SortBy.PICK_RATE -> filtered.sortedByDescending { it.pickRate }
            SortBy.BAN_RATE -> filtered.sortedByDescending { it.banRate }
        }
    }

    fun getChampionStatistics(championId: String): ChampionStatistics? {
        return statisticsDataProvider.getChampionStatistics(championId)
    }
}
