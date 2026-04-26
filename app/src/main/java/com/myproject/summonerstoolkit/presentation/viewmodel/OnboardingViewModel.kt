package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.data.local.OnboardingPreferences
import com.myproject.summonerstoolkit.data.notifications.NotificationTopicsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val preferences: OnboardingPreferences,
    private val topicsManager: NotificationTopicsManager
) : ViewModel() {

    val isOnboardingCompleted: StateFlow<Boolean?> = preferences.isOnboardingCompleted
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    fun complete() {
        viewModelScope.launch {
            preferences.setCompleted()
            topicsManager.syncTopics()
        }
    }
}
