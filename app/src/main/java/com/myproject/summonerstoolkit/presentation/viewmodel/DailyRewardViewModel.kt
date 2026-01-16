package com.myproject.summonerstoolkit.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.summonerstoolkit.domain.model.DailyReward
import com.myproject.summonerstoolkit.domain.model.DailyRewardState
import com.myproject.summonerstoolkit.domain.repository.DailyRewardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DailyRewardUiState(
    val rewardState: DailyRewardState = DailyRewardState(),
    val weeklyRewards: List<DailyReward> = emptyList(),
    val showClaimAnimation: Boolean = false,
    val claimedReward: DailyReward? = null,
    val timeUntilNextReward: String = "",
    val isLoading: Boolean = false
)

@HiltViewModel
class DailyRewardViewModel @Inject constructor(
    private val dailyRewardRepository: DailyRewardRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DailyRewardUiState())
    val uiState: StateFlow<DailyRewardUiState> = _uiState.asStateFlow()

    val rewardState: StateFlow<DailyRewardState> = dailyRewardRepository.rewardState
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DailyRewardState()
        )

    init {
        loadRewardData()
        startCountdownTimer()
    }

    private fun loadRewardData() {
        viewModelScope.launch {
            dailyRewardRepository.checkAndResetStreak()

            dailyRewardRepository.rewardState.collect { state ->
                val weeklyRewards = dailyRewardRepository.getWeeklyRewards()
                _uiState.value = _uiState.value.copy(
                    rewardState = state,
                    weeklyRewards = weeklyRewards
                )
            }
        }
    }

    private fun startCountdownTimer() {
        viewModelScope.launch {
            while (true) {
                val timeRemaining = dailyRewardRepository.getTimeUntilNextReward()
                _uiState.value = _uiState.value.copy(
                    timeUntilNextReward = formatTimeRemaining(timeRemaining)
                )
                delay(1000) // Update every second
            }
        }
    }

    fun claimReward() {
        if (_uiState.value.rewardState.todaysClaimed) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            val reward = dailyRewardRepository.claimDailyReward()

            if (reward != null) {
                _uiState.value = _uiState.value.copy(
                    showClaimAnimation = true,
                    claimedReward = reward,
                    isLoading = false
                )

                // Auto-hide animation after delay
                delay(3000)
                _uiState.value = _uiState.value.copy(
                    showClaimAnimation = false,
                    claimedReward = null
                )

                // Refresh weekly rewards
                val weeklyRewards = dailyRewardRepository.getWeeklyRewards()
                _uiState.value = _uiState.value.copy(weeklyRewards = weeklyRewards)
            } else {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    fun dismissClaimAnimation() {
        _uiState.value = _uiState.value.copy(
            showClaimAnimation = false,
            claimedReward = null
        )
    }

    private fun formatTimeRemaining(millis: Long): String {
        val hours = millis / (1000 * 60 * 60)
        val minutes = (millis % (1000 * 60 * 60)) / (1000 * 60)
        val seconds = (millis % (1000 * 60)) / 1000

        return String.format("%02d:%02d:%02d", hours, minutes, seconds)
    }
}
