package com.myproject.summonerstoolkit.presentation.ui.navigation

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.launch
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.myproject.summonerstoolkit.data.ads.AdManager
import com.myproject.summonerstoolkit.presentation.ui.components.DailyRewardDialog
import com.myproject.summonerstoolkit.presentation.ui.components.RewardClaimedAnimation
import com.myproject.summonerstoolkit.presentation.ui.screens.botlane.BotLaneScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.champions.ChampionDetailScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.champions.ChampionsScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.chat.AIChatScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.favorites.FavoritesScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.home.HomeScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.items.ItemsScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.patchnotes.PatchNotesScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.runes.RunesScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.synergy.LaneSynergyScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.synergy.SynergyType
import com.myproject.summonerstoolkit.presentation.ui.screens.subscription.SubscriptionScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.subscription.SubscriptionManagementScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.tierlist.TierListScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.counter.CounterPickScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.statistics.StatisticsScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.notifications.NotificationPreferencesScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.achievements.AchievementsScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.probuilds.ProBuildsScreen
import com.myproject.summonerstoolkit.presentation.viewmodel.DailyRewardViewModel

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Home.route,
    onToggleTheme: () -> Unit = {},
    adManager: AdManager? = null,
    isPremium: Boolean = false
) {
    val context = LocalContext.current
    val activity = context as? Activity
    val coroutineScope = rememberCoroutineScope()

    // Helper function to navigate to ChampionDetail with interstitial ad
    val navigateToChampionDetail: (String) -> Unit = { championId ->
        if (activity != null && adManager != null) {
            coroutineScope.launch {
                adManager.maybeShowInterstitialAd(
                    activity = activity,
                    onComplete = {
                        navController.navigate(Screen.ChampionDetail.createRoute(championId))
                    }
                )
            }
        } else {
            navController.navigate(Screen.ChampionDetail.createRoute(championId))
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Home.route) {
            val dailyRewardViewModel: DailyRewardViewModel = hiltViewModel()
            val dailyRewardUiState by dailyRewardViewModel.uiState.collectAsState()
            var showDailyRewardDialog by remember { mutableStateOf(false) }

            HomeScreen(
                onChampionsClick = {
                    navController.navigate(Screen.Champions.route)
                },
                onItemsClick = {
                    navController.navigate(Screen.Items.route)
                },
                onRunesClick = {
                    navController.navigate(Screen.Runes.route)
                },
                onTierListClick = {
                    navController.navigate(Screen.TierList.route)
                },
                onBotLaneClick = {
                    navController.navigate(Screen.BotLane.route)
                },
                onMidJungleClick = {
                    navController.navigate(Screen.MidJungle.route)
                },
                onTopJungleClick = {
                    navController.navigate(Screen.TopJungle.route)
                },
                onAIChatClick = {
                    navController.navigate(Screen.AIChat.route)
                },
                onFavoritesClick = {
                    navController.navigate(Screen.Favorites.route)
                },
                onPatchNotesClick = {
                    navController.navigate(Screen.PatchNotes.route)
                },
                onToggleTheme = onToggleTheme,
                isPremium = isPremium,
                onNavigateToSubscription = {
                    navController.navigate(Screen.Subscription.route)
                },
                onDailyRewardClick = { showDailyRewardDialog = true },
                showDailyRewardBadge = !dailyRewardUiState.rewardState.todaysClaimed,
                currentStreak = dailyRewardUiState.rewardState.currentStreak
            )

            // Daily Reward Dialog
            if (showDailyRewardDialog) {
                DailyRewardDialog(
                    rewardState = dailyRewardUiState.rewardState,
                    weeklyRewards = dailyRewardUiState.weeklyRewards,
                    timeUntilNextReward = dailyRewardUiState.timeUntilNextReward,
                    isLoading = dailyRewardUiState.isLoading,
                    onClaimClick = { dailyRewardViewModel.claimReward() },
                    onDismiss = { showDailyRewardDialog = false }
                )
            }

            // Reward Claimed Animation
            if (dailyRewardUiState.showClaimAnimation && dailyRewardUiState.claimedReward != null) {
                RewardClaimedAnimation(
                    reward = dailyRewardUiState.claimedReward!!,
                    onDismiss = {
                        dailyRewardViewModel.dismissClaimAnimation()
                        showDailyRewardDialog = false
                    }
                )
            }
        }

        composable(Screen.Champions.route) {
            ChampionsScreen(
                onChampionClick = navigateToChampionDetail
            )
        }

        composable(
            route = Screen.ChampionDetail.route,
            arguments = listOf(
                navArgument("championId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val championId = backStackEntry.arguments?.getString("championId") ?: return@composable
            ChampionDetailScreen(
                championId = championId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Items.route) {
            ItemsScreen()
        }

        composable(Screen.Runes.route) {
            RunesScreen()
        }

        composable(Screen.TierList.route) {
            TierListScreen()
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onChampionClick = navigateToChampionDetail
            )
        }

        composable(Screen.BotLane.route) {
            BotLaneScreen(
                onChampionClick = navigateToChampionDetail
            )
        }

        composable(Screen.MidJungle.route) {
            LaneSynergyScreen(
                synergyType = SynergyType.MID_JUNGLE,
                onChampionClick = navigateToChampionDetail
            )
        }

        composable(Screen.TopJungle.route) {
            LaneSynergyScreen(
                synergyType = SynergyType.TOP_JUNGLE,
                onChampionClick = navigateToChampionDetail
            )
        }

        composable(Screen.AIChat.route) {
            AIChatScreen(
                adManager = adManager,
                onNavigateToSubscription = {
                    navController.navigate(Screen.Subscription.route)
                }
            )
        }

        composable(Screen.PatchNotes.route) {
            PatchNotesScreen()
        }

        composable(Screen.Subscription.route) {
            SubscriptionScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.CounterPick.route,
            arguments = listOf(
                navArgument("championId") { type = NavType.StringType },
                navArgument("championName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val championId = backStackEntry.arguments?.getString("championId") ?: return@composable
            val championName = backStackEntry.arguments?.getString("championName") ?: return@composable
            CounterPickScreen(
                championId = championId,
                championName = championName,
                onBackClick = { navController.popBackStack() },
                onChampionClick = navigateToChampionDetail
            )
        }

        composable(Screen.Statistics.route) {
            StatisticsScreen(
                onChampionClick = navigateToChampionDetail
            )
        }

        composable(Screen.NotificationPreferences.route) {
            NotificationPreferencesScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Achievements.route) {
            AchievementsScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.ProBuilds.route) {
            ProBuildsScreen(
                onBack = { navController.popBackStack() },
                onUpgradeClicked = {
                    navController.navigate(Screen.Subscription.route)
                }
            )
        }

        composable(Screen.SubscriptionManagement.route) {
            SubscriptionManagementScreen(
                onBack = { navController.popBackStack() },
                onUpgrade = { navController.navigate(Screen.Subscription.route) }
            )
        }
    }
}
