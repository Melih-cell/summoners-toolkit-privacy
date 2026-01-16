package com.myproject.summonerstoolkit.presentation.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.myproject.summonerstoolkit.R
import com.myproject.summonerstoolkit.SummonersToolkitApp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.myproject.summonerstoolkit.presentation.ui.navigation.NavGraph
import com.myproject.summonerstoolkit.presentation.ui.navigation.Screen
import com.myproject.summonerstoolkit.ui.theme.LolGold
import com.myproject.summonerstoolkit.util.DeepLinkDestination
import com.myproject.summonerstoolkit.util.DeepLinkHandler
import androidx.compose.runtime.LaunchedEffect

private val NavBarDark = Color(0xFF0a0a14)

data class BottomNavItem(
    val title: String,
    val route: String,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unselectedIcon: Int
)

@Composable
fun MainScreen(
    onToggleTheme: () -> Unit = {},
    initialDeepLink: DeepLinkDestination? = null
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val app = context.applicationContext as? SummonersToolkitApp
    val adManager = app?.adManager
    val isPremium by (app?.premiumPreferences?.isPremium ?: kotlinx.coroutines.flow.flowOf(false))
        .collectAsState(initial = false)

    // Handle deep link navigation
    LaunchedEffect(initialDeepLink) {
        initialDeepLink?.let { destination ->
            val route = DeepLinkHandler.getNavigationRoute(destination)
            navController.navigate(route) {
                popUpTo(Screen.Home.route) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    val bottomNavItems = listOf(
        BottomNavItem(
            title = stringResource(R.string.nav_home),
            route = Screen.Home.route,
            selectedIcon = R.drawable.ic_home,
            unselectedIcon = R.drawable.ic_home_outlined
        ),
        BottomNavItem(
            title = stringResource(R.string.nav_meta),
            route = Screen.TierList.route,
            selectedIcon = R.drawable.ic_meta,
            unselectedIcon = R.drawable.ic_meta_outlined
        ),
        BottomNavItem(
            title = stringResource(R.string.nav_chat),
            route = Screen.AIChat.route,
            selectedIcon = R.drawable.ic_chat,
            unselectedIcon = R.drawable.ic_chat_outlined
        ),
        BottomNavItem(
            title = stringResource(R.string.nav_favorites),
            route = Screen.Favorites.route,
            selectedIcon = R.drawable.ic_favorites,
            unselectedIcon = R.drawable.ic_favorites_outlined
        )
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // ChampionDetail hariç tüm ekranlarda bottom bar göster
    val showBottomBar = currentRoute != null && !currentRoute.startsWith("champion/")

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    NavBarDark.copy(alpha = 0.95f)
                                ),
                                startY = 0f,
                                endY = 50f
                            )
                        )
                ) {
                    NavigationBar(
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .border(
                                width = 1.dp,
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        LolGold.copy(alpha = 0.3f),
                                        LolGold.copy(alpha = 0.1f)
                                    )
                                ),
                                shape = RoundedCornerShape(24.dp)
                            )
                            .shadow(
                                elevation = 16.dp,
                                shape = RoundedCornerShape(24.dp),
                                ambientColor = LolGold.copy(alpha = 0.1f),
                                spotColor = LolGold.copy(alpha = 0.1f)
                            ),
                        containerColor = NavBarDark,
                        tonalElevation = 0.dp
                    ) {
                        bottomNavItems.forEach { item ->
                            // Mevcut route bu item'ın route'u mu?
                            val selected = currentRoute == item.route

                            val iconColor by animateColorAsState(
                                targetValue = if (selected) LolGold else Color.White.copy(alpha = 0.5f),
                                animationSpec = tween(200),
                                label = "icon_color"
                            )

                            val textColor by animateColorAsState(
                                targetValue = if (selected) LolGold else Color.White.copy(alpha = 0.4f),
                                animationSpec = tween(200),
                                label = "text_color"
                            )

                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    // Her zaman navigate et (selected olsa bile - refresh için)
                                    navController.navigate(item.route) {
                                        // Tüm back stack'i temizle ve Home'u başlangıç yap
                                        popUpTo(Screen.Home.route) {
                                            inclusive = true
                                        }
                                        launchSingleTop = true
                                    }
                                },
                                icon = {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Icon(
                                            painter = painterResource(
                                                id = if (selected) item.selectedIcon else item.unselectedIcon
                                            ),
                                            contentDescription = item.title,
                                            modifier = Modifier.size(24.dp),
                                            tint = iconColor
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = item.title,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontSize = 10.sp,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                            color = textColor
                                        )
                                    }
                                },
                                label = null,
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = LolGold,
                                    indicatorColor = LolGold.copy(alpha = 0.1f),
                                    unselectedIconColor = Color.White.copy(alpha = 0.5f)
                                )
                            )
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            NavGraph(
                navController = navController,
                startDestination = Screen.Home.route,
                onToggleTheme = onToggleTheme,
                adManager = adManager,
                isPremium = isPremium
            )
        }
    }
}
