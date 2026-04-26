package com.myproject.summonerstoolkit.presentation.ui.screens.probuilds

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.domain.model.ProBuild
import com.myproject.summonerstoolkit.presentation.viewmodel.ProBuildsViewModel
import com.myproject.summonerstoolkit.presentation.viewmodel.SubscriptionViewModel

private val ROLES = listOf("TOP", "JUNGLE", "MID", "ADC", "SUPPORT")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProBuildsScreen(
    onBack: () -> Unit,
    onUpgradeClicked: () -> Unit,
    viewModel: ProBuildsViewModel = hiltViewModel(),
    subscriptionViewModel: SubscriptionViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val isPremium by subscriptionViewModel.isPremium.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(stringResource(R.string.pro_builds_title))
                        if (state.gamePatch.isNotBlank()) {
                            Text(
                                "Patch ${state.gamePatch}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.load(forceRefresh = true) }) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        when {
            !isPremium -> PremiumLockedView(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                onUpgrade = onUpgradeClicked
            )
            state.isLoading -> Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }
            state.builds.isEmpty() -> Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) { Text(stringResource(R.string.pro_builds_empty)) }
            else -> Column(modifier = Modifier.padding(padding)) {
                RoleFilterRow(
                    selected = state.roleFilter,
                    onSelect = viewModel::setRoleFilter
                )
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.filtered, key = { it.player + it.championId + (it.playedAt ?: "") }) { build ->
                        ProBuildCard(build)
                    }
                }
            }
        }
    }
}

@Composable
private fun RoleFilterRow(selected: String?, onSelect: (String?) -> Unit) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            FilterChip(
                selected = selected == null,
                onClick = { onSelect(null) },
                label = { Text("Tümü") }
            )
        }
        items(ROLES) { role ->
            FilterChip(
                selected = selected == role,
                onClick = { onSelect(if (selected == role) null else role) },
                label = { Text(role) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}

@Composable
private fun ProBuildCard(build: ProBuild) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (build.isWin) Color(0xFF0F2A1F) else Color(0xFF2A0F0F)
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = build.championName,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "${build.player} • ${build.team} • ${build.region}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = if (build.isWin) "WIN" else "LOSS",
                        color = if (build.isWin) Color(0xFF4ADE80) else Color(0xFFF87171),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "KDA ${build.kda}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            if (build.itemIds.isNotEmpty()) {
                Text(
                    "İtemler: ${build.itemIds.joinToString(" → ")}",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            if (build.runeKeystone.isNotBlank() && build.runeKeystone != "—") {
                Text(
                    "Rünler: ${build.runeKeystone} (${build.runePrimary} / ${build.runeSecondary})",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            if (build.summonerSpells.isNotEmpty()) {
                Text(
                    "Spelller: ${build.summonerSpells.joinToString(" + ")}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            if (build.skillOrder.isNotBlank()) {
                Text(
                    "Skill: ${build.skillOrder}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun PremiumLockedView(modifier: Modifier, onUpgrade: () -> Unit) {
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.pro_builds_premium_locked),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = stringResource(R.string.pro_builds_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 8.dp)
        )
        androidx.compose.material3.Button(
            onClick = onUpgrade,
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text("Premium'a Yükselt")
        }
    }
}
