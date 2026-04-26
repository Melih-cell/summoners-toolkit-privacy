package com.myproject.summonerstoolkit.presentation.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.domain.model.ChampionRole
import com.myproject.summonerstoolkit.domain.model.TierListEntry
import com.myproject.summonerstoolkit.util.Resource
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.flow.first

class SummonersWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val entry = EntryPointAccessors.fromApplication(
            context,
            WidgetEntryPoint::class.java
        )

        val rewardAvailable = runCatching {
            entry.dailyRewardRepository().canClaimToday()
        }.getOrDefault(false)

        val topTier: TierListEntry? = runCatching {
            val first = entry.tierListRepository()
                .getTierListByRole(ChampionRole.MID)
                .first()
            (first as? Resource.Success)?.data
                ?.maxByOrNull { it.winRate }
        }.getOrNull()

        provideContent {
            GlanceTheme {
                WidgetContent(
                    rewardAvailable = rewardAvailable,
                    topChampion = topTier?.championName,
                    winRate = topTier?.winRate?.toDouble()
                )
            }
        }
    }
}

@Composable
private fun WidgetContent(
    rewardAvailable: Boolean,
    topChampion: String?,
    winRate: Double?
) {
    Box(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(ColorProvider(R.color.widget_background))
            .cornerRadius(16.dp)
            .padding(12.dp)
    ) {
        Column(modifier = GlanceModifier.fillMaxSize()) {
            Text(
                text = "Summoner's Toolkit",
                style = TextStyle(
                    color = ColorProvider(R.color.widget_accent),
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(modifier = GlanceModifier.height(8.dp))
            Row(
                modifier = GlanceModifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (rewardAvailable) "🎁 Günlük ödül hazır!" else "⏳ Yarın tekrar gel",
                    style = TextStyle(color = ColorProvider(R.color.widget_text))
                )
            }
            Spacer(modifier = GlanceModifier.height(8.dp))
            Text(
                text = "S+ Tier (MID)",
                style = TextStyle(
                    color = ColorProvider(R.color.widget_accent),
                    fontWeight = FontWeight.Bold
                )
            )
            Text(
                text = topChampion?.let {
                    val wr = winRate?.let { rate -> " · %${"%.1f".format(rate)} WR" } ?: ""
                    "$it$wr"
                } ?: "Veri yok",
                style = TextStyle(color = ColorProvider(R.color.widget_text))
            )
        }
    }
}

class SummonersWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = SummonersWidget()
}
