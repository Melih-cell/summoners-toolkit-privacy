package com.myproject.summonerstoolkit.data.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.content.getSystemService
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.util.Constants
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Creates notification channels once at app startup. Required on Android 8+ before
 * FCM data messages can post any notification.
 */
@Singleton
class NotificationChannelInitializer @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun createChannels() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = context.getSystemService<NotificationManager>() ?: return

        nm.createNotificationChannel(
            NotificationChannel(
                Constants.Notifications.CHANNEL_DEFAULT,
                context.getString(R.string.notification_channel_default_name),
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = context.getString(R.string.notification_channel_default_desc)
            }
        )
        nm.createNotificationChannel(
            NotificationChannel(
                Constants.Notifications.CHANNEL_PATCH_ALERTS,
                context.getString(R.string.notification_channel_patch_name),
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = context.getString(R.string.notification_channel_patch_desc)
            }
        )
        nm.createNotificationChannel(
            NotificationChannel(
                Constants.Notifications.CHANNEL_META_ALERTS,
                context.getString(R.string.notification_channel_meta_name),
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = context.getString(R.string.notification_channel_meta_desc)
            }
        )
        nm.createNotificationChannel(
            NotificationChannel(
                Constants.Notifications.CHANNEL_REWARDS,
                context.getString(R.string.notification_channel_rewards_name),
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = context.getString(R.string.notification_channel_rewards_desc)
            }
        )
    }
}
