package com.myproject.summonerstoolkit.data.notifications

import android.app.PendingIntent
import android.content.Intent
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.myproject.summonerstoolkit.MainActivity
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.util.Constants
import dagger.hilt.android.AndroidEntryPoint

/**
 * Receives FCM messages.
 * - Notification messages are auto-displayed by the system when the app is in the background.
 * - Data messages always come through here. We map a "type" field to a channel + deep link.
 *
 * Expected payload (data):
 *  type: "patch" | "meta" | "reward" | "promo"
 *  title: String
 *  body: String
 *  deeplink: optional summonerstoolkit:// URI
 */
@AndroidEntryPoint
class SummonersFcmService : FirebaseMessagingService() {

    companion object {
        private const val TAG = "SummonersFcm"
    }

    override fun onNewToken(token: String) {
        Log.d(TAG, "New FCM token issued")
        // Token is auto-managed by FirebaseMessaging; topic subscriptions persist.
    }

    override fun onMessageReceived(message: RemoteMessage) {
        val data = message.data
        val title = data["title"] ?: message.notification?.title ?: getString(R.string.app_name)
        val body = data["body"] ?: message.notification?.body.orEmpty()
        val type = data["type"] ?: "default"
        val deeplink = data["deeplink"]

        val channelId = when (type) {
            "patch" -> Constants.Notifications.CHANNEL_PATCH_ALERTS
            "meta" -> Constants.Notifications.CHANNEL_META_ALERTS
            "reward" -> Constants.Notifications.CHANNEL_REWARDS
            else -> Constants.Notifications.CHANNEL_DEFAULT
        }

        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            if (deeplink != null) {
                action = Intent.ACTION_VIEW
                data = android.net.Uri.parse(deeplink)
            }
        }
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        val nm = NotificationManagerCompat.from(this)
        // Permission check (POST_NOTIFICATIONS); if not granted, just no-op.
        if (nm.areNotificationsEnabled()) {
            try {
                nm.notify(message.messageId?.hashCode() ?: System.currentTimeMillis().toInt(), notification)
            } catch (se: SecurityException) {
                Log.w(TAG, "Notification permission missing", se)
            }
        }
    }
}
