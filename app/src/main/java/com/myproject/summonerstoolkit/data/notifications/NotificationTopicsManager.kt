package com.myproject.summonerstoolkit.data.notifications

import android.util.Log
import com.google.firebase.messaging.FirebaseMessaging
import com.myproject.summonerstoolkit.data.local.NotificationPreferences
import com.myproject.summonerstoolkit.util.Constants
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Subscribes / unsubscribes the device from FCM topics based on user preferences.
 * Call [syncTopics] after preferences change.
 */
@Singleton
class NotificationTopicsManager @Inject constructor(
    private val preferences: NotificationPreferences
) {
    companion object {
        private const val TAG = "NotificationTopics"
    }

    suspend fun syncTopics() {
        val fm = FirebaseMessaging.getInstance()
        applyTopic(fm, Constants.Notifications.TOPIC_PATCH_NOTES, preferences.patchEnabled.first())
        applyTopic(fm, Constants.Notifications.TOPIC_META_UPDATES, preferences.metaEnabled.first())
        applyTopic(fm, Constants.Notifications.TOPIC_DAILY_REWARDS, preferences.rewardsEnabled.first())
        applyTopic(fm, Constants.Notifications.TOPIC_PROMOS, preferences.promosEnabled.first())
    }

    private fun applyTopic(fm: FirebaseMessaging, topic: String, enabled: Boolean) {
        val task = if (enabled) fm.subscribeToTopic(topic) else fm.unsubscribeFromTopic(topic)
        task.addOnCompleteListener { result ->
            if (!result.isSuccessful) {
                Log.w(TAG, "Topic ${if (enabled) "subscribe" else "unsubscribe"} failed for $topic", result.exception)
            }
        }
    }
}
