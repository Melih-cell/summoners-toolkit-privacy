package com.myproject.summonerstoolkit.presentation.ui.screens.champions

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import com.myproject.summonerstoolkit.R
import coil.compose.AsyncImage
import com.myproject.summonerstoolkit.data.local.ChampionDataProvider
import com.myproject.summonerstoolkit.domain.model.BotLaneRole
import com.myproject.summonerstoolkit.domain.model.BotLaneSynergy
import com.myproject.summonerstoolkit.domain.model.ChampionBuild
import com.myproject.summonerstoolkit.domain.model.ChampionCombo
import com.myproject.summonerstoolkit.domain.model.ChampionDetail
import com.myproject.summonerstoolkit.domain.model.ChampionInfo
import com.myproject.summonerstoolkit.domain.model.Combo
import com.myproject.summonerstoolkit.domain.model.ComboDamage
import com.myproject.summonerstoolkit.domain.model.CounterInfo
import com.myproject.summonerstoolkit.domain.model.CounterPick
import com.myproject.summonerstoolkit.domain.model.Difficulty
import com.myproject.summonerstoolkit.domain.model.PlayStyle
import com.myproject.summonerstoolkit.domain.model.PowerSpike
import com.myproject.summonerstoolkit.domain.model.Skin
import com.myproject.summonerstoolkit.domain.model.SkinTier
import com.myproject.summonerstoolkit.domain.model.SynergyPair
import com.myproject.summonerstoolkit.domain.model.SynergyScore
import com.myproject.summonerstoolkit.presentation.ui.components.ErrorView
import com.myproject.summonerstoolkit.presentation.ui.components.LoadingIndicator
import com.myproject.summonerstoolkit.presentation.viewmodel.ChampionDetailState
import com.myproject.summonerstoolkit.presentation.viewmodel.ChampionsViewModel
import com.myproject.summonerstoolkit.ui.theme.LolGold
import com.myproject.summonerstoolkit.util.Constants
import com.myproject.summonerstoolkit.util.removeHtmlTags

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChampionDetailScreen(
    championId: String,
    onBackClick: () -> Unit,
    viewModel: ChampionsViewModel = hiltViewModel()
) {
    val detailState by viewModel.championDetailState.collectAsState()
    val isFavorite by viewModel.isFavorite(championId).collectAsState(initial = false)

    LaunchedEffect(championId) {
        viewModel.loadChampionDetail(championId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    when (val state = detailState) {
                        is ChampionDetailState.Success -> Text(state.champion.name)
                        else -> Text(stringResource(R.string.loading))
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.btn_back)
                        )
                    }
                },
                actions = {
                    if (detailState is ChampionDetailState.Success) {
                        val champion = (detailState as ChampionDetailState.Success).champion
                        IconButton(onClick = { viewModel.toggleFavorite(champion) }) {
                            Icon(
                                imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                contentDescription = if (isFavorite) stringResource(R.string.remove_from_favorites) else stringResource(R.string.add_to_favorites),
                                tint = if (isFavorite) Color(0xFFE84057) else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { paddingValues ->
        when (val state = detailState) {
            is ChampionDetailState.Loading -> {
                LoadingIndicator(modifier = Modifier.padding(paddingValues))
            }
            is ChampionDetailState.Success -> {
                ChampionDetailContent(
                    champion = state.champion,
                    modifier = Modifier.padding(paddingValues)
                )
            }
            is ChampionDetailState.Error -> {
                ErrorView(
                    message = state.message,
                    onRetry = { viewModel.loadChampionDetail(championId) },
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }
}

@Composable
private fun ChampionDetailContent(
    champion: ChampionDetail,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        stringResource(R.string.tab_general),
        stringResource(R.string.tab_build),
        stringResource(R.string.tab_counter),
        stringResource(R.string.tab_combo),
        stringResource(R.string.tab_synergy),
        stringResource(R.string.tab_skins)
    )

    val build = ChampionDataProvider.getChampionBuild(champion.id)
    val counters = ChampionDataProvider.getCounterInfo(champion.id)
    val combos = ChampionDataProvider.getChampionCombos(champion.id)
    val synergy = ChampionDataProvider.getBotLaneSynergy(champion.id)

    Column(modifier = modifier.fillMaxSize()) {
        // Header Image
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            AsyncImage(
                model = champion.splashUrl,
                contentDescription = champion.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                MaterialTheme.colorScheme.background
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                Text(
                    text = champion.name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = LolGold,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = champion.title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Tabs - ScrollableTabRow for better fit
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            edgePadding = 8.dp,
            divider = {}
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    modifier = Modifier.padding(horizontal = 4.dp),
                    text = {
                        Box(
                            modifier = Modifier
                                .background(
                                    if (selectedTab == index) LolGold.copy(alpha = 0.2f)
                                    else Color.Transparent,
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selectedTab == index) LolGold
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                )
            }
        }

        // Tab Content
        when (selectedTab) {
            0 -> GeneralTab(champion = champion)
            1 -> BuildTab(build = build, champion = champion)
            2 -> CounterTab(counters = counters)
            3 -> ComboTab(combos = combos)
            4 -> SynergyTab(synergy = synergy)
            5 -> SkinsTab(skins = champion.skins, championName = champion.name)
        }
    }
}

@Composable
private fun GeneralTab(champion: ChampionDetail) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { ChampionInfoSection(info = champion.info) }

        // Detaylı İstatistikler
        item { DetailedStatsSection(champion = champion) }

        item {
            Text(
                text = stringResource(R.string.section_lore),
                style = MaterialTheme.typography.titleMedium,
                color = LolGold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = champion.lore,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        item {
            Text(
                text = stringResource(R.string.section_abilities),
                style = MaterialTheme.typography.titleMedium,
                color = LolGold
            )
        }

        item {
            AbilityCard(
                name = champion.passive.name,
                description = champion.passive.description.removeHtmlTags(),
                imageUrl = champion.passive.imageUrl
            )
        }

        items(champion.spells) { spell ->
            AbilityCard(
                name = spell.name,
                description = spell.description.removeHtmlTags(),
                imageUrl = spell.imageUrl,
                cooldown = spell.cooldown,
                cost = spell.cost
            )
        }

        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun BuildTab(build: ChampionBuild?, champion: ChampionDetail) {
    if (build == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(R.string.no_build_info),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Win Rate Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    StatColumn("Win Rate", "${build.winRate}%", Color(0xFF4CAF50))
                    StatColumn("Pick Rate", "${build.pickRate}%", LolGold)
                    StatColumn("Zorluk", build.difficulty.displayName, Color(0xFFE84057))
                }
            }
        }

        // Skill Order
        item {
            SectionTitle("Skill Sırası")
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = build.skillOrder.priority,
                        style = MaterialTheme.typography.headlineSmall,
                        color = LolGold,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "İlk 3 Level: ${build.skillOrder.firstThreeLevels.joinToString(" > ") { it.displayName }}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Summoner Spells
        item {
            SectionTitle("Büyücü Büyüleri")
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SpellChip(build.summonerSpells.spell1)
                SpellChip(build.summonerSpells.spell2)
            }
        }

        // Core Items
        item {
            SectionTitle("Core Items")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(build.coreItems) { itemId ->
                    ItemIcon(itemId = itemId)
                }
            }
        }

        // Runes
        item {
            SectionTitle("Rünler")
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Ana: ${build.primaryRune}",
                        style = MaterialTheme.typography.titleSmall,
                        color = LolGold
                    )
                    Text(
                        text = "Yan: ${build.secondaryRune}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Tips
        item {
            SectionTitle("İpuçları")
            build.tips.forEach { tip ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(LolGold)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = tip,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun CounterTab(counters: CounterInfo?) {
    val noCounterInfo = stringResource(R.string.no_counter_info)
    val strongMatchups = stringResource(R.string.strong_matchups)
    val weakMatchups = stringResource(R.string.weak_matchups)
    val evenMatchups = stringResource(R.string.even_matchups)

    if (counters == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = noCounterInfo,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Strong Against
        item {
            SectionTitle(strongMatchups, Color(0xFF4CAF50))
        }
        items(counters.strongAgainst) { counter ->
            CounterCard(counter = counter, isStrong = true)
        }

        // Weak Against
        item {
            SectionTitle(weakMatchups, Color(0xFFE84057))
        }
        items(counters.weakAgainst) { counter ->
            CounterCard(counter = counter, isStrong = false)
        }

        // Even Matchups
        if (counters.evenMatchups.isNotEmpty()) {
            item {
                SectionTitle(evenMatchups, Color(0xFFFFEB3B))
            }
            items(counters.evenMatchups) { counter ->
                CounterCard(counter = counter, isStrong = null)
            }
        }

        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun ComboTab(combos: ChampionCombo?) {
    val noComboInfo = stringResource(R.string.no_combo_info)

    if (combos == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = noComboInfo,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(combos.combos) { combo ->
            ComboCard(combo = combo)
        }
        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun SynergyTab(synergy: BotLaneSynergy?) {
    val noSynergyInfo = stringResource(R.string.no_synergy_info)
    val synergyAdcSupportOnly = stringResource(R.string.synergy_adc_support_only)

    if (synergy == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(32.dp)
            ) {
                Text(
                    text = "🤝",
                    style = MaterialTheme.typography.displayMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = noSynergyInfo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = synergyAdcSupportOnly,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(
                                when (synergy.role) {
                                    BotLaneRole.ADC -> Color(0xFFE84057)
                                    BotLaneRole.SUPPORT -> Color(0xFF0AC8B9)
                                },
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (synergy.role == BotLaneRole.ADC) "⚔️" else "🛡️",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = synergy.championName,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = synergy.role.displayName,
                            style = MaterialTheme.typography.bodyMedium,
                            color = when (synergy.role) {
                                BotLaneRole.ADC -> Color(0xFFE84057)
                                BotLaneRole.SUPPORT -> Color(0xFF0AC8B9)
                            }
                        )
                    }
                }
            }
        }

        // Strong Synergies
        if (synergy.synergies.isNotEmpty()) {
            item {
                SectionTitle("En İyi Eşleşmeler", Color(0xFF4CAF50))
            }
            items(synergy.synergies) { pair ->
                SynergyCard(synergy = pair, isStrong = true)
            }
        }

        // Weak Pairings
        if (synergy.weakPairings.isNotEmpty()) {
            item {
                SectionTitle("Zayıf Eşleşmeler", Color(0xFFE84057))
            }
            items(synergy.weakPairings) { pair ->
                SynergyCard(synergy = pair, isStrong = false)
            }
        }

        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun SynergyCard(synergy: SynergyPair, isStrong: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AsyncImage(
                        model = Constants.getChampionImageUrl(
                            Constants.DEFAULT_GAME_VERSION,
                            synergy.partnerChampionId
                        ),
                        contentDescription = synergy.partnerChampionName,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = synergy.partnerChampionName,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            SynergyScoreBadge(synergy.synergyScore)
                            Text(
                                text = "${synergy.winRate}%",
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isStrong) Color(0xFF4CAF50) else Color(0xFFE84057),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Description
            Text(
                text = synergy.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Play Style & Power Spike
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PlayStyleBadge(synergy.playStyle)
                PowerSpikeBadge(synergy.powerSpike)
            }

            // Combo (if exists)
            if (synergy.combo != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = LolGold.copy(alpha = 0.1f)
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "⚡",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = synergy.combo,
                            style = MaterialTheme.typography.bodySmall,
                            color = LolGold,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Tips
            if (synergy.tips.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                synergy.tips.forEach { tip ->
                    Row(
                        modifier = Modifier.padding(vertical = 2.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 6.dp)
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = tip,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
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
        PlayStyle.AGGRESSIVE -> "🔥"
        PlayStyle.POKE -> "🎯"
        PlayStyle.ALL_IN -> "💥"
        PlayStyle.SUSTAIN -> "💚"
        PlayStyle.SCALING -> "📈"
        PlayStyle.PICK -> "🎣"
        PlayStyle.PROTECT -> "🛡️"
        PlayStyle.ENGAGE -> "⚔️"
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
            text = "$icon ${playStyle.displayName}",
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

// Helper Composables
@Composable
private fun SectionTitle(title: String, color: Color = LolGold) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = color,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
private fun StatColumn(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = color,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SpellChip(spellName: String) {
    Box(
        modifier = Modifier
            .background(LolGold.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = spellName,
            style = MaterialTheme.typography.bodyMedium,
            color = LolGold
        )
    }
}

@Composable
private fun ItemIcon(itemId: String) {
    AsyncImage(
        model = Constants.getItemImageUrl(Constants.DEFAULT_GAME_VERSION, itemId),
        contentDescription = null,
        modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(8.dp)),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun CounterCard(counter: CounterPick, isStrong: Boolean?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = Constants.getChampionImageUrl(Constants.DEFAULT_GAME_VERSION, counter.championId),
                contentDescription = counter.championName,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = counter.championName,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (counter.tips.isNotEmpty()) {
                    Text(
                        text = counter.tips.first(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${counter.winRate}%",
                    style = MaterialTheme.typography.titleSmall,
                    color = when (isStrong) {
                        true -> Color(0xFF4CAF50)
                        false -> Color(0xFFE84057)
                        null -> Color(0xFFFFEB3B)
                    }
                )
                Text(
                    text = counter.difficulty.displayName,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ComboCard(combo: Combo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = combo.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = LolGold
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DifficultyBadge(combo.difficulty)
                    DamageBadge(combo.damage)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = combo.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Combo Sequence
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                combo.sequence.forEachIndexed { index, key ->
                    Box(
                        modifier = Modifier
                            .background(
                                when (key) {
                                    "Q" -> Color(0xFF2196F3)
                                    "W" -> Color(0xFF4CAF50)
                                    "E" -> Color(0xFFFF9800)
                                    "R" -> Color(0xFFE84057)
                                    "Flash" -> Color(0xFFFFEB3B)
                                    "AA" -> Color(0xFF9E9E9E)
                                    else -> MaterialTheme.colorScheme.primary
                                },
                                RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = key,
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (index < combo.sequence.size - 1) {
                        Text(
                            text = "→",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "💡 ${combo.tips}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DifficultyBadge(difficulty: Difficulty) {
    val color = when (difficulty) {
        Difficulty.EASY -> Color(0xFF4CAF50)
        Difficulty.MEDIUM -> Color(0xFFFF9800)
        Difficulty.HARD -> Color(0xFFE84057)
    }
    Box(
        modifier = Modifier
            .background(color.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = difficulty.displayName,
            style = MaterialTheme.typography.labelSmall,
            color = color
        )
    }
}

@Composable
private fun DamageBadge(damage: ComboDamage) {
    val color = when (damage) {
        ComboDamage.LOW -> Color(0xFF4CAF50)
        ComboDamage.MEDIUM -> Color(0xFFFF9800)
        ComboDamage.HIGH -> Color(0xFFE84057)
        ComboDamage.BURST -> Color(0xFF9C27B0)
        ComboDamage.EXECUTE -> Color(0xFFE84057)
    }
    Box(
        modifier = Modifier
            .background(color.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = damage.displayName,
            style = MaterialTheme.typography.labelSmall,
            color = color
        )
    }
}

@Composable
private fun ChampionInfoSection(info: ChampionInfo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Şampiyon İstatistikleri",
                style = MaterialTheme.typography.titleMedium,
                color = LolGold
            )
            Spacer(modifier = Modifier.height(12.dp))
            StatBar(label = "Saldırı", value = info.attack, color = Color(0xFFE84057))
            StatBar(label = "Savunma", value = info.defense, color = Color(0xFF0AC8B9))
            StatBar(label = "Büyü", value = info.magic, color = Color(0xFF5B5BD5))
            StatBar(label = "Zorluk", value = info.difficulty, color = Color(0xFFF0B232))
        }
    }
}

@Composable
private fun DetailedStatsSection(champion: ChampionDetail) {
    val stats = champion.stats

    // Memoize level 18 calculations to prevent unnecessary recomposition
    val level18Stats = remember(stats) {
        Level18Stats(
            hp = (stats.hp + (stats.hpPerLevel * 17)).toInt(),
            ad = (stats.attackDamage + (stats.attackDamagePerLevel * 17)).toInt(),
            armor = (stats.armor + (stats.armorPerLevel * 17)).toInt(),
            mr = (stats.spellBlock + (stats.spellBlockPerLevel * 17)).toInt(),
            attackSpeed = stats.attackSpeed * (1 + (stats.attackSpeedPerLevel * 17 / 100)),
            attackRange = stats.attackRange.toInt()
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Detaylı İstatistikler",
                style = MaterialTheme.typography.titleMedium,
                color = LolGold,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Temel değerler + (Level başına artış)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Combat Stats Section
            Text(
                text = "⚔️ Savaş",
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFFE84057),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DetailedStatItem(
                    icon = "🗡️",
                    label = "Saldırı Gücü",
                    value = stats.attackDamage.toInt().toString(),
                    perLevel = "+${String.format("%.1f", stats.attackDamagePerLevel)}",
                    modifier = Modifier.weight(1f)
                )
                DetailedStatItem(
                    icon = "⚡",
                    label = "Saldırı Hızı",
                    value = String.format("%.3f", stats.attackSpeed),
                    perLevel = "+${String.format("%.1f", stats.attackSpeedPerLevel)}%",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DetailedStatItem(
                    icon = "🎯",
                    label = "Menzil",
                    value = stats.attackRange.toInt().toString(),
                    perLevel = if (stats.attackRange <= 200) "Yakın" else "Uzak",
                    isPerLevelFixed = true,
                    modifier = Modifier.weight(1f)
                )
                DetailedStatItem(
                    icon = "👟",
                    label = "Hareket Hızı",
                    value = stats.moveSpeed.toInt().toString(),
                    perLevel = "",
                    isPerLevelFixed = true,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Health Stats Section
            Text(
                text = "❤️ Sağlık",
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFF4CAF50),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DetailedStatItem(
                    icon = "💚",
                    label = "Can",
                    value = stats.hp.toInt().toString(),
                    perLevel = "+${stats.hpPerLevel.toInt()}",
                    modifier = Modifier.weight(1f)
                )
                DetailedStatItem(
                    icon = "💗",
                    label = "Can Yenileme",
                    value = String.format("%.1f", stats.hpRegen),
                    perLevel = "+${String.format("%.2f", stats.hpRegenPerLevel)}",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DetailedStatItem(
                    icon = "🔷",
                    label = champion.partype.ifEmpty { "Mana" },
                    value = stats.mp.toInt().toString(),
                    perLevel = "+${stats.mpPerLevel.toInt()}",
                    modifier = Modifier.weight(1f)
                )
                DetailedStatItem(
                    icon = "🔹",
                    label = "${champion.partype.ifEmpty { "Mana" }} Yenileme",
                    value = String.format("%.1f", stats.mpRegen),
                    perLevel = "+${String.format("%.2f", stats.mpRegenPerLevel)}",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Defense Stats Section
            Text(
                text = "🛡️ Savunma",
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFF0AC8B9),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DetailedStatItem(
                    icon = "🔰",
                    label = "Zırh",
                    value = stats.armor.toInt().toString(),
                    perLevel = "+${String.format("%.1f", stats.armorPerLevel)}",
                    modifier = Modifier.weight(1f)
                )
                DetailedStatItem(
                    icon = "✨",
                    label = "Büyü Direnci",
                    value = stats.spellBlock.toInt().toString(),
                    perLevel = "+${String.format("%.2f", stats.spellBlockPerLevel)}",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Level 18 Stats
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = LolGold.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "📊 Level 18 İstatistikleri",
                        style = MaterialTheme.typography.labelLarge,
                        color = LolGold,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Level18Stat("Can", level18Stats.hp.toString(), Color(0xFF4CAF50))
                        Level18Stat("Saldırı", level18Stats.ad.toString(), Color(0xFFE84057))
                        Level18Stat("SH", String.format("%.2f", level18Stats.attackSpeed), Color(0xFFFF9800))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Level18Stat("Zırh", level18Stats.armor.toString(), Color(0xFF0AC8B9))
                        Level18Stat("Büyü D.", level18Stats.mr.toString(), Color(0xFF9C27B0))
                        Level18Stat("Menzil", level18Stats.attackRange.toString(), Color(0xFF607D8B))
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailedStatItem(
    icon: String,
    label: String,
    value: String,
    perLevel: String,
    isPerLevelFixed: Boolean = false,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = icon,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            if (perLevel.isNotEmpty()) {
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = if (isPerLevelFixed) perLevel else "($perLevel)",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isPerLevelFixed) MaterialTheme.colorScheme.onSurfaceVariant
                    else Color(0xFF4CAF50)
                )
            }
        }
    }
}

@Composable
private fun Level18Stat(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = color,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun StatBar(label: String, value: Int, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.width(80.dp)
        )
        LinearProgressIndicator(
            progress = { value / 10f },
            modifier = Modifier
                .weight(1f)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.width(30.dp),
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun AbilityCard(
    name: String,
    description: String,
    imageUrl: String,
    cooldown: String? = null,
    cost: String? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = name,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleSmall,
                    color = LolGold
                )
                if (cooldown != null || cost != null) {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        cooldown?.let {
                            Text(
                                text = "CD: ${it}s",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        cost?.let {
                            Text(
                                text = "Maliyet: $it",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun SkinsTab(skins: List<Skin>, championName: String) {
    var selectedSkin by remember { mutableStateOf<Skin?>(null) }

    // Fullscreen Skin Dialog
    selectedSkin?.let { skin ->
        FullscreenSkinDialog(
            skin = skin,
            onDismiss = { selectedSkin = null }
        )
    }

    // Calculate totals
    val totalRpValue = skins.sumOf { it.rpPrice }
    val tierCounts = skins.groupBy { it.skinTier }.mapValues { it.value.size }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "${skins.size} Skin Mevcut",
                style = MaterialTheme.typography.titleMedium,
                color = LolGold,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Tam ekran görüntülemek için tıklayın",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Skin Tier Summary Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Koleksiyon Özeti",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Tier breakdown
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        tierCounts.filterKeys { it != SkinTier.DEFAULT }.forEach { (tier, count) ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = count.toString(),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color(tier.color),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = tier.displayName,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Total RP Value
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Color(0xFF00D4FF).copy(alpha = 0.1f),
                                RoundedCornerShape(8.dp)
                            )
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "💎",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Toplam Değer: ",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "$totalRpValue RP",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF00D4FF),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        items(skins) { skin ->
            SkinCard(
                skin = skin,
                championName = championName,
                onClick = { selectedSkin = skin }
            )
        }

        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun SkinCard(
    skin: Skin,
    championName: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column {
            // Splash Art
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                AsyncImage(
                    model = skin.splashUrl,
                    contentDescription = skin.name,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                    contentScale = ContentScale.Crop
                )

                // Gradient overlay
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.7f)
                                ),
                                startY = 100f
                            )
                        )
                )

                // Skin name and price on image
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = skin.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Tier Badge
                        SkinTierBadge(tier = skin.skinTier)

                        // RP Price
                        if (skin.rpPrice > 0) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "💎",
                                    style = MaterialTheme.typography.labelSmall
                                )
                                Text(
                                    text = "${skin.rpPrice} RP",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(0xFF00D4FF),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        } else if (skin.skinTier == SkinTier.MYTHIC) {
                            Text(
                                text = "Mythic Essence",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(skin.skinTier.color)
                            )
                        } else if (skin.skinTier == SkinTier.DEFAULT) {
                            Text(
                                text = "Ücretsiz",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF4CAF50)
                            )
                        }
                    }
                }

                // Tap hint icon
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .background(
                            Color.Black.copy(alpha = 0.5f),
                            CircleShape
                        )
                        .padding(8.dp)
                ) {
                    Text(
                        text = "🔍",
                        style = MaterialTheme.typography.labelMedium
                    )
                }

                // Top right badges (Chroma)
                Column(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    // Chroma badge
                    if (skin.chromas) {
                        Box(
                            modifier = Modifier
                                .background(
                                    LolGold,
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "Chroma",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Black,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SkinTierBadge(tier: SkinTier) {
    val tierColor = Color(tier.color)
    Box(
        modifier = Modifier
            .background(
                tierColor.copy(alpha = 0.3f),
                RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = tier.displayName,
            style = MaterialTheme.typography.labelSmall,
            color = tierColor,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun FullscreenSkinDialog(
    skin: Skin,
    onDismiss: () -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnClickOutside = true
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            // Zoomable and Pannable Image
            AsyncImage(
                model = skin.splashUrl,
                contentDescription = skin.name,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offsetX,
                        translationY = offsetY
                    )
                    .pointerInput(Unit) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            scale = (scale * zoom).coerceIn(1f, 4f)
                            if (scale > 1f) {
                                offsetX += pan.x
                                offsetY += pan.y
                            } else {
                                offsetX = 0f
                                offsetY = 0f
                            }
                        }
                    },
                contentScale = ContentScale.Fit
            )

            // Top Bar with Close Button and Skin Name
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.7f),
                                Color.Transparent
                            )
                        )
                    )
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = skin.name,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // Tier Badge
                            SkinTierBadge(tier = skin.skinTier)

                            // RP Price
                            if (skin.rpPrice > 0) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "💎",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                    Text(
                                        text = "${skin.rpPrice} RP",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = Color(0xFF00D4FF),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            } else if (skin.skinTier == SkinTier.MYTHIC) {
                                Text(
                                    text = "✨ Mythic Essence",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(skin.skinTier.color)
                                )
                            } else if (skin.skinTier == SkinTier.DEFAULT) {
                                Text(
                                    text = "✓ Ücretsiz",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(0xFF4CAF50)
                                )
                            }

                            // Chroma indicator
                            if (skin.chromas) {
                                Text(
                                    text = "🎨 Chroma",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = LolGold
                                )
                            }
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White.copy(alpha = 0.2f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Kapat",
                            tint = Color.White
                        )
                    }
                }
            }

            // Bottom Hint
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(24.dp)
                    .background(
                        Color.Black.copy(alpha = 0.5f),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "Yakınlaştırmak için iki parmakla sıkıştırın",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White
                )
            }
        }
    }
}

// Data class for memoized level 18 stats
private data class Level18Stats(
    val hp: Int,
    val ad: Int,
    val armor: Int,
    val mr: Int,
    val attackSpeed: Double,
    val attackRange: Int
)
