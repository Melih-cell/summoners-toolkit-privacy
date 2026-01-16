package com.myproject.summonerstoolkit.data.repository

import com.myproject.summonerstoolkit.data.local.PremiumPreferences
import com.myproject.summonerstoolkit.domain.repository.ChatLimitRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChatLimitRepositoryImpl @Inject constructor(
    private val premiumPreferences: PremiumPreferences
) : ChatLimitRepository {

    override fun getRemainingMessages(): Flow<Int> =
        premiumPreferences.remainingMessages

    override fun canSendMessage(): Flow<Boolean> =
        premiumPreferences.canSendMessage

    override suspend fun decrementMessageCount() {
        premiumPreferences.decrementMessageCount()
    }

    override suspend fun resetDailyLimit() {
        premiumPreferences.resetDailyLimit()
    }

    override suspend fun addBonusMessages(count: Int) {
        premiumPreferences.addBonusMessages(count)
    }

    override suspend fun unlockUnlimited() {
        premiumPreferences.setUnlimitedChat(true)
    }
}
