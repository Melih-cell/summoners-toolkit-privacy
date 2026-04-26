package com.myproject.summonerstoolkit.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.myproject.summonerstoolkit.domain.model.AchievementId
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.achievementDataStore by preferencesDataStore(name = "achievement_preferences")

@Singleton
class AchievementPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private fun progressKey(id: AchievementId) = intPreferencesKey("ach_${id.key}_progress")
    private fun unlockKey(id: AchievementId) = longPreferencesKey("ach_${id.key}_unlocked_at")

    fun progressFlow(id: AchievementId): Flow<Int> =
        context.achievementDataStore.data.map { it[progressKey(id)] ?: 0 }

    fun unlockedAtFlow(id: AchievementId): Flow<Long?> =
        context.achievementDataStore.data.map { it[unlockKey(id)] }

    suspend fun increment(id: AchievementId, by: Int = 1) {
        val current = progressFlow(id).first()
        val next = (current + by).coerceAtMost(id.target)
        context.achievementDataStore.edit { prefs ->
            prefs[progressKey(id)] = next
            if (next >= id.target && prefs[unlockKey(id)] == null) {
                prefs[unlockKey(id)] = System.currentTimeMillis()
            }
        }
    }

    suspend fun setProgress(id: AchievementId, value: Int) {
        val clamped = value.coerceIn(0, id.target)
        context.achievementDataStore.edit { prefs ->
            prefs[progressKey(id)] = clamped
            if (clamped >= id.target && prefs[unlockKey(id)] == null) {
                prefs[unlockKey(id)] = System.currentTimeMillis()
            }
        }
    }
}
