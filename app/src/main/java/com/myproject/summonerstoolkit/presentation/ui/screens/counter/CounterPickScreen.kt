package com.myproject.summonerstoolkit.presentation.ui.screens.counter

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.myproject.summonerstoolkit.domain.model.CounterChampion
import com.myproject.summonerstoolkit.domain.model.CounterDifficulty
import com.myproject.summonerstoolkit.domain.model.SynergyChampion
import com.myproject.summonerstoolkit.presentation.ui.components.LoadingIndicator
import com.myproject.summonerstoolkit.presentation.viewmodel.CounterViewModel
import com.myproject.summonerstoolkit.ui.theme.LolGold
import com.myproject.summonerstoolkit.ui.theme.LolBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterPickScreen(
    championId: String,
    championName: String,
    onBackClick: () -> Unit,
    onChampionClick: (String) -> Unit,
    viewModel: CounterViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(championId) {
        viewModel.loadCounterData(championId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "$championName - Counter Pick",
                        color = LolGold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Geri",
                            tint = LolGold
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = LolBackground
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(LolBackground, Color(0xFF0A1428))
                    )
                )
        ) {
            when {
                uiState.isLoading -> {
                    LoadingIndicator()
                }
                uiState.error != null -> {
                    ErrorContent(
                        message = uiState.error!!,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                uiState.counterData != null -> {
                    val counterData = uiState.counterData!!

                    Column(modifier = Modifier.fillMaxSize()) {
                        // Tab Row
                        TabRow(
                            selectedTabIndex = uiState.selectedTab,
                            containerColor = Color(0xFF1E2328),
                            contentColor = LolGold,
                            indicator = { tabPositions ->
                                if (uiState.selectedTab < tabPositions.size) {
                                    TabRowDefaults.SecondaryIndicator(
                                        modifier = Modifier.tabIndicatorOffset(tabPositions[uiState.selectedTab]),
                                        color = LolGold
                                    )
                                }
                            }
                        ) {
                            TabItem(
                                selected = uiState.selectedTab == 0,
                                onClick = { viewModel.selectTab(0) },
                                icon = Icons.Default.Shield,
                                title = "Counter",
                                count = counterData.counters.size
                            )
                            TabItem(
                                selected = uiState.selectedTab == 1,
                                onClick = { viewModel.selectTab(1) },
                                icon = Icons.Default.Star,
                                title = "Güçlü",
                                count = counterData.strongAgainst.size
                            )
                            TabItem(
                                selected = uiState.selectedTab == 2,
                                onClick = { viewModel.selectTab(2) },
                                icon = Icons.Default.Groups,
                                title = "Sinerji",
                                count = counterData.synergies.size
                            )
                        }

                        // Content
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            when (uiState.selectedTab) {
                                0 -> {
                                    item {
                                        SectionHeader(
                                            title = "Bu şampiyonlar ${championName}'a karşı güçlü",
                                            subtitle = "Dikkatli oyna!"
                                        )
                                    }
                                    items(counterData.counters) { counter ->
                                        CounterPickCard(
                                            counterPick = counter,
                                            isCounter = true,
                                            onClick = { onChampionClick(counter.championId) }
                                        )
                                    }
                                }
                                1 -> {
                                    item {
                                        SectionHeader(
                                            title = "${championName} bu şampiyonlara karşı güçlü",
                                            subtitle = "Avantajını kullan!"
                                        )
                                    }
                                    items(counterData.strongAgainst) { strong ->
                                        CounterPickCard(
                                            counterPick = strong,
                                            isCounter = false,
                                            onClick = { onChampionClick(strong.championId) }
                                        )
                                    }
                                }
                                2 -> {
                                    item {
                                        SectionHeader(
                                            title = "${championName} ile iyi giden şampiyonlar",
                                            subtitle = "Takım arkadaşlarına öner!"
                                        )
                                    }
                                    items(counterData.synergies) { synergy ->
                                        SynergyPickCard(
                                            synergyPick = synergy,
                                            onClick = { onChampionClick(synergy.championId) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: ImageVector,
    title: String,
    count: Int
) {
    Tab(
        selected = selected,
        onClick = onClick,
        text = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Text(title)
                Badge(
                    containerColor = if (selected) LolGold else Color.Gray
                ) {
                    Text(
                        text = count.toString(),
                        color = if (selected) LolBackground else Color.White,
                        fontSize = 10.sp
                    )
                }
            }
        },
        selectedContentColor = LolGold,
        unselectedContentColor = Color.Gray
    )
}

@Composable
private fun SectionHeader(
    title: String,
    subtitle: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = title,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        Text(
            text = subtitle,
            color = Color.Gray,
            fontSize = 12.sp
        )
    }
}

@Composable
private fun CounterPickCard(
    counterPick: CounterChampion,
    isCounter: Boolean,
    onClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E2328)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Champion Image
                AsyncImage(
                    model = counterPick.imageUrl,
                    contentDescription = counterPick.championName,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color(counterPick.difficulty.color), CircleShape),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(12.dp))

                // Info
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = counterPick.championName,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatBadge(
                            label = "WR",
                            value = "${counterPick.winRate}%",
                            color = if (isCounter) Color(0xFFF44336) else Color(0xFF4CAF50)
                        )
                        StatBadge(
                            label = "Pick",
                            value = "${counterPick.pickRate}%",
                            color = Color(0xFF2196F3)
                        )
                    }
                }

                // Difficulty Badge
                DifficultyBadge(difficulty = counterPick.difficulty)

                // Expand Icon
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (expanded) "Daralt" else "Genişlet",
                        tint = LolGold
                    )
                }
            }

            // Tips (Expanded)
            if (expanded && counterPick.tips.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Divider(color = Color(0xFF3C3C41))
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "İpuçları",
                    color = LolGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                counterPick.tips.forEach { tip ->
                    Row(
                        modifier = Modifier.padding(vertical = 2.dp)
                    ) {
                        Text(
                            text = "• ",
                            color = LolGold,
                            fontSize = 12.sp
                        )
                        Text(
                            text = tip,
                            color = Color.LightGray,
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // View Champion Button
                OutlinedButton(
                    onClick = onClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = LolGold
                    ),
                    border = ButtonDefaults.outlinedButtonBorder(enabled = true).copy(
                        brush = Brush.horizontalGradient(listOf(LolGold, LolGold))
                    )
                ) {
                    Text("Şampiyonu Görüntüle")
                }
            }
        }
    }
}

@Composable
private fun SynergyPickCard(
    synergyPick: SynergyChampion,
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
            // Champion Image
            AsyncImage(
                model = synergyPick.imageUrl,
                contentDescription = synergyPick.championName,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color(0xFF0AC8B9), CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = synergyPick.championName,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatBadge(
                        label = "WR",
                        value = "${synergyPick.winRate}%",
                        color = Color(0xFF4CAF50)
                    )
                    StatBadge(
                        label = "Sinerji",
                        value = "${synergyPick.synergyScore}",
                        color = Color(0xFF0AC8B9)
                    )
                }
            }

            // Role Badge
            Surface(
                color = Color(0xFF0AC8B9).copy(alpha = 0.2f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = synergyPick.role,
                    color = Color(0xFF0AC8B9),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun StatBadge(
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

@Composable
private fun DifficultyBadge(difficulty: CounterDifficulty) {
    Surface(
        color = Color(difficulty.color).copy(alpha = 0.2f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = difficulty.displayName,
            color = Color(difficulty.color),
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun ErrorContent(
    message: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "😔",
            fontSize = 48.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = message,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}
