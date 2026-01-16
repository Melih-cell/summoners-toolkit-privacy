package com.myproject.summonerstoolkit.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LolDarkColorScheme = darkColorScheme(
    // Primary
    primary = LolGold,
    onPrimary = LolBackground,
    primaryContainer = LolGoldDark,
    onPrimaryContainer = LolGoldLight,

    // Secondary
    secondary = LolBlue,
    onSecondary = LolBackground,
    secondaryContainer = LolBlueDark,
    onSecondaryContainer = LolBlueLight,

    // Tertiary
    tertiary = LolBlueLight,
    onTertiary = LolBackground,
    tertiaryContainer = LolBlueDark,
    onTertiaryContainer = LolBlueLight,

    // Background
    background = LolBackground,
    onBackground = LolTextPrimary,

    // Surface
    surface = LolSurface,
    onSurface = LolTextPrimary,
    surfaceVariant = LolSurfaceVariant,
    onSurfaceVariant = LolTextSecondary,

    // Error
    error = LolError,
    onError = Color.White,
    errorContainer = LolError.copy(alpha = 0.3f),
    onErrorContainer = LolError,

    // Outline
    outline = LolGoldDark,
    outlineVariant = LolSurfaceVariant,

    // Inverse
    inverseSurface = LolGoldLight,
    inverseOnSurface = LolBackground,
    inversePrimary = LolGoldDark,

    // Scrim
    scrim = Color.Black
)

// Light Mode Colors
private val LightBackground = Color(0xFFF5F5F5)
private val LightSurface = Color(0xFFFFFFFF)
private val LightSurfaceVariant = Color(0xFFE8E8E8)

private val LolLightColorScheme = lightColorScheme(
    // Primary
    primary = LolGoldDark,
    onPrimary = Color.White,
    primaryContainer = LolGold.copy(alpha = 0.2f),
    onPrimaryContainer = LolGoldDark,

    // Secondary
    secondary = LolBlueDark,
    onSecondary = Color.White,
    secondaryContainer = LolBlue.copy(alpha = 0.2f),
    onSecondaryContainer = LolBlueDark,

    // Tertiary
    tertiary = LolBlue,
    onTertiary = Color.White,
    tertiaryContainer = LolBlueLight.copy(alpha = 0.2f),
    onTertiaryContainer = LolBlueDark,

    // Background
    background = LightBackground,
    onBackground = Color(0xFF1A1A1A),

    // Surface
    surface = LightSurface,
    onSurface = Color(0xFF1A1A1A),
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = Color(0xFF555555),

    // Error
    error = LolError,
    onError = Color.White,
    errorContainer = LolError.copy(alpha = 0.1f),
    onErrorContainer = LolError,

    // Outline
    outline = Color(0xFFCCCCCC),
    outlineVariant = Color(0xFFE0E0E0),

    // Inverse
    inverseSurface = LolBackground,
    inverseOnSurface = LolTextPrimary,
    inversePrimary = LolGold,

    // Scrim
    scrim = Color.Black.copy(alpha = 0.5f)
)

@Composable
fun SummonersToolkitTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) LolDarkColorScheme else LolLightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val backgroundColor = if (darkTheme) LolBackground else LightBackground
            window.statusBarColor = backgroundColor.toArgb()
            window.navigationBarColor = backgroundColor.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
