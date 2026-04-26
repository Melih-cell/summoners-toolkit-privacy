package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.domain.model.ProBuild
import com.myproject.summonerstoolkit.domain.repository.ProBuildsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProBuildsState(
    val isLoading: Boolean = false,
    val builds: List<ProBuild> = emptyList(),
    val gamePatch: String = "",
    val roleFilter: String? = null,
    val error: String? = null
) {
    val filtered: List<ProBuild>
        get() = if (roleFilter == null) builds
        else builds.filter { it.role.equals(roleFilter, ignoreCase = true) }
}

@HiltViewModel
class ProBuildsViewModel @Inject constructor(
    private val repository: ProBuildsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProBuildsState())
    val state: StateFlow<ProBuildsState> = _state.asStateFlow()

    init {
        load(forceRefresh = false)
    }

    fun load(forceRefresh: Boolean) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            try {
                val snapshot = repository.getProBuilds(forceRefresh)
                if (snapshot == null) {
                    _state.value = _state.value.copy(isLoading = false, error = "Veri alınamadı")
                } else {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        builds = snapshot.builds,
                        gamePatch = snapshot.gamePatch
                    )
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = e.message)
            }
        }
    }

    fun setRoleFilter(role: String?) {
        _state.value = _state.value.copy(roleFilter = role)
    }
}
