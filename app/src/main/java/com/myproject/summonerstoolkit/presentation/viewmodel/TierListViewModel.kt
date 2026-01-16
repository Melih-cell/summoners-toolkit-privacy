package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.domain.model.ChampionRole
import com.myproject.summonerstoolkit.domain.model.TierListEntry
import com.myproject.summonerstoolkit.domain.repository.TierListRepository
import com.myproject.summonerstoolkit.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TierListViewModel @Inject constructor(
    private val tierListRepository: TierListRepository
) : ViewModel() {

    private val _tierListState = MutableStateFlow<TierListState>(TierListState.Loading)
    val tierListState: StateFlow<TierListState> = _tierListState.asStateFlow()

    private val _tierList = MutableStateFlow<List<TierListEntry>>(emptyList())
    val tierList: StateFlow<List<TierListEntry>> = _tierList.asStateFlow()

    private val _selectedRole = MutableStateFlow<ChampionRole?>(null)
    val selectedRole: StateFlow<ChampionRole?> = _selectedRole.asStateFlow()

    private var allTierList: List<TierListEntry> = emptyList()

    init {
        loadTierList()
    }

    fun loadTierList() {
        tierListRepository.getTierList().onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _tierListState.value = TierListState.Loading
                }
                is Resource.Success -> {
                    allTierList = result.data ?: emptyList()
                    filterByRole(_selectedRole.value)
                    _tierListState.value = TierListState.Success
                }
                is Resource.Error -> {
                    _tierListState.value = TierListState.Error(result.message ?: "Yüklenemedi")
                }
            }
        }.launchIn(viewModelScope)
    }

    fun onRoleSelected(role: ChampionRole?) {
        _selectedRole.value = role
        filterByRole(role)
    }

    private fun filterByRole(role: ChampionRole?) {
        _tierList.value = if (role == null) {
            allTierList
        } else {
            allTierList.filter { it.role == role }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            tierListRepository.refreshTierList()
            loadTierList()
        }
    }
}

sealed class TierListState {
    data object Loading : TierListState()
    data object Success : TierListState()
    data class Error(val message: String) : TierListState()
}
