package com.myproject.summonerstoolkit.presentation.ui.screens.items

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.domain.model.GameMode
import com.myproject.summonerstoolkit.domain.model.Item
import com.myproject.summonerstoolkit.domain.model.ItemCategory
import com.myproject.summonerstoolkit.presentation.ui.components.ErrorView
import com.myproject.summonerstoolkit.presentation.ui.components.ItemCard
import com.myproject.summonerstoolkit.presentation.ui.components.ItemDetailBottomSheet
import com.myproject.summonerstoolkit.presentation.ui.components.ItemsLoadingSkeleton
import com.myproject.summonerstoolkit.presentation.ui.components.SearchBar
import com.myproject.summonerstoolkit.presentation.ui.components.ads.BannerAdView
import com.myproject.summonerstoolkit.presentation.viewmodel.ItemsState
import com.myproject.summonerstoolkit.presentation.viewmodel.ItemsViewModel
import com.myproject.summonerstoolkit.ui.theme.LolGold
import kotlinx.coroutines.delay

private val TabDark = Color(0xFF1a1a2e)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemsScreen(
    viewModel: ItemsViewModel = hiltViewModel()
) {
    val itemsState by viewModel.itemsState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val selectedGameMode by viewModel.selectedGameMode.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()

    var selectedItem by remember { mutableStateOf<Item?>(null) }

    val gameModes = listOf(GameMode.SUMMONERS_RIFT, GameMode.ARAM)
    val selectedTabIndex = gameModes.indexOf(selectedGameMode)

    // Item Detail Bottom Sheet
    selectedItem?.let { item ->
        ItemDetailBottomSheet(
            item = item,
            onDismiss = { selectedItem = null }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Game Mode Tabs
        TabRow(
            selectedTabIndex = selectedTabIndex,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(12.dp)),
            containerColor = TabDark,
            contentColor = LolGold,
            indicator = { tabPositions ->
                if (selectedTabIndex < tabPositions.size) {
                    Spacer(
                        modifier = Modifier
                            .tabIndicatorOffset(tabPositions[selectedTabIndex])
                            .height(3.dp)
                            .padding(horizontal = 24.dp)
                            .background(LolGold, RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp))
                    )
                }
            },
            divider = {}
        ) {
            gameModes.forEachIndexed { index, gameMode ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { viewModel.onGameModeSelected(gameMode) },
                    text = {
                        Text(
                            text = gameMode.displayName,
                            fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Normal,
                            color = if (selectedTabIndex == index) LolGold else Color.White.copy(alpha = 0.6f)
                        )
                    }
                )
            }
        }

        SearchBar(
            query = searchQuery,
            onQueryChange = viewModel::onSearchQueryChange,
            placeholder = stringResource(R.string.search_item)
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
            ItemCategory.entries.forEach { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { viewModel.onCategorySelected(category) },
                    label = {
                        Text(
                            text = "${category.emoji} ${category.displayName}",
                            fontSize = 13.sp
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = LolGold,
                        selectedLabelColor = Color.Black
                    )
                )
            }
        }

        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = viewModel::refresh,
            modifier = Modifier.fillMaxSize()
        ) {
            when (val state = itemsState) {
                is ItemsState.Loading -> {
                    ItemsLoadingSkeleton()
                }
                is ItemsState.Success -> {
                    if (state.items.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            ErrorView(
                                message = stringResource(R.string.no_item_found),
                                onRetry = viewModel::loadItems
                            )
                        }
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            itemsIndexed(
                                items = state.items,
                                key = { _, item -> item.id }
                            ) { index, item ->
                                var visible by remember { mutableStateOf(false) }

                                LaunchedEffect(item.id) {
                                    delay((index % 10) * 40L)
                                    visible = true
                                }

                                Box {
                                    androidx.compose.animation.AnimatedVisibility(
                                        visible = visible,
                                        enter = fadeIn(
                                            animationSpec = tween(durationMillis = 300)
                                        ) + slideInHorizontally(
                                            initialOffsetX = { it / 4 },
                                            animationSpec = tween(durationMillis = 300)
                                        )
                                    ) {
                                        ItemCard(
                                            item = item,
                                            onClick = { selectedItem = item }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                is ItemsState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        ErrorView(
                            message = state.message,
                            onRetry = viewModel::loadItems
                        )
                    }
                }
            }
        }
    }
}
