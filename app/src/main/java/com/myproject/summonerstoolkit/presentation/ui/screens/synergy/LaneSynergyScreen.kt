package com.myproject.summonerstoolkit.presentation.ui.screens.synergy

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.data.local.ChampionDataProvider
import com.myproject.summonerstoolkit.domain.model.GankStyle
import com.myproject.summonerstoolkit.domain.model.LaneRole
import com.myproject.summonerstoolkit.domain.model.LaneSynergy
import com.myproject.summonerstoolkit.domain.model.LaneSynergyPair
import com.myproject.summonerstoolkit.domain.model.PowerSpike
import com.myproject.summonerstoolkit.domain.model.SynergyScore
import com.myproject.summonerstoolkit.ui.theme.LolGold
import com.myproject.summonerstoolkit.util.Constants

enum class SynergyType(val displayName: String, val icon: String, val color: Long) {
    MID_JUNGLE("Mid + Jungle", "⚡🌲", 0xFF9932CC),
    TOP_JUNGLE("Top + Jungle", "🛡️🌲", 0xFF8B5A2B)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LaneSynergyScreen(
    synergyType: SynergyType,
    onChampionClick: (String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf<LaneRole?>(null) }

    val synergies = when (synergyType) {
        SynergyType.MID_JUNGLE -> ChampionDataProvider.getAllMidJungleSynergies()
        SynergyType.TOP_JUNGLE -> ChampionDataProvider.getAllTopJungleSynergies()
    }

    val filteredSynergies = synergies.values.filter { synergy ->
        val matchesSearch = searchQuery.isEmpty() ||
            synergy.championName.contains(searchQuery, ignoreCase = true)
        val matchesRole = selectedRole == null || synergy.role == selectedRole
        matchesSearch && matchesRole
    }

    val laneRole = when (synergyType) {
        SynergyType.MID_JUNGLE -> LaneRole.MID
        SynergyType.TOP_JUNGLE -> LaneRole.TOP
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(synergyType.color).copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = synergyType.icon,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = synergyType.displayName,
                    style = MaterialTheme.typography.headlineSmall,
                    color = LolGold,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.lane_jungle_synergy),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.search_champion)) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = LolGold,
                cursorColor = LolGold
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Role Filter
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    label = stringResource(R.string.filter_all),
                    isSelected = selectedRole == null,
                    onClick = { selectedRole = null }
                )
            }
            item {
                FilterChip(
                    label = "${laneRole.icon} ${laneRole.displayName}",
                    isSelected = selectedRole == laneRole,
                    onClick = { selectedRole = laneRole },
                    color = Color(laneRole.color)
                )
            }
            item {
                FilterChip(
                    label = "${LaneRole.JUNGLE.icon} ${LaneRole.JUNGLE.displayName}",
                    isSelected = selectedRole == LaneRole.JUNGLE,
                    onClick = { selectedRole = LaneRole.JUNGLE },
                    color = Color(LaneRole.JUNGLE.color)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Synergy List
        if (filteredSynergies.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🔍", style = MaterialTheme.typography.displayMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.no_result_found),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(filteredSynergies.toList()) { synergy ->
                    SynergyChampionCard(
                        synergy = synergy,
                        onClick = { onChampionClick(synergy.championId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun FilterChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    color: Color = LolGold
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(
                if (isSelected) color.copy(alpha = 0.2f)
                else MaterialTheme.colorScheme.surface
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (isSelected) color else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SynergyChampionCard(
    synergy: LaneSynergy,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Champion Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = Constants.getChampionImageUrl(
                        Constants.DEFAULT_GAME_VERSION,
                        synergy.championId
                    ),
                    contentDescription = synergy.championName,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = synergy.championName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RoleBadge(synergy.role)
                        Text(
                            text = "${synergy.synergies.size} synergy",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Best Synergies Preview
            if (synergy.synergies.isNotEmpty()) {
                Text(
                    text = "En İyi Eşleşmeler",
                    style = MaterialTheme.typography.labelMedium,
                    color = LolGold,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(synergy.synergies.take(3)) { pair ->
                        SynergyPartnerChip(pair)
                    }
                }
            }
        }
    }
}

@Composable
private fun RoleBadge(role: LaneRole) {
    Box(
        modifier = Modifier
            .background(Color(role.color).copy(alpha = 0.2f), RoundedCornerShape(4.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = "${role.icon} ${role.displayName}",
            style = MaterialTheme.typography.labelSmall,
            color = Color(role.color)
        )
    }
}

@Composable
private fun SynergyPartnerChip(pair: LaneSynergyPair) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = Constants.getChampionImageUrl(
                    Constants.DEFAULT_GAME_VERSION,
                    pair.partnerChampionId
                ),
                contentDescription = pair.partnerChampionName,
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = pair.partnerChampionName,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SynergyScoreBadge(pair.synergyScore)
                    Text(
                        text = "${pair.winRate}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF4CAF50)
                    )
                }
            }
        }
    }
}

@Composable
private fun SynergyScoreBadge(score: SynergyScore) {
    Box(
        modifier = Modifier
            .background(Color(score.color).copy(alpha = 0.2f), RoundedCornerShape(4.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(
            text = score.displayName,
            style = MaterialTheme.typography.labelSmall,
            color = Color(score.color),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun GankStyleBadge(gankStyle: GankStyle) {
    val icon = when (gankStyle) {
        GankStyle.DIVE -> "🗼"
        GankStyle.CC_CHAIN -> "⛓️"
        GankStyle.BURST -> "💥"
        GankStyle.SLOW_PUSH -> "🌊"
        GankStyle.COUNTER_GANK -> "🔄"
        GankStyle.FLANK -> "🔀"
        GankStyle.LEVEL_2_CHEESE -> "2️⃣"
        GankStyle.INVADE -> "🏴"
    }
    Box(
        modifier = Modifier
            .background(
                MaterialTheme.colorScheme.primaryContainer,
                RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = "$icon ${gankStyle.displayName}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Composable
private fun PowerSpikeBadge(powerSpike: PowerSpike) {
    val icon = when (powerSpike) {
        PowerSpike.EARLY -> "⏰"
        PowerSpike.MID -> "⏱️"
        PowerSpike.LATE -> "🕐"
        PowerSpike.LEVEL_2 -> "2️⃣"
        PowerSpike.LEVEL_6 -> "6️⃣"
        PowerSpike.FIRST_ITEM -> "🎁"
    }
    Box(
        modifier = Modifier
            .background(
                MaterialTheme.colorScheme.secondaryContainer,
                RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = "$icon ${powerSpike.displayName}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}
