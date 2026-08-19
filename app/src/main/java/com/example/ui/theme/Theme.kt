package com.example.ui.theme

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

private val GeometricBalanceColorScheme = lightColorScheme(
    primary = GeoPurplePrimary,
    onPrimary = Color.White,
    primaryContainer = GeoPurpleLight,
    onPrimaryContainer = GeoPurpleDark,
    secondary = GeoBluePrimary,
    onSecondary = Color.White,
    secondaryContainer = GeoBlueContainer,
    onSecondaryContainer = GeoBlueDark,
    tertiary = GeoEmerald,
    onTertiary = Color.White,
    background = GeoCanvas,
    onBackground = GeoTextPrimary,
    surface = GeoCardWhite,
    onSurface = GeoTextPrimary,
    surfaceVariant = GeoCardBg,
    onSurfaceVariant = GeoTextSecondary,
    outline = GeoBorder,
    outlineVariant = GeoBorderLight,
    error = GeoRose,
    onError = Color.White
)

private val GeometricBalanceDarkColorScheme = darkColorScheme(
    primary = GeoLilac,
    onPrimary = GeoPurpleDark,
    primaryContainer = GeoPurplePrimary,
    onPrimaryContainer = GeoPurpleLight,
    secondary = Color(0xFF80D4FF),
    onSecondary = GeoBlueDark,
    secondaryContainer = GeoBluePrimary,
    onSecondaryContainer = GeoBlueContainer,
    tertiary = Color(0xFF4ADE80),
    onTertiary = Color(0xFF052E16),
    background = Color(0xFF121316),
    onBackground = Color(0xFFE2E2E6),
    surface = Color(0xFF1D1B20),
    onSurface = Color(0xFFE2E2E6),
    surfaceVariant = Color(0xFF2B282F),
    onSurfaceVariant = Color(0xFFCAC4D0),
    outline = Color(0xFF4A4458),
    outlineVariant = Color(0xFF313033),
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Default to clean Geometric Balance Light Palette for the crisp high-precision look
    val colorScheme = if (darkTheme) GeometricBalanceColorScheme else GeometricBalanceColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.statusBarColor = colorScheme.background.toArgb()
                window.navigationBarColor = GeoNavBg.toArgb()
                val insetsController = WindowCompat.getInsetsController(window, view)
                insetsController.isAppearanceLightStatusBars = true
                insetsController.isAppearanceLightNavigationBars = true
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
