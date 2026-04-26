package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.data.local.NotificationPreferences
import com.myproject.summonerstoolkit.data.notifications.NotificationTopicsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NotificationPrefsState(
    val patch: Boolean = true,
    val meta: Boolean = true,
    val rewards: Boolean = true,
    val promos: Boolean = false
)

@HiltViewModel
class NotificationPreferencesViewModel @Inject constructor(
    private val preferences: NotificationPreferences,
    private val topicsManager: NotificationTopicsManager
) : ViewModel() {

    val state: StateFlow<NotificationPrefsState> = combine(
        preferences.patchEnabled,
        preferences.metaEnabled,
        preferences.rewardsEnabled,
        preferences.promosEnabled
    ) { patch, meta, rewards, promos ->
        NotificationPrefsState(patch, meta, rewards, promos)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = NotificationPrefsState()
    )

    fun setPatch(enabled: Boolean) = update { preferences.setPatchEnabled(enabled) }
    fun setMeta(enabled: Boolean) = update { preferences.setMetaEnabled(enabled) }
    fun setRewards(enabled: Boolean) = update { preferences.setRewardsEnabled(enabled) }
    fun setPromos(enabled: Boolean) = update { preferences.setPromosEnabled(enabled) }

    private fun update(block: suspend () -> Unit) {
        viewModelScope.launch {
            block()
            topicsManager.syncTopics()
        }
    }
}
