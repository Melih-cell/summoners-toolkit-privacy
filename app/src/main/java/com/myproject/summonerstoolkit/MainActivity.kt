package com.myproject.summonerstoolkit

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.myproject.summonerstoolkit.presentation.ui.screens.MainScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.onboarding.OnboardingScreen
import com.myproject.summonerstoolkit.presentation.ui.screens.splash.SplashScreen
import com.myproject.summonerstoolkit.presentation.viewmodel.OnboardingViewModel
import com.myproject.summonerstoolkit.presentation.viewmodel.ThemeViewModel
import com.myproject.summonerstoolkit.ui.theme.SummonersToolkitTheme
import com.myproject.summonerstoolkit.util.DeepLinkDestination
import com.myproject.summonerstoolkit.util.DeepLinkHandler
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val themeViewModel: ThemeViewModel by viewModels()
    private val onboardingViewModel: OnboardingViewModel by viewModels()
    private var pendingDeepLink: DeepLinkDestination? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Handle deep link from initial intent
        pendingDeepLink = DeepLinkHandler.parseIntent(intent)

        setContent {
            val isDarkMode by themeViewModel.isDarkMode.collectAsState()
            val onboardingCompleted by onboardingViewModel.isOnboardingCompleted.collectAsState()
            var showSplash by remember { mutableStateOf(true) }

            SummonersToolkitTheme(darkTheme = isDarkMode) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    when {
                        showSplash -> SplashScreen(
                            onSplashFinished = { showSplash = false }
                        )
                        onboardingCompleted == false -> OnboardingScreen(
                            onFinished = { /* state flips via flow → recompose */ }
                        )
                        onboardingCompleted == true -> MainScreen(
                            onToggleTheme = { themeViewModel.toggleTheme() },
                            initialDeepLink = pendingDeepLink?.also { pendingDeepLink = null }
                        )
                        // null = still loading first emission; keep splash overlay implicitly
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        // Handle deep links when app is already running
        DeepLinkHandler.parseIntent(intent)?.let { destination ->
            pendingDeepLink = destination
            // Trigger recomposition by updating intent
            setIntent(intent)
        }
    }
}
