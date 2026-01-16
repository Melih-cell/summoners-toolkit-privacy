package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.data.repository.RemoteConfigRepository
import com.myproject.summonerstoolkit.data.repository.UpdateCheckResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UpdateViewModel @Inject constructor(
    private val remoteConfigRepository: RemoteConfigRepository
) : ViewModel() {

    private val _updateState = MutableStateFlow<UpdateState>(UpdateState.Idle)
    val updateState: StateFlow<UpdateState> = _updateState.asStateFlow()

    private val _currentGamePatch = MutableStateFlow<String?>(null)
    val currentGamePatch: StateFlow<String?> = _currentGamePatch.asStateFlow()

    init {
        checkForUpdates()
    }

    fun checkForUpdates() {
        viewModelScope.launch {
            _updateState.value = UpdateState.Checking
            when (val result = remoteConfigRepository.checkForUpdates()) {
                is UpdateCheckResult.UpToDate -> {
                    _currentGamePatch.value = result.gamePatch
                    _updateState.value = UpdateState.UpToDate(result.gamePatch)
                }
                is UpdateCheckResult.UpdatesAvailable -> {
                    _currentGamePatch.value = result.gamePatch
                    _updateState.value = UpdateState.UpdatesAvailable(
                        updates = result.updates,
                        gamePatch = result.gamePatch
                    )
                }
                is UpdateCheckResult.Error -> {
                    _updateState.value = UpdateState.Error(result.message)
                }
            }
        }
    }

    fun refreshAllData() {
        viewModelScope.launch {
            _updateState.value = UpdateState.Updating
            val success = remoteConfigRepository.refreshAllData()
            if (success) {
                checkForUpdates()
            } else {
                _updateState.value = UpdateState.Error("Güncelleme başarısız")
            }
        }
    }
}

sealed class UpdateState {
    data object Idle : UpdateState()
    data object Checking : UpdateState()
    data object Updating : UpdateState()
    data class UpToDate(val gamePatch: String) : UpdateState()
    data class UpdatesAvailable(val updates: List<String>, val gamePatch: String) : UpdateState()
    data class Error(val message: String) : UpdateState()
}
