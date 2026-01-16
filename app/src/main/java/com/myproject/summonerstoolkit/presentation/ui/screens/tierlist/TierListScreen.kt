package com.myproject.summonerstoolkit.presentation.ui.screens.tierlist

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.myproject.summonerstoolkit.R
import coil.compose.AsyncImage
import com.myproject.summonerstoolkit.domain.model.ChampionRole
import com.myproject.summonerstoolkit.domain.model.Tier
import com.myproject.summonerstoolkit.domain.model.TierListEntry
import com.myproject.summonerstoolkit.domain.model.Trend
import com.myproject.summonerstoolkit.presentation.ui.components.ads.BannerAdView
import com.myproject.summonerstoolkit.presentation.viewmodel.TierListViewModel
import com.myproject.summonerstoolkit.util.Constants

@Composable
fun TierListScreen(
    viewModel: TierListViewModel = hiltViewModel()
) {
    val tierList by viewModel.tierList.collectAsState()
    val selectedRole by viewModel.selectedRole.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Meta Tier List",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(16.dp)
        )

        // Banner Ad
        BannerAdView()

        // Role Filter
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedRole == null,
                onClick = { viewModel.onRoleSelected(null) },
                label = { Text(stringResource(R.string.filter_all)) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                )
            )
            ChampionRole.entries.forEach { role ->
                FilterChip(
                    selected = selectedRole == role,
                    onClick = { viewModel.onRoleSelected(role) },
                    label = { Text(role.displayName) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Tier Groups
        val groupedByTier = tierList.groupBy { it.tier }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Tier.entries.forEach { tier ->
                val championsInTier = groupedByTier[tier] ?: emptyList()
                if (championsInTier.isNotEmpty()) {
                    item {
                        TierHeader(tier = tier)
                    }
                    items(championsInTier) { entry ->
                        TierListCard(entry = entry)
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
private fun TierHeader(tier: Tier) {
    val tierDescription = when (tier) {
        Tier.S_PLUS -> stringResource(R.string.tier_god)
        Tier.S -> stringResource(R.string.tier_s)
        Tier.A -> stringResource(R.string.tier_a)
        Tier.B -> stringResource(R.string.tier_b)
        Tier.C -> stringResource(R.string.tier_c)
        Tier.D -> stringResource(R.string.tier_d)
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(tier.color)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = tier.displayName,
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = tierDescription,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun TierListCard(entry: TierListEntry) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Champion Image
            AsyncImage(
                model = Constants.getChampionImageUrl(Constants.DEFAULT_GAME_VERSION, entry.championId),
                contentDescription = entry.championName,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Champion Info
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = entry.championName,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .background(
                                Color(entry.tier.color).copy(alpha = 0.2f),
                                RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = entry.tier.displayName,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(entry.tier.color)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatText(label = "WR", value = "${entry.winRate}%",
                        color = if (entry.winRate >= 51) Color(0xFF4CAF50) else Color(0xFFE84057))
                    StatText(label = "PR", value = "${entry.pickRate}%", color = MaterialTheme.colorScheme.secondary)
                    StatText(label = "BR", value = "${entry.banRate}%", color = Color(0xFFE84057))
                }
            }

            // Role Badge
            Box(
                modifier = Modifier
                    .background(
                        MaterialTheme.colorScheme.surfaceVariant,
                        RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = entry.role.displayName,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Trend
            Icon(
                painter = painterResource(
                    id = when (entry.trend) {
                        Trend.RISING -> R.drawable.ic_arrow_up
                        Trend.FALLING -> R.drawable.ic_arrow_down
                        Trend.STABLE -> R.drawable.ic_stable
                    }
                ),
                contentDescription = entry.trend.displayName,
                tint = when (entry.trend) {
                    Trend.RISING -> Color(0xFF4CAF50)
                    Trend.FALLING -> Color(0xFFE84057)
                    Trend.STABLE -> Color(0xFF9E9E9E)
                },
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
private fun StatText(label: String, value: String, color: Color) {
    Row {
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Bold
        )
    }
}
