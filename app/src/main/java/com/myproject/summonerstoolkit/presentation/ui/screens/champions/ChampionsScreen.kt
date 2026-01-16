package com.myproject.summonerstoolkit.presentation.ui.screens.champions

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.presentation.ui.components.ChampionCard
import com.myproject.summonerstoolkit.presentation.ui.components.ChampionsLoadingSkeleton
import com.myproject.summonerstoolkit.presentation.ui.components.ErrorView
import com.myproject.summonerstoolkit.presentation.ui.components.SearchBar
import com.myproject.summonerstoolkit.presentation.ui.components.ads.BannerAdView
import com.myproject.summonerstoolkit.presentation.viewmodel.ChampionsState
import com.myproject.summonerstoolkit.presentation.viewmodel.ChampionsViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChampionsScreen(
    onChampionClick: (String) -> Unit,
    viewModel: ChampionsViewModel = hiltViewModel()
) {
    val championsState by viewModel.championsState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedTag by viewModel.selectedTag.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()

    val tags = listOf(
        stringResource(R.string.filter_all) to "",
        stringResource(R.string.tag_fighter) to "Fighter",
        "Tank" to "Tank",
        stringResource(R.string.tag_mage) to "Mage",
        stringResource(R.string.tag_assassin) to "Assassin",
        stringResource(R.string.tag_marksman) to "Marksman",
        stringResource(R.string.tag_support) to "Support"
    )

    Column(modifier = Modifier.fillMaxSize()) {
        SearchBar(
            query = searchQuery,
            onQueryChange = viewModel::onSearchQueryChange,
            placeholder = stringResource(R.string.search_champion)
        )

        // Banner Ad
        BannerAdView()

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tags.forEach { (displayName, tagValue) ->
                FilterChip(
                    selected = selectedTag == tagValue,
                    onClick = { viewModel.onTagSelected(tagValue) },
                    label = { Text(displayName) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }

        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = viewModel::refresh,
            modifier = Modifier.fillMaxSize()
        ) {
            when (val state = championsState) {
                is ChampionsState.Loading -> {
                    ChampionsLoadingSkeleton()
                }
                is ChampionsState.Success -> {
                    if (state.champions.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            ErrorView(
                                message = stringResource(R.string.no_champion_found),
                                onRetry = viewModel::loadChampions
                            )
                        }
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Adaptive(minSize = 140.dp),
                            contentPadding = PaddingValues(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            itemsIndexed(
                                items = state.champions,
                                key = { _, champion -> champion.id }
                            ) { index, champion ->
                                var visible by remember { mutableStateOf(false) }

                                LaunchedEffect(champion.id) {
                                    delay((index % 12) * 30L)
                                    visible = true
                                }

                                Box {
                                    androidx.compose.animation.AnimatedVisibility(
                                        visible = visible,
                                        enter = fadeIn(
                                            animationSpec = tween(durationMillis = 300)
                                        ) + scaleIn(
                                            initialScale = 0.8f,
                                            animationSpec = tween(durationMillis = 300)
                                        )
                                    ) {
                                        ChampionCard(
                                            champion = champion,
                                            onClick = { onChampionClick(champion.id) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                is ChampionsState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        ErrorView(
                            message = state.message,
                            onRetry = viewModel::loadChampions
                        )
                    }
                }
            }
        }
    }
}
