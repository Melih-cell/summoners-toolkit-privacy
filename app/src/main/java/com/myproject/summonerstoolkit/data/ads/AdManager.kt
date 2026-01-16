package com.myproject.summonerstoolkit.data.ads

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import com.myproject.summonerstoolkit.data.local.PremiumPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AdManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val premiumPreferences: PremiumPreferences
) {
    companion object {
        private const val TAG = "AdManager"

        // Production Ad Unit IDs
        const val BANNER_AD_UNIT_ID = "ca-app-pub-7243391327243727/7338937450"
        const val INTERSTITIAL_AD_UNIT_ID = "ca-app-pub-7243391327243727/2709427305"
        const val REWARDED_AD_UNIT_ID = "ca-app-pub-7243391327243727/9083263966"

        // Ad frequency settings
        const val INTERSTITIAL_FREQUENCY = 3 // Show every 3rd navigation
        const val INTERSTITIAL_COOLDOWN_MS = 60_000L // 60 seconds minimum between ads
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private var interstitialAd: InterstitialAd? = null
    private var rewardedAd: RewardedAd? = null

    private val _isInterstitialLoading = MutableStateFlow(false)
    val isInterstitialLoading: StateFlow<Boolean> = _isInterstitialLoading.asStateFlow()

    private val _isRewardedLoading = MutableStateFlow(false)
    val isRewardedLoading: StateFlow<Boolean> = _isRewardedLoading.asStateFlow()

    private val _isInitialized = MutableStateFlow(false)
    val isInitialized: StateFlow<Boolean> = _isInitialized.asStateFlow()

    fun initialize() {
        MobileAds.initialize(context) { initializationStatus ->
            Log.d(TAG, "AdMob initialized: $initializationStatus")
            _isInitialized.value = true

            // Preload ads
            loadInterstitialAd()
            loadRewardedAd()
        }
    }

    // Banner Ad - handled directly in BannerAdView composable

    // Interstitial Ad
    fun loadInterstitialAd() {
        if (_isInterstitialLoading.value || interstitialAd != null) return

        _isInterstitialLoading.value = true

        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            context,
            INTERSTITIAL_AD_UNIT_ID,
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    Log.d(TAG, "Interstitial ad loaded")
                    interstitialAd = ad
                    _isInterstitialLoading.value = false
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    Log.e(TAG, "Interstitial ad failed to load: ${loadAdError.message}")
                    interstitialAd = null
                    _isInterstitialLoading.value = false
                }
            }
        )
    }

    fun showInterstitialAd(
        activity: Activity,
        onAdDismissed: () -> Unit,
        onAdShowFailed: () -> Unit = {}
    ) {
        scope.launch {
            // Check if premium user
            if (premiumPreferences.isPremium.first()) {
                onAdDismissed()
                return@launch
            }

            val ad = interstitialAd
            if (ad == null) {
                onAdShowFailed()
                loadInterstitialAd()
                return@launch
            }

            ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                override fun onAdDismissedFullScreenContent() {
                    Log.d(TAG, "Interstitial ad dismissed")
                    interstitialAd = null
                    loadInterstitialAd()
                    scope.launch {
                        premiumPreferences.updateLastInterstitialTime()
                        premiumPreferences.resetInterstitialCounter()
                    }
                    onAdDismissed()
                }

                override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                    Log.e(TAG, "Interstitial ad failed to show: ${adError.message}")
                    interstitialAd = null
                    loadInterstitialAd()
                    onAdShowFailed()
                }
            }

            ad.show(activity)
        }
    }

    suspend fun maybeShowInterstitialAd(
        activity: Activity,
        onComplete: () -> Unit
    ) {
        // Check if premium user
        if (premiumPreferences.isPremium.first()) {
            onComplete()
            return
        }

        // Increment counter
        premiumPreferences.incrementInterstitialCounter()

        // Check if should show ad
        if (premiumPreferences.shouldShowInterstitial(INTERSTITIAL_FREQUENCY, INTERSTITIAL_COOLDOWN_MS)) {
            showInterstitialAd(
                activity = activity,
                onAdDismissed = onComplete,
                onAdShowFailed = onComplete
            )
        } else {
            onComplete()
        }
    }

    // Rewarded Ad
    fun loadRewardedAd() {
        if (_isRewardedLoading.value || rewardedAd != null) return

        _isRewardedLoading.value = true

        val adRequest = AdRequest.Builder().build()

        RewardedAd.load(
            context,
            REWARDED_AD_UNIT_ID,
            adRequest,
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    Log.d(TAG, "Rewarded ad loaded")
                    rewardedAd = ad
                    _isRewardedLoading.value = false
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    Log.e(TAG, "Rewarded ad failed to load: ${loadAdError.message}")
                    rewardedAd = null
                    _isRewardedLoading.value = false
                }
            }
        )
    }

    fun showRewardedAd(
        activity: Activity,
        onRewarded: () -> Unit,
        onAdDismissed: () -> Unit,
        onAdShowFailed: () -> Unit = {}
    ) {
        val ad = rewardedAd
        if (ad == null) {
            onAdShowFailed()
            loadRewardedAd()
            return
        }

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                Log.d(TAG, "Rewarded ad dismissed")
                rewardedAd = null
                loadRewardedAd()
                onAdDismissed()
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                Log.e(TAG, "Rewarded ad failed to show: ${adError.message}")
                rewardedAd = null
                loadRewardedAd()
                onAdShowFailed()
            }
        }

        ad.show(activity) { rewardItem ->
            Log.d(TAG, "User earned reward: ${rewardItem.amount} ${rewardItem.type}")
            onRewarded()
        }
    }

    fun isRewardedAdReady(): Boolean = rewardedAd != null

    fun isInterstitialAdReady(): Boolean = interstitialAd != null
}
