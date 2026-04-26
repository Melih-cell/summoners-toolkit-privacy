package com.myproject.summonerstoolkit.presentation.ui.components.ads

import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.data.ads.NativeAdLoader
import com.myproject.summonerstoolkit.presentation.viewmodel.SubscriptionViewModel

/**
 * In-feed native ad. Place between content cards (champion list, tier list, etc.).
 * Hidden for premium users.
 */
@Composable
fun NativeAdCard(
    modifier: Modifier = Modifier,
    nativeAdLoader: NativeAdLoader,
    subscriptionViewModel: SubscriptionViewModel = hiltViewModel()
) {
    val isPremium by subscriptionViewModel.isPremium.collectAsState()
    if (isPremium) return

    var nativeAd by remember { mutableStateOf<NativeAd?>(null) }

    LaunchedEffect(Unit) {
        nativeAd = nativeAdLoader.loadAd()
    }

    DisposableEffect(nativeAd) {
        onDispose {
            nativeAd?.destroy()
        }
    }

    val ad = nativeAd ?: return

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(12.dp))
    ) {
        AndroidView(
            modifier = Modifier.fillMaxWidth(),
            factory = { context ->
                val view = LayoutInflater.from(context)
                    .inflate(R.layout.native_ad_layout, null) as NativeAdView
                bindNativeAd(view, ad)
                view
            },
            update = { view ->
                bindNativeAd(view, ad)
            }
        )
    }
}

private fun bindNativeAd(adView: NativeAdView, nativeAd: NativeAd) {
    val headline = adView.findViewById<TextView>(R.id.native_ad_headline)
    val body = adView.findViewById<TextView>(R.id.native_ad_body)
    val cta = adView.findViewById<Button>(R.id.native_ad_call_to_action)
    val icon = adView.findViewById<ImageView>(R.id.native_ad_icon)
    val advertiser = adView.findViewById<TextView>(R.id.native_ad_advertiser)
    val media = adView.findViewById<com.google.android.gms.ads.nativead.MediaView>(R.id.native_ad_media)

    headline.text = nativeAd.headline
    adView.headlineView = headline

    nativeAd.body?.let {
        body.text = it
        body.visibility = android.view.View.VISIBLE
        adView.bodyView = body
    } ?: run { body.visibility = android.view.View.GONE }

    nativeAd.callToAction?.let {
        cta.text = it
        cta.visibility = android.view.View.VISIBLE
        adView.callToActionView = cta
    } ?: run { cta.visibility = android.view.View.GONE }

    nativeAd.icon?.let {
        icon.setImageDrawable(it.drawable)
        icon.visibility = android.view.View.VISIBLE
        adView.iconView = icon
    } ?: run { icon.visibility = android.view.View.GONE }

    nativeAd.advertiser?.let {
        advertiser.text = it
        advertiser.visibility = android.view.View.VISIBLE
        adView.advertiserView = advertiser
    } ?: run { advertiser.visibility = android.view.View.GONE }

    nativeAd.mediaContent?.let {
        media.mediaContent = it
        media.visibility = android.view.View.VISIBLE
        adView.mediaView = media
    } ?: run { media.visibility = android.view.View.GONE }

    adView.setNativeAd(nativeAd)
}
