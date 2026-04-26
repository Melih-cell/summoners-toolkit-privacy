package com.myproject.summonerstoolkit.presentation.widget

import com.myproject.summonerstoolkit.domain.repository.DailyRewardRepository
import com.myproject.summonerstoolkit.domain.repository.TierListRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface WidgetEntryPoint {
    fun dailyRewardRepository(): DailyRewardRepository
    fun tierListRepository(): TierListRepository
}
