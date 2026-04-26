package com.myproject.summonerstoolkit.data.ads

import android.app.Activity
import android.app.Application
import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.appopen.AppOpenAd
import com.myproject.summonerstoolkit.data.local.PremiumPreferences
import com.myproject.summonerstoolkit.util.Constants
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject
import javax.inject.Singleton

/**
 * App Open ads run when the user brings the app back to the foreground.
 * They are gated by:
 *  - Premium status (premium users never see them)
 *  - A cooldown so the same user doesn't see one every minute
 *  - Cold-start exclusion (we don't want it stacked on top of the first splash)
 */
@Singleton
class AppOpenAdManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val premiumPreferences: PremiumPreferences
) : DefaultLifecycleObserver, Application.ActivityLifecycleCallbacks {

    companion object {
        private const val TAG = "AppOpenAdManager"
        private const val LOAD_TIMEOUT_HOURS = 4L
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private var appOpenAd: AppOpenAd? = null
    private var isLoadingAd = false
    private var isShowingAd = false
    private var loadTime: Long = 0
    private var lastShownTime: Long = 0
    private var currentActivity: Activity? = null

    /**
     * Returns true the first time we resume to foreground after a cold start so
     * we can suppress that one — splash already covers it.
     */
    private var isFirstResume = true

    fun attach(application: Application) {
        application.registerActivityLifecycleCallbacks(this)
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
    }

    private fun isAdAvailable(): Boolean {
        return appOpenAd != null && wasLoadTimeLessThanNHoursAgo()
    }

    private fun wasLoadTimeLessThanNHoursAgo(): Boolean {
        val dateDifference = Date().time - loadTime
        val numMilliSecondsPerHour = 3_600_000L
        return dateDifference < numMilliSecondsPerHour * LOAD_TIMEOUT_HOURS
    }

    fun loadAd() {
        if (isLoadingAd || isAdAvailable()) return

        scope.launch {
            // Premium users get nothing to load
            if (premiumPreferences.isPremium.first()) return@launch

            isLoadingAd = true
            val request = AdRequest.Builder().build()
            AppOpenAd.load(
                context,
                Constants.Ads.APP_OPEN_AD_UNIT_ID,
                request,
                object : AppOpenAd.AppOpenAdLoadCallback() {
                    override fun onAdLoaded(ad: AppOpenAd) {
                        appOpenAd = ad
                        isLoadingAd = false
                        loadTime = Date().time
                        Log.d(TAG, "App open ad loaded")
                    }

                    override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                        isLoadingAd = false
                        Log.e(TAG, "App open ad failed to load: ${loadAdError.message}")
                    }
                }
            )
        }
    }

    private fun showAdIfAvailable() {
        val activity = currentActivity ?: return
        if (isShowingAd) return

        scope.launch {
            if (premiumPreferences.isPremium.first()) return@launch

            // cooldown
            val sinceLast = System.currentTimeMillis() - lastShownTime
            if (sinceLast < Constants.Ads.APP_OPEN_COOLDOWN_MS) {
                return@launch
            }

            val ad = appOpenAd
            if (ad == null || !wasLoadTimeLessThanNHoursAgo()) {
                loadAd()
                return@launch
            }

            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    appOpenAd = null
                    isShowingAd = false
                    lastShownTime = System.currentTimeMillis()
                    loadAd()
                }

                override fun onAdFailedToShowFullScreenContent(error: AdError) {
                    appOpenAd = null
                    isShowingAd = false
                    Log.e(TAG, "App open ad failed to show: ${error.message}")
                    loadAd()
                }

                override fun onAdShowedFullScreenContent() {
                    isShowingAd = true
                }
            }
            ad.show(activity)
        }
    }

    // Process lifecycle - foreground / background
    override fun onStart(owner: LifecycleOwner) {
        if (isFirstResume) {
            // Splash already handles cold start; skip this one and just preload.
            isFirstResume = false
            loadAd()
            return
        }
        showAdIfAvailable()
    }

    // Activity callbacks - keep ref to current activity for showing
    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}
    override fun onActivityStarted(activity: Activity) {
        if (!isShowingAd) currentActivity = activity
    }
    override fun onActivityResumed(activity: Activity) {
        if (!isShowingAd) currentActivity = activity
    }
    override fun onActivityPaused(activity: Activity) {}
    override fun onActivityStopped(activity: Activity) {}
    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}
    override fun onActivityDestroyed(activity: Activity) {
        if (currentActivity === activity) currentActivity = null
    }
}
