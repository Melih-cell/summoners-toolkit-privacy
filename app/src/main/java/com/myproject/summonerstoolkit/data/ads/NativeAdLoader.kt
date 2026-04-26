package com.myproject.summonerstoolkit.data.ads

import android.content.Context
import android.util.Log
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdOptions
import com.myproject.summonerstoolkit.util.Constants
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

/**
 * Loads a single native ad. Each placement should keep its own NativeAd instance
 * and call [NativeAd.destroy] when the screen is disposed.
 */
@Singleton
class NativeAdLoader @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        private const val TAG = "NativeAdLoader"
    }

    suspend fun loadAd(): NativeAd? = suspendCancellableCoroutine { cont ->
        val options = NativeAdOptions.Builder()
            .setAdChoicesPlacement(NativeAdOptions.ADCHOICES_TOP_RIGHT)
            .setRequestMultipleImages(false)
            .build()

        val loader = AdLoader.Builder(context, Constants.Ads.NATIVE_AD_UNIT_ID)
            .forNativeAd { nativeAd ->
                if (cont.isActive) cont.resume(nativeAd)
            }
            .withAdListener(object : AdListener() {
                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.w(TAG, "Native ad failed to load: ${error.message}")
                    if (cont.isActive) cont.resume(null)
                }
            })
            .withNativeAdOptions(options)
            .build()

        loader.loadAd(AdRequest.Builder().build())
    }
}
