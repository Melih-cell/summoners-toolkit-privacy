package com.myproject.summonerstoolkit.analytics

import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.crashlytics.ktx.crashlytics
import com.google.firebase.ktx.Firebase
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AnalyticsManager @Inject constructor() {

    private val analytics: FirebaseAnalytics by lazy { Firebase.analytics }
    private val crashlytics by lazy { Firebase.crashlytics }

    // Screen tracking
    fun logScreenView(screenName: String, screenClass: String? = null) {
        analytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, Bundle().apply {
            putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName)
            screenClass?.let { putString(FirebaseAnalytics.Param.SCREEN_CLASS, it) }
        })
    }

    // Champion events
    fun logChampionView(championId: String, championName: String) {
        analytics.logEvent("champion_view", Bundle().apply {
            putString("champion_id", championId)
            putString("champion_name", championName)
        })
    }

    fun logChampionSearch(query: String, resultsCount: Int) {
        analytics.logEvent("champion_search", Bundle().apply {
            putString(FirebaseAnalytics.Param.SEARCH_TERM, query)
            putInt("results_count", resultsCount)
        })
    }

    // Chat events
    fun logChatMessage(messageLength: Int, isPremium: Boolean) {
        analytics.logEvent("chat_message_sent", Bundle().apply {
            putInt("message_length", messageLength)
            putBoolean("is_premium", isPremium)
        })
    }

    fun logChatLimitReached(dailyLimit: Int) {
        analytics.logEvent("chat_limit_reached", Bundle().apply {
            putInt("daily_limit", dailyLimit)
        })
    }

    // Subscription events
    fun logSubscriptionView() {
        analytics.logEvent("subscription_screen_view", null)
    }

    fun logSubscriptionPurchaseStart(productId: String) {
        analytics.logEvent("subscription_purchase_start", Bundle().apply {
            putString("product_id", productId)
        })
    }

    fun logSubscriptionPurchaseSuccess(productId: String) {
        analytics.logEvent(FirebaseAnalytics.Event.PURCHASE, Bundle().apply {
            putString(FirebaseAnalytics.Param.ITEM_ID, productId)
            putString(FirebaseAnalytics.Param.ITEM_CATEGORY, "subscription")
        })
    }

    fun logSubscriptionPurchaseError(productId: String, errorCode: Int) {
        analytics.logEvent("subscription_purchase_error", Bundle().apply {
            putString("product_id", productId)
            putInt("error_code", errorCode)
        })
    }

    // Ad events
    fun logAdImpression(adType: String, adUnitId: String) {
        analytics.logEvent("ad_impression", Bundle().apply {
            putString("ad_type", adType)
            putString("ad_unit_id", adUnitId)
        })
    }

    fun logRewardedAdWatched() {
        analytics.logEvent("rewarded_ad_completed", null)
    }

    // Feature usage
    fun logFeatureUsage(featureName: String) {
        analytics.logEvent("feature_used", Bundle().apply {
            putString("feature_name", featureName)
        })
    }

    // Tier list events
    fun logTierListView(role: String) {
        analytics.logEvent("tier_list_view", Bundle().apply {
            putString("role", role)
        })
    }

    // Counter pick events
    fun logCounterPickView(championId: String) {
        analytics.logEvent("counter_pick_view", Bundle().apply {
            putString("champion_id", championId)
        })
    }

    // Favorite events
    fun logFavoriteAdded(championId: String) {
        analytics.logEvent("favorite_added", Bundle().apply {
            putString("champion_id", championId)
        })
    }

    fun logFavoriteRemoved(championId: String) {
        analytics.logEvent("favorite_removed", Bundle().apply {
            putString("champion_id", championId)
        })
    }

    // Error logging
    fun logError(tag: String, message: String, throwable: Throwable? = null) {
        crashlytics.log("$tag: $message")
        throwable?.let { crashlytics.recordException(it) }
    }

    fun logNonFatalException(throwable: Throwable) {
        crashlytics.recordException(throwable)
    }

    // User properties
    fun setUserProperty(name: String, value: String) {
        analytics.setUserProperty(name, value)
    }

    fun setUserPremiumStatus(isPremium: Boolean) {
        analytics.setUserProperty("premium_user", isPremium.toString())
        crashlytics.setCustomKey("premium_user", isPremium)
    }

    fun setUserId(userId: String?) {
        analytics.setUserId(userId)
        userId?.let { crashlytics.setUserId(it) }
    }
}
