package com.myproject.summonerstoolkit.presentation.ui.screens.runes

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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import com.myproject.summonerstoolkit.R
import coil.compose.AsyncImage
import com.myproject.summonerstoolkit.domain.model.Rune
import com.myproject.summonerstoolkit.domain.model.RunePath
import com.myproject.summonerstoolkit.presentation.ui.components.ErrorView
import com.myproject.summonerstoolkit.presentation.ui.components.LoadingIndicator
import com.myproject.summonerstoolkit.presentation.ui.components.ads.BannerAdView
import com.myproject.summonerstoolkit.presentation.viewmodel.RunesState
import com.myproject.summonerstoolkit.presentation.viewmodel.RunesViewModel
import com.myproject.summonerstoolkit.ui.theme.LolGold
import com.myproject.summonerstoolkit.ui.theme.LolGoldLight
import com.myproject.summonerstoolkit.util.removeHtmlTags

@Composable
fun RunesScreen(
    viewModel: RunesViewModel = hiltViewModel()
) {
    val runesState by viewModel.runesState.collectAsState()
    val selectedPathIndex by viewModel.selectedPathIndex.collectAsState()
    var selectedRune by remember { mutableStateOf<Rune?>(null) }

    // Rune Detail Dialog
    selectedRune?.let { rune ->
        RuneDetailDialog(
            rune = rune,
            onDismiss = { selectedRune = null }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        when (val state = runesState) {
            is RunesState.Loading -> {
                LoadingIndicator()
            }
            is RunesState.Success -> {
                if (state.runePaths.isEmpty()) {
                    ErrorView(
                        message = stringResource(R.string.no_rune_found),
                        onRetry = viewModel::loadRunes
                    )
                } else {
                    RunePathSelector(
                        runePaths = state.runePaths,
                        selectedIndex = selectedPathIndex,
                        onPathSelected = viewModel::onPathSelected
                    )

                    // Banner Ad
                    BannerAdView()

                    Spacer(modifier = Modifier.height(16.dp))

                    RunePathDetail(
                        runePath = state.runePaths[selectedPathIndex],
                        onRuneClick = { rune -> selectedRune = rune }
                    )
                }
            }
            is RunesState.Error -> {
                ErrorView(
                    message = state.message,
                    onRetry = viewModel::loadRunes
                )
            }
        }
    }
}

@Composable
private fun RunePathSelector(
    runePaths: List<RunePath>,
    selectedIndex: Int,
    onPathSelected: (Int) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        itemsIndexed(runePaths) { index, path ->
            RunePathTab(
                runePath = path,
                isSelected = index == selectedIndex,
                onClick = { onPathSelected(index) }
            )
        }
    }
}

@Composable
private fun RunePathTab(
    runePath: RunePath,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(
                    if (isSelected) LolGold.copy(alpha = 0.3f)
                    else MaterialTheme.colorScheme.surface
                )
                .padding(8.dp)
        ) {
            AsyncImage(
                model = runePath.iconUrl,
                contentDescription = runePath.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = runePath.name,
            style = MaterialTheme.typography.labelMedium,
            color = if (isSelected) LolGold else MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun RunePathDetail(
    runePath: RunePath,
    onRuneClick: (Rune) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = runePath.name,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        runePath.slots.forEachIndexed { slotIndex, slot ->
            item {
                val slotTitle = when (slotIndex) {
                    0 -> "Anahtar Rün"
                    1 -> "Slot 1"
                    2 -> "Slot 2"
                    3 -> "Slot 3"
                    else -> "Slot $slotIndex"
                }

                Text(
                    text = slotTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    slot.runes.forEach { rune ->
                        RuneItem(
                            rune = rune,
                            isKeystone = slotIndex == 0,
                            onClick = { onRuneClick(rune) }
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
private fun RuneItem(
    rune: Rune,
    isKeystone: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(if (isKeystone) 100.dp else 80.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = rune.iconUrl,
                contentDescription = rune.name,
                modifier = Modifier
                    .size(if (isKeystone) 56.dp else 40.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = rune.name,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = rune.shortDesc.removeHtmlTags(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                maxLines = 3
            )
        }
    }
}

@Composable
private fun RuneDetailDialog(
    rune: Rune,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Rune Icon
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(LolGold.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = rune.iconUrl,
                        contentDescription = rune.name,
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Fit
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Rune Name
                Text(
                    text = rune.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = LolGold,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Short Description
                Text(
                    text = rune.shortDesc.removeHtmlTags(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = LolGoldLight,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Divider
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(LolGold.copy(alpha = 0.3f))
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Detailed Description Header
                Text(
                    text = "Detaylı Açıklama",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Long Description
                Text(
                    text = rune.longDesc.removeHtmlTags(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Close Button
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Kapat",
                        color = LolGold,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}
