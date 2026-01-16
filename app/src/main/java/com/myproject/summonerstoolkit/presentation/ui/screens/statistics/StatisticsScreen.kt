package com.myproject.summonerstoolkit.presentation.ui.screens.statistics

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.myproject.summonerstoolkit.domain.model.*
import com.myproject.summonerstoolkit.presentation.viewmodel.StatisticsViewModel
import com.myproject.summonerstoolkit.ui.theme.LolGold
import com.myproject.summonerstoolkit.ui.theme.LolBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    onChampionClick: (String) -> Unit,
    viewModel: StatisticsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Meta İstatistikleri",
                            color = LolGold,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Patch ${uiState.patchStatistics?.patch ?: ""}",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = LolBackground
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(LolBackground, Color(0xFF0A1428))
                    )
                )
        ) {
            // Patch Highlights
            uiState.patchStatistics?.let { stats ->
                PatchHighlights(stats)
            }

            // Role Filter
            RoleFilterRow(
                selectedRole = uiState.selectedRole,
                onRoleSelected = { viewModel.selectRole(it) }
            )

            // Sort Options
            SortOptionsRow(
                selectedSort = uiState.sortBy,
                onSortSelected = { viewModel.setSortBy(it) }
            )

            // Statistics List
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(uiState.filteredChampions) { index, champion ->
                    ChampionStatisticsCard(
                        rank = index + 1,
                        statistics = champion,
                        onClick = { onChampionClick(champion.championId) }
                    )
                }

                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}

@Composable
private fun PatchHighlights(stats: PatchStatistics) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E2328)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "🔥 Bu Patch'in Öne Çıkanları",
                color = LolGold,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                stats.topWinRate?.let { champion ->
                    HighlightItem(
                        title = "En Yüksek WR",
                        championName = champion.championName,
                        value = "${champion.winRate}%",
                        imageUrl = champion.imageUrl,
                        valueColor = Color(0xFF4CAF50)
                    )
                }

                stats.topPickRate?.let { champion ->
                    HighlightItem(
                        title = "En Popüler",
                        championName = champion.championName,
                        value = "${champion.pickRate}%",
                        imageUrl = champion.imageUrl,
                        valueColor = Color(0xFF2196F3)
                    )
                }

                stats.topBanRate?.let { champion ->
                    HighlightItem(
                        title = "En Çok Ban",
                        championName = champion.championName,
                        value = "${champion.banRate}%",
                        imageUrl = champion.imageUrl,
                        valueColor = Color(0xFFF44336)
                    )
                }
            }
        }
    }
}

@Composable
private fun HighlightItem(
    title: String,
    championName: String,
    value: String,
    imageUrl: String,
    valueColor: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            color = Color.Gray,
            fontSize = 10.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        AsyncImage(
            model = imageUrl,
            contentDescription = championName,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(2.dp, valueColor, CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = championName,
            color = Color.White,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = value,
            color = valueColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun RoleFilterRow(
    selectedRole: ChampionRole?,
    onRoleSelected: (ChampionRole?) -> Unit
) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            RoleChip(
                role = null,
                isSelected = selectedRole == null,
                onClick = { onRoleSelected(null) }
            )
        }

        items(ChampionRole.entries) { role ->
            RoleChip(
                role = role,
                isSelected = selectedRole == role,
                onClick = { onRoleSelected(role) }
            )
        }
    }
}

@Composable
private fun RoleChip(
    role: ChampionRole?,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (isSelected) LolGold else Color(0xFF1E2328),
        label = "bg_color"
    )

    val textColor by animateColorAsState(
        targetValue = if (isSelected) LolBackground else Color.White,
        label = "text_color"
    )

    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        color = backgroundColor,
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = role?.icon ?: "🌐",
                fontSize = 14.sp
            )
            Text(
                text = role?.displayName ?: "Tümü",
                color = textColor,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}

@Composable
private fun SortOptionsRow(
    selectedSort: SortBy,
    onSortSelected: (SortBy) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.FilterList,
            contentDescription = "Sırala",
            tint = Color.Gray,
            modifier = Modifier.size(16.dp)
        )

        SortBy.entries.forEach { sortBy ->
            SortChip(
                sortBy = sortBy,
                isSelected = selectedSort == sortBy,
                onClick = { onSortSelected(sortBy) }
            )
        }
    }
}

@Composable
private fun SortChip(
    sortBy: SortBy,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        color = if (isSelected) LolGold.copy(alpha = 0.2f) else Color.Transparent,
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = sortBy.displayName,
            color = if (isSelected) LolGold else Color.Gray,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun ChampionStatisticsCard(
    rank: Int,
    statistics: ChampionStatistics,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E2328)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Rank
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        when (rank) {
                            1 -> Color(0xFFFFD700)
                            2 -> Color(0xFFC0C0C0)
                            3 -> Color(0xFFCD7F32)
                            else -> Color(0xFF3C3C41)
                        },
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = rank.toString(),
                    color = if (rank <= 3) Color.Black else Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Champion Image
            Box {
                AsyncImage(
                    model = statistics.imageUrl,
                    contentDescription = statistics.championName,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color(statistics.tier.color), CircleShape),
                    contentScale = ContentScale.Crop
                )

                // Role badge
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(18.dp)
                        .background(LolBackground, CircleShape)
                        .border(1.dp, Color(0xFF3C3C41), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = statistics.role.icon,
                        fontSize = 10.sp
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Champion Info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = statistics.championName,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )

                    TierBadge(tier = statistics.tier)

                    Text(
                        text = statistics.trend.icon,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatItem(
                        label = "WR",
                        value = "${statistics.winRate}%",
                        color = getWinRateColor(statistics.winRate)
                    )
                    StatItem(
                        label = "Pick",
                        value = "${statistics.pickRate}%",
                        color = Color(0xFF2196F3)
                    )
                    StatItem(
                        label = "Ban",
                        value = "${statistics.banRate}%",
                        color = Color(0xFFF44336)
                    )
                }
            }

            // KDA
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = String.format("%.1f", statistics.kda),
                    color = getKdaColor(statistics.kda),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = "KDA",
                    color = Color.Gray,
                    fontSize = 10.sp
                )
            }
        }
    }
}

@Composable
private fun TierBadge(tier: StatsTier) {
    Surface(
        color = Color(tier.color).copy(alpha = 0.2f),
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = tier.displayName,
            color = Color(tier.color),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun StatItem(
    label: String,
    value: String,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = label,
            color = Color.Gray,
            fontSize = 10.sp
        )
        Text(
            text = value,
            color = color,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
        )
    }
}

private fun getWinRateColor(winRate: Float): Color {
    return when {
        winRate >= 53 -> Color(0xFF4CAF50)
        winRate >= 51 -> Color(0xFF8BC34A)
        winRate >= 49 -> Color(0xFFFF9800)
        else -> Color(0xFFF44336)
    }
}

private fun getKdaColor(kda: Float): Color {
    return when {
        kda >= 3.0 -> Color(0xFF4CAF50)
        kda >= 2.5 -> Color(0xFF8BC34A)
        kda >= 2.0 -> Color(0xFFFF9800)
        else -> Color(0xFFF44336)
    }
}

enum class SortBy(val displayName: String) {
    TIER("Tier"),
    WIN_RATE("Win Rate"),
    PICK_RATE("Pick Rate"),
    BAN_RATE("Ban Rate")
}
