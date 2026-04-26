package com.myproject.summonerstoolkit.data.repository

import android.util.Log
import com.google.gson.Gson
import com.myproject.summonerstoolkit.data.local.dao.RemoteConfigDao
import com.myproject.summonerstoolkit.data.local.entity.RemoteConfigEntity
import com.myproject.summonerstoolkit.data.remote.api.RemoteConfigApi
import com.myproject.summonerstoolkit.data.remote.dto.RemoteAiConfigDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteConfigIndexDto
import com.myproject.summonerstoolkit.data.remote.dto.RemotePatchNotesDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteProBuildsDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteSynergyDto
import com.myproject.summonerstoolkit.data.remote.dto.RemoteTierListDto
import com.myproject.summonerstoolkit.util.Constants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for managing remote configuration data with local caching.
 * This allows the app to be updated without releasing a new version.
 */
@Singleton
class RemoteConfigRepository @Inject constructor(
    private val remoteConfigApi: RemoteConfigApi,
    private val remoteConfigDao: RemoteConfigDao,
    private val gson: Gson
) {
    companion object {
        private const val TAG = "RemoteConfigRepo"
    }

    /**
     * Check if cache is still valid (not expired)
     */
    private suspend fun isCacheValid(key: String): Boolean {
        val lastUpdated = remoteConfigDao.getLastUpdated(key) ?: return false
        val cacheAgeMinutes = (System.currentTimeMillis() - lastUpdated) / (1000 * 60)
        return cacheAgeMinutes < Constants.REMOTE_CONFIG_CACHE_MINUTES
    }

    /**
     * Fetch config index to check for updates
     */
    suspend fun fetchConfigIndex(): RemoteConfigIndexDto? = withContext(Dispatchers.IO) {
        try {
            val index = remoteConfigApi.getConfigIndex(Constants.RemoteConfig.INDEX_URL)
            // Cache the index
            remoteConfigDao.insertConfig(
                RemoteConfigEntity(
                    key = Constants.RemoteConfig.KEY_CONFIG_INDEX,
                    jsonData = gson.toJson(index),
                    version = 0
                )
            )
            index
        } catch (e: Exception) {
            Log.e(TAG, "Failed to fetch config index", e)
            // Try to return cached index
            getCachedConfigIndex()
        }
    }

    private suspend fun getCachedConfigIndex(): RemoteConfigIndexDto? {
        val cached = remoteConfigDao.getConfig(Constants.RemoteConfig.KEY_CONFIG_INDEX)
        return cached?.let {
            try {
                gson.fromJson(it.jsonData, RemoteConfigIndexDto::class.java)
            } catch (e: Exception) {
                null
            }
        }
    }

    /**
     * Fetch patch notes with caching
     */
    suspend fun getPatchNotes(forceRefresh: Boolean = false): RemotePatchNotesDto? = withContext(Dispatchers.IO) {
        val key = Constants.RemoteConfig.KEY_PATCH_NOTES

        // Return cached data if valid and not forcing refresh
        if (!forceRefresh && isCacheValid(key)) {
            getCachedPatchNotes()?.let { return@withContext it }
        }

        try {
            val data = remoteConfigApi.getPatchNotes(Constants.RemoteConfig.PATCH_NOTES_URL)
            // Cache the data
            remoteConfigDao.insertConfig(
                RemoteConfigEntity(
                    key = key,
                    jsonData = gson.toJson(data),
                    version = data.version
                )
            )
            data
        } catch (e: Exception) {
            Log.e(TAG, "Failed to fetch patch notes", e)
            // Return cached data on error
            getCachedPatchNotes()
        }
    }

    private suspend fun getCachedPatchNotes(): RemotePatchNotesDto? {
        val cached = remoteConfigDao.getConfig(Constants.RemoteConfig.KEY_PATCH_NOTES)
        return cached?.let {
            try {
                gson.fromJson(it.jsonData, RemotePatchNotesDto::class.java)
            } catch (e: Exception) {
                null
            }
        }
    }

    /**
     * Fetch tier list with caching
     */
    suspend fun getTierList(forceRefresh: Boolean = false): RemoteTierListDto? = withContext(Dispatchers.IO) {
        val key = Constants.RemoteConfig.KEY_TIER_LIST

        if (!forceRefresh && isCacheValid(key)) {
            getCachedTierList()?.let { return@withContext it }
        }

        try {
            val data = remoteConfigApi.getTierList(Constants.RemoteConfig.TIER_LIST_URL)
            remoteConfigDao.insertConfig(
                RemoteConfigEntity(
                    key = key,
                    jsonData = gson.toJson(data),
                    version = data.version
                )
            )
            data
        } catch (e: Exception) {
            Log.e(TAG, "Failed to fetch tier list", e)
            getCachedTierList()
        }
    }

    private suspend fun getCachedTierList(): RemoteTierListDto? {
        val cached = remoteConfigDao.getConfig(Constants.RemoteConfig.KEY_TIER_LIST)
        return cached?.let {
            try {
                gson.fromJson(it.jsonData, RemoteTierListDto::class.java)
            } catch (e: Exception) {
                null
            }
        }
    }

    /**
     * Fetch synergy data with caching
     */
    suspend fun getSynergyData(forceRefresh: Boolean = false): RemoteSynergyDto? = withContext(Dispatchers.IO) {
        val key = Constants.RemoteConfig.KEY_SYNERGY

        if (!forceRefresh && isCacheValid(key)) {
            getCachedSynergyData()?.let { return@withContext it }
        }

        try {
            val data = remoteConfigApi.getSynergyData(Constants.RemoteConfig.SYNERGY_URL)
            remoteConfigDao.insertConfig(
                RemoteConfigEntity(
                    key = key,
                    jsonData = gson.toJson(data),
                    version = data.version
                )
            )
            data
        } catch (e: Exception) {
            Log.e(TAG, "Failed to fetch synergy data", e)
            getCachedSynergyData()
        }
    }

    private suspend fun getCachedSynergyData(): RemoteSynergyDto? {
        val cached = remoteConfigDao.getConfig(Constants.RemoteConfig.KEY_SYNERGY)
        return cached?.let {
            try {
                gson.fromJson(it.jsonData, RemoteSynergyDto::class.java)
            } catch (e: Exception) {
                null
            }
        }
    }

    /**
     * Check if updates are available
     */
    suspend fun checkForUpdates(): UpdateCheckResult = withContext(Dispatchers.IO) {
        try {
            val remoteIndex = fetchConfigIndex() ?: return@withContext UpdateCheckResult.Error("Config alınamadı")

            val patchNotesVersion = remoteConfigDao.getVersion(Constants.RemoteConfig.KEY_PATCH_NOTES) ?: 0
            val tierListVersion = remoteConfigDao.getVersion(Constants.RemoteConfig.KEY_TIER_LIST) ?: 0
            val synergyVersion = remoteConfigDao.getVersion(Constants.RemoteConfig.KEY_SYNERGY) ?: 0

            val updates = mutableListOf<String>()
            if (remoteIndex.patchNotesVersion > patchNotesVersion) updates.add("Yama Notları")
            if (remoteIndex.tierListVersion > tierListVersion) updates.add("Tier List")
            if (remoteIndex.synergyVersion > synergyVersion) updates.add("Synergy Data")

            if (updates.isEmpty()) {
                UpdateCheckResult.UpToDate(remoteIndex.lastGamePatch)
            } else {
                UpdateCheckResult.UpdatesAvailable(updates, remoteIndex.lastGamePatch)
            }
        } catch (e: Exception) {
            UpdateCheckResult.Error(e.message ?: "Güncelleme kontrolü başarısız")
        }
    }

    /**
     * Fetch AI assistant config (system prompt, model, quick prompts) with caching
     */
    suspend fun getAiConfig(forceRefresh: Boolean = false): RemoteAiConfigDto? = withContext(Dispatchers.IO) {
        val key = Constants.RemoteConfig.KEY_AI_CONFIG
        if (!forceRefresh && isCacheValid(key)) {
            getCachedAiConfig()?.let { return@withContext it }
        }
        try {
            val data = remoteConfigApi.getAiConfig(Constants.RemoteConfig.AI_CONFIG_URL)
            remoteConfigDao.insertConfig(
                RemoteConfigEntity(
                    key = key,
                    jsonData = gson.toJson(data),
                    version = data.version
                )
            )
            data
        } catch (e: Exception) {
            Log.e(TAG, "Failed to fetch AI config", e)
            getCachedAiConfig()
        }
    }

    private suspend fun getCachedAiConfig(): RemoteAiConfigDto? {
        val cached = remoteConfigDao.getConfig(Constants.RemoteConfig.KEY_AI_CONFIG)
        return cached?.let {
            try {
                gson.fromJson(it.jsonData, RemoteAiConfigDto::class.java)
            } catch (e: Exception) {
                null
            }
        }
    }

    /**
     * Fetch pro builds (live pro player matches) with caching
     */
    suspend fun getProBuilds(forceRefresh: Boolean = false): RemoteProBuildsDto? = withContext(Dispatchers.IO) {
        val key = Constants.RemoteConfig.KEY_PRO_BUILDS
        if (!forceRefresh && isCacheValid(key)) {
            getCachedProBuilds()?.let { return@withContext it }
        }
        try {
            val data = remoteConfigApi.getProBuilds(Constants.RemoteConfig.PRO_BUILDS_URL)
            remoteConfigDao.insertConfig(
                RemoteConfigEntity(
                    key = key,
                    jsonData = gson.toJson(data),
                    version = data.version
                )
            )
            data
        } catch (e: Exception) {
            Log.e(TAG, "Failed to fetch pro builds", e)
            getCachedProBuilds()
        }
    }

    private suspend fun getCachedProBuilds(): RemoteProBuildsDto? {
        val cached = remoteConfigDao.getConfig(Constants.RemoteConfig.KEY_PRO_BUILDS)
        return cached?.let {
            try {
                gson.fromJson(it.jsonData, RemoteProBuildsDto::class.java)
            } catch (e: Exception) {
                null
            }
        }
    }

    /**
     * Force refresh all data
     */
    suspend fun refreshAllData(): Boolean = withContext(Dispatchers.IO) {
        try {
            getPatchNotes(forceRefresh = true)
            getTierList(forceRefresh = true)
            getSynergyData(forceRefresh = true)
            getAiConfig(forceRefresh = true)
            getProBuilds(forceRefresh = true)
            true
        } catch (e: Exception) {
            Log.e(TAG, "Failed to refresh all data", e)
            false
        }
    }
}

sealed class UpdateCheckResult {
    data class UpToDate(val gamePatch: String) : UpdateCheckResult()
    data class UpdatesAvailable(val updates: List<String>, val gamePatch: String) : UpdateCheckResult()
    data class Error(val message: String) : UpdateCheckResult()
}
