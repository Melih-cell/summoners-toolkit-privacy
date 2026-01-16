package com.myproject.summonerstoolkit.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.data.cache.CacheManager
import com.myproject.summonerstoolkit.data.local.dao.CacheDao
import com.myproject.summonerstoolkit.domain.repository.ChampionRepository
import com.myproject.summonerstoolkit.domain.repository.ItemRepository
import com.myproject.summonerstoolkit.domain.repository.VersionRepository
import com.myproject.summonerstoolkit.util.Resource
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first
import java.util.concurrent.TimeUnit

@HiltWorker
class CacheSyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val versionRepository: VersionRepository,
    private val championRepository: ChampionRepository,
    private val itemRepository: ItemRepository,
    private val cacheManager: CacheManager,
    private val analyticsManager: AnalyticsManager
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            analyticsManager.logFeatureUsage("background_sync_started")

            // Get cached version
            val latestVersion = versionRepository.getCachedVersion()

            // Check if cache needs update
            val championsValid = cacheManager.isCacheValid(
                CacheDao.CACHE_KEY_CHAMPIONS,
                CacheManager.TTL_CHAMPIONS
            )

            if (!championsValid) {
                // Sync champions - collect first non-loading result
                championRepository.getChampions().first { result ->
                    when (result) {
                        is Resource.Success -> {
                            cacheManager.updateCacheMetadata(CacheDao.CACHE_KEY_CHAMPIONS, latestVersion)
                            analyticsManager.logFeatureUsage("champions_synced")
                            true
                        }
                        is Resource.Error -> true
                        is Resource.Loading -> false
                    }
                }
            }

            val itemsValid = cacheManager.isCacheValid(
                CacheDao.CACHE_KEY_ITEMS,
                CacheManager.TTL_ITEMS
            )

            if (!itemsValid) {
                // Sync items - collect first non-loading result
                itemRepository.getItems().first { result ->
                    when (result) {
                        is Resource.Success -> {
                            cacheManager.updateCacheMetadata(CacheDao.CACHE_KEY_ITEMS, latestVersion)
                            analyticsManager.logFeatureUsage("items_synced")
                            true
                        }
                        is Resource.Error -> true
                        is Resource.Loading -> false
                    }
                }
            }

            // Clear expired cache
            cacheManager.clearExpiredCache()

            analyticsManager.logFeatureUsage("background_sync_completed")
            Result.success()
        } catch (e: Exception) {
            analyticsManager.logError("CacheSyncWorker", "Sync failed", e)
            Result.retry()
        }
    }

    companion object {
        const val WORK_NAME = "cache_sync_work"

        fun createWorkRequest(): PeriodicWorkRequest {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .setRequiresBatteryNotLow(true)
                .build()

            return PeriodicWorkRequestBuilder<CacheSyncWorker>(
                repeatInterval = 6,
                repeatIntervalTimeUnit = TimeUnit.HOURS
            )
                .setConstraints(constraints)
                .setBackoffCriteria(
                    BackoffPolicy.EXPONENTIAL,
                    WorkRequest.MIN_BACKOFF_MILLIS,
                    TimeUnit.MILLISECONDS
                )
                .addTag(WORK_NAME)
                .build()
        }

        fun createOneTimeRequest(): OneTimeWorkRequest {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()

            return OneTimeWorkRequestBuilder<CacheSyncWorker>()
                .setConstraints(constraints)
                .addTag(WORK_NAME)
                .build()
        }
    }
}
