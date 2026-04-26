package com.myproject.summonerstoolkit.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.notificationDataStore by preferencesDataStore(name = "notification_preferences")

@Singleton
class NotificationPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val patchKey = booleanPreferencesKey("notif_patch")
    private val metaKey = booleanPreferencesKey("notif_meta")
    private val rewardsKey = booleanPreferencesKey("notif_rewards")
    private val promosKey = booleanPreferencesKey("notif_promos")

    val patchEnabled: Flow<Boolean> = context.notificationDataStore.data.map { it[patchKey] ?: true }
    val metaEnabled: Flow<Boolean> = context.notificationDataStore.data.map { it[metaKey] ?: true }
    val rewardsEnabled: Flow<Boolean> = context.notificationDataStore.data.map { it[rewardsKey] ?: true }
    val promosEnabled: Flow<Boolean> = context.notificationDataStore.data.map { it[promosKey] ?: false }

    suspend fun setPatchEnabled(enabled: Boolean) =
        context.notificationDataStore.edit { it[patchKey] = enabled }

    suspend fun setMetaEnabled(enabled: Boolean) =
        context.notificationDataStore.edit { it[metaKey] = enabled }

    suspend fun setRewardsEnabled(enabled: Boolean) =
        context.notificationDataStore.edit { it[rewardsKey] = enabled }

    suspend fun setPromosEnabled(enabled: Boolean) =
        context.notificationDataStore.edit { it[promosKey] = enabled }
}
