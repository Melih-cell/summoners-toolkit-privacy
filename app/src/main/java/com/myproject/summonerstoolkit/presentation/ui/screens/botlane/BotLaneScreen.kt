package com.myproject.summonerstoolkit.presentation.ui.screens.botlane

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.myproject.summonerstoolkit.domain.model.BotLaneRole
import com.myproject.summonerstoolkit.domain.model.BotLaneSynergy
import com.myproject.summonerstoolkit.domain.model.PlayStyle
import com.myproject.summonerstoolkit.domain.model.PowerSpike
import com.myproject.summonerstoolkit.domain.model.SynergyPair
import com.myproject.summonerstoolkit.domain.model.SynergyScore
import com.myproject.summonerstoolkit.ui.theme.LolGold
import com.myproject.summonerstoolkit.util.Constants

@Composable
fun BotLaneScreen(
    onChampionClick: (String) -> Unit = {}
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        stringResource(R.string.tab_adcs),
        stringResource(R.string.tab_supports),
        stringResource(R.string.tab_best_duos)
    )

    val allSynergies = ChampionDataProvider.getAllBotLaneSynergies()
    val adcSynergies = allSynergies.filter { it.role == BotLaneRole.ADC }
    val supportSynergies = allSynergies.filter { it.role == BotLaneRole.SUPPORT }

    Column(modifier = Modifier.fillMaxSize()) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.bot_lane_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = LolGold,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.bot_lane_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Tabs
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            text = title,
                            color = if (selectedTab == index) LolGold
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                )
            }
        }

        // Tab Content
        when (selectedTab) {
            0 -> AdcListTab(
                synergies = adcSynergies,
                onChampionClick = onChampionClick
            )
            1 -> SupportListTab(
                synergies = supportSynergies,
                onChampionClick = onChampionClick
            )
            2 -> BestDuosTab(
                allSynergies = allSynergies,
                onChampionClick = onChampionClick
            )
        }
    }
}

@Composable
private fun AdcListTab(
    synergies: List<BotLaneSynergy>,
    onChampionClick: (String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "${synergies.size} ADC",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFFE84057),
                fontWeight = FontWeight.Bold
            )
        }

        items(synergies) { synergy ->
            ChampionSynergyCard(
                synergy = synergy,
                onChampionClick = onChampionClick
            )
        }

        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun SupportListTab(
    synergies: List<BotLaneSynergy>,
    onChampionClick: (String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "${synergies.size} Support",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF0AC8B9),
                fontWeight = FontWeight.Bold
            )
        }

        items(synergies) { synergy ->
            ChampionSynergyCard(
                synergy = synergy,
                onChampionClick = onChampionClick
            )
        }

        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun BestDuosTab(
    allSynergies: List<BotLaneSynergy>,
    onChampionClick: (String) -> Unit
) {
    // Collect all S-Tier and A-Tier synergies - only from ADCs to avoid duplicates
    // (Each ADC-Support pair would otherwise appear twice: once from ADC's list, once from Support's list)
    val bestDuos = mutableListOf<Triple<BotLaneSynergy, SynergyPair, Float>>()

    allSynergies
        .filter { it.role == BotLaneRole.ADC }
        .forEach { synergy ->
            synergy.synergies
                .filter { it.synergyScore == SynergyScore.S_TIER || it.synergyScore == SynergyScore.A_TIER }
                .forEach { pair ->
                    bestDuos.add(Triple(synergy, pair, pair.winRate))
                }
        }

    val sortedDuos = bestDuos.sortedByDescending { it.third }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "En Yuksek Win Rate Duo'lar",
                style = MaterialTheme.typography.titleMedium,
                color = LolGold,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "S-Tier ve A-Tier eslesmeleri",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(sortedDuos) { (mainChamp, partner, _) ->
            DuoCard(
                mainChampion = mainChamp,
                partner = partner,
                onChampionClick = onChampionClick
            )
        }

        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun ChampionSynergyCard(
    synergy: BotLaneSynergy,
    onChampionClick: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onChampionClick(synergy.championId) },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header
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
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = synergy.championName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = synergy.role.displayName,
                        style = MaterialTheme.typography.bodySmall,
                        color = when (synergy.role) {
                            BotLaneRole.ADC -> Color(0xFFE84057)
                            BotLaneRole.SUPPORT -> Color(0xFF0AC8B9)
                        }
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "${synergy.synergies.size}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color(0xFF4CAF50),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "iyi eslesme",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Best Partners Preview
            Text(
                text = "En Iyi Eslesmeler:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(synergy.synergies.take(4)) { partner ->
                    PartnerPreviewChip(partner = partner)
                }
            }
        }
    }
}

@Composable
private fun PartnerPreviewChip(partner: SynergyPair) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(partner.synergyScore.color).copy(alpha = 0.1f)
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
                    partner.partnerChampionId
                ),
                contentDescription = partner.partnerChampionName,
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = partner.partnerChampionName,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${partner.winRate}%",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(partner.synergyScore.color),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun DuoCard(
    mainChampion: BotLaneSynergy,
    partner: SynergyPair,
    onChampionClick: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Duo Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Champions
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Main Champion
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { onChampionClick(mainChampion.championId) }
                    ) {
                        AsyncImage(
                            model = Constants.getChampionImageUrl(
                                Constants.DEFAULT_GAME_VERSION,
                                mainChampion.championId
                            ),
                            contentDescription = mainChampion.championName,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = mainChampion.championName,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = mainChampion.role.displayName,
                            style = MaterialTheme.typography.labelSmall,
                            color = when (mainChampion.role) {
                                BotLaneRole.ADC -> Color(0xFFE84057)
                                BotLaneRole.SUPPORT -> Color(0xFF0AC8B9)
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Plus sign
                    Text(
                        text = "+",
                        style = MaterialTheme.typography.headlineMedium,
                        color = LolGold,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    // Partner
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable { onChampionClick(partner.partnerChampionId) }
                    ) {
                        AsyncImage(
                            model = Constants.getChampionImageUrl(
                                Constants.DEFAULT_GAME_VERSION,
                                partner.partnerChampionId
                            ),
                            contentDescription = partner.partnerChampionName,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = partner.partnerChampionName,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (mainChampion.role == BotLaneRole.ADC) "Support" else "ADC",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (mainChampion.role == BotLaneRole.ADC) Color(0xFF0AC8B9) else Color(0xFFE84057),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Win Rate
                Column(horizontalAlignment = Alignment.End) {
                    SynergyScoreBadge(partner.synergyScore)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${partner.winRate}%",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFF4CAF50),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Win Rate",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Description
            Text(
                text = partner.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Play Style & Power Spike
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PlayStyleBadge(partner.playStyle)
                PowerSpikeBadge(partner.powerSpike)
            }

            // Combo
            if (partner.combo != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = LolGold.copy(alpha = 0.1f)
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Combo:",
                            style = MaterialTheme.typography.labelSmall,
                            color = LolGold,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = partner.combo,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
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
            .padding(horizontal = 8.dp, vertical = 4.dp)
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
private fun PlayStyleBadge(playStyle: PlayStyle) {
    val icon = when (playStyle) {
        PlayStyle.AGGRESSIVE -> "Agresif"
        PlayStyle.POKE -> "Poke"
        PlayStyle.ALL_IN -> "All-In"
        PlayStyle.SUSTAIN -> "Sustain"
        PlayStyle.SCALING -> "Scaling"
        PlayStyle.PICK -> "Pick"
        PlayStyle.PROTECT -> "Protect"
        PlayStyle.ENGAGE -> "Engage"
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
            text = icon,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Composable
private fun PowerSpikeBadge(powerSpike: PowerSpike) {
    Box(
        modifier = Modifier
            .background(
                MaterialTheme.colorScheme.secondaryContainer,
                RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = powerSpike.displayName,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}
