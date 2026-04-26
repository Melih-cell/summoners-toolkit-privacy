package com.myproject.summonerstoolkit

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.WorkManager
import coil.ImageLoader
import coil.ImageLoaderFactory
import com.google.firebase.crashlytics.ktx.crashlytics
import com.google.firebase.ktx.Firebase
import com.myproject.summonerstoolkit.analytics.AnalyticsManager
import com.myproject.summonerstoolkit.data.ads.AdManager
import com.myproject.summonerstoolkit.data.ads.AppOpenAdManager
import com.myproject.summonerstoolkit.data.local.PremiumPreferences
import com.myproject.summonerstoolkit.data.notifications.NotificationChannelInitializer
import com.myproject.summonerstoolkit.data.worker.CacheSyncWorker
import com.myproject.summonerstoolkit.util.ImageLoaderConfig
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@HiltAndroidApp
class SummonersToolkitApp : Application(), Configuration.Provider, ImageLoaderFactory {

    @Inject
    lateinit var adManager: AdManager

    @Inject
    lateinit var appOpenAdManager: AppOpenAdManager

    @Inject
    lateinit var premiumPreferences: PremiumPreferences

    @Inject
    lateinit var analyticsManager: AnalyticsManager

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    @Inject
    lateinit var notificationChannelInitializer: NotificationChannelInitializer

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .setMinimumLoggingLevel(if (BuildConfig.DEBUG) android.util.Log.DEBUG else android.util.Log.ERROR)
            .build()

    override fun onCreate() {
        super.onCreate()

        // Initialize Firebase Crashlytics
        initializeCrashlytics()

        // Initialize AdMob SDK
        adManager.initialize()

        // Wire app open ads to process lifecycle
        appOpenAdManager.attach(this)

        // Create notification channels (FCM data messages need them on Android 8+)
        notificationChannelInitializer.createChannels()

        // Set initial user properties
        setupAnalytics()

        // Schedule background cache sync
        scheduleCacheSync()
    }

    private fun initializeCrashlytics() {
        // Enable Crashlytics collection (can be disabled for debug builds)
        Firebase.crashlytics.setCrashlyticsCollectionEnabled(!BuildConfig.DEBUG)

        // Set custom keys for better crash context
        Firebase.crashlytics.setCustomKey("app_version", BuildConfig.VERSION_NAME)
        Firebase.crashlytics.setCustomKey("build_type", BuildConfig.BUILD_TYPE)
    }

    private fun setupAnalytics() {
        // Track premium status for segmentation
        runBlocking {
            val isPremium = premiumPreferences.isPremium.first()
            analyticsManager.setUserPremiumStatus(isPremium)
        }
    }

    private fun scheduleCacheSync() {
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            CacheSyncWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            CacheSyncWorker.createWorkRequest()
        )
    }

    // Manual sync trigger (can be called from settings or pull-to-refresh)
    fun triggerManualSync() {
        WorkManager.getInstance(this).enqueue(CacheSyncWorker.createOneTimeRequest())
        analyticsManager.logFeatureUsage("manual_sync_triggered")
    }

    /**
     * Creates an optimized ImageLoader with memory and disk caching
     * for better performance when loading champion images and assets.
     */
    override fun newImageLoader(): ImageLoader {
        return ImageLoaderConfig.createImageLoader(this)
    }
}
