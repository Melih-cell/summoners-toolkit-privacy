package com.myproject.summonerstoolkit.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.myproject.summonerstoolkit.domain.model.SubscriptionStatus
import com.myproject.summonerstoolkit.domain.model.SubscriptionTier
import com.myproject.summonerstoolkit.domain.repository.ChatLimitRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

private val Context.premiumDataStore by preferencesDataStore(name = "premium_preferences")

@Singleton
class PremiumPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    // Subscription keys
    private val subscriptionTierKey = stringPreferencesKey("subscription_tier")
    private val subscriptionActiveKey = booleanPreferencesKey("subscription_active")
    private val subscriptionExpiryKey = longPreferencesKey("subscription_expiry")
    private val autoRenewingKey = booleanPreferencesKey("auto_renewing")

    // Chat limit keys
    private val dailyChatCountKey = intPreferencesKey("daily_chat_count")
    private val lastChatResetDateKey = stringPreferencesKey("last_chat_reset_date")
    private val bonusMessagesKey = intPreferencesKey("bonus_messages")
    private val unlimitedChatKey = booleanPreferencesKey("unlimited_chat")

    // Ad tracking keys
    private val interstitialCounterKey = intPreferencesKey("interstitial_counter")
    private val lastInterstitialTimeKey = longPreferencesKey("last_interstitial_time")

    // Subscription Status
    val subscriptionStatus: Flow<SubscriptionStatus> = context.premiumDataStore.data.map { prefs ->
        val tierName = prefs[subscriptionTierKey] ?: SubscriptionTier.FREE.name
        val tier = try {
            SubscriptionTier.valueOf(tierName)
        } catch (e: Exception) {
            SubscriptionTier.FREE
        }

        SubscriptionStatus(
            tier = tier,
            isActive = prefs[subscriptionActiveKey] ?: false,
            expiryTime = prefs[subscriptionExpiryKey],
            autoRenewing = prefs[autoRenewingKey] ?: false
        )
    }

    val isPremium: Flow<Boolean> = subscriptionStatus.map { it.isPremium }

    suspend fun updateSubscription(
        tier: SubscriptionTier,
        isActive: Boolean,
        expiryTime: Long? = null,
        autoRenewing: Boolean = false
    ) {
        context.premiumDataStore.edit { prefs ->
            prefs[subscriptionTierKey] = tier.name
            prefs[subscriptionActiveKey] = isActive
            expiryTime?.let { prefs[subscriptionExpiryKey] = it }
            prefs[autoRenewingKey] = autoRenewing
        }

        // If premium, unlock unlimited chat
        if (tier != SubscriptionTier.FREE && isActive) {
            setUnlimitedChat(true)
        }
    }

    suspend fun clearSubscription() {
        context.premiumDataStore.edit { prefs ->
            prefs[subscriptionTierKey] = SubscriptionTier.FREE.name
            prefs[subscriptionActiveKey] = false
            prefs.remove(subscriptionExpiryKey)
            prefs[autoRenewingKey] = false
            prefs[unlimitedChatKey] = false
        }
    }

    // Chat Limit Management
    val remainingMessages: Flow<Int> = context.premiumDataStore.data.map { prefs ->
        val isUnlimited = prefs[unlimitedChatKey] ?: false
        if (isUnlimited) {
            ChatLimitRepository.UNLIMITED
        } else {
            val todayDate = LocalDate.now().toString()
            val lastResetDate = prefs[lastChatResetDateKey] ?: ""

            // Reset count if it's a new day
            if (lastResetDate != todayDate) {
                ChatLimitRepository.FREE_DAILY_LIMIT
            } else {
                val usedCount = prefs[dailyChatCountKey] ?: 0
                val bonusMessages = prefs[bonusMessagesKey] ?: 0
                val totalAllowed = ChatLimitRepository.FREE_DAILY_LIMIT + bonusMessages
                maxOf(0, totalAllowed - usedCount)
            }
        }
    }

    val canSendMessage: Flow<Boolean> = remainingMessages.map { remaining ->
        remaining == ChatLimitRepository.UNLIMITED || remaining > 0
    }

    suspend fun decrementMessageCount() {
        val todayDate = LocalDate.now().toString()
        context.premiumDataStore.edit { prefs ->
            val lastResetDate = prefs[lastChatResetDateKey] ?: ""

            // Reset if new day
            if (lastResetDate != todayDate) {
                prefs[lastChatResetDateKey] = todayDate
                prefs[dailyChatCountKey] = 1
                prefs[bonusMessagesKey] = 0
            } else {
                val currentCount = prefs[dailyChatCountKey] ?: 0
                prefs[dailyChatCountKey] = currentCount + 1
            }
        }
    }

    suspend fun resetDailyLimit() {
        val todayDate = LocalDate.now().toString()
        context.premiumDataStore.edit { prefs ->
            prefs[lastChatResetDateKey] = todayDate
            prefs[dailyChatCountKey] = 0
            prefs[bonusMessagesKey] = 0
        }
    }

    suspend fun addBonusMessages(count: Int) {
        context.premiumDataStore.edit { prefs ->
            val currentBonus = prefs[bonusMessagesKey] ?: 0
            prefs[bonusMessagesKey] = currentBonus + count
        }
    }

    suspend fun setUnlimitedChat(unlimited: Boolean) {
        context.premiumDataStore.edit { prefs ->
            prefs[unlimitedChatKey] = unlimited
        }
    }

    // Ad Tracking
    val interstitialCounter: Flow<Int> = context.premiumDataStore.data.map { prefs ->
        prefs[interstitialCounterKey] ?: 0
    }

    val lastInterstitialTime: Flow<Long> = context.premiumDataStore.data.map { prefs ->
        prefs[lastInterstitialTimeKey] ?: 0L
    }

    suspend fun incrementInterstitialCounter() {
        context.premiumDataStore.edit { prefs ->
            val current = prefs[interstitialCounterKey] ?: 0
            prefs[interstitialCounterKey] = current + 1
        }
    }

    suspend fun resetInterstitialCounter() {
        context.premiumDataStore.edit { prefs ->
            prefs[interstitialCounterKey] = 0
        }
    }

    suspend fun updateLastInterstitialTime() {
        context.premiumDataStore.edit { prefs ->
            prefs[lastInterstitialTimeKey] = System.currentTimeMillis()
        }
    }

    suspend fun shouldShowInterstitial(frequency: Int = 3, cooldownMs: Long = 60_000): Boolean {
        val counter = interstitialCounter.first()
        val lastTime = lastInterstitialTime.first()
        val timeSinceLastAd = System.currentTimeMillis() - lastTime

        return counter > 0 && counter % frequency == 0 && timeSinceLastAd >= cooldownMs
    }
}
