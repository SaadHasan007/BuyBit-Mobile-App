package com.buybit.app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = BuyBitOrange,
    onPrimary = White,
    primaryContainer = BuyBitOrangeDark,
    onPrimaryContainer = White,
    secondary = BuyBitAmber,
    onSecondary = NavyDeep,
    secondaryContainer = NavyLight,
    onSecondaryContainer = White,
    tertiary = InfoBlue,
    onTertiary = White,
    background = NavyDeep,
    onBackground = White,
    surface = NavyMedium,
    onSurface = White,
    surfaceVariant = NavyCard,
    onSurfaceVariant = Gray200,
    outline = Gray600,
    error = ErrorRed,
    onError = White,
    inverseSurface = White,
    inverseOnSurface = NavyDeep,
    inversePrimary = BuyBitOrangeDark
)

private val LightColorScheme = lightColorScheme(
    primary = BuyBitOrange,
    onPrimary = White,
    primaryContainer = Color(0xFFFFDDCC),
    onPrimaryContainer = BuyBitOrangeDark,
    secondary = BuyBitAmber,
    onSecondary = NavyDeep,
    secondaryContainer = Color(0xFFFFF3E0),
    onSecondaryContainer = NavyDeep,
    tertiary = InfoBlue,
    onTertiary = White,
    background = WhiteSoft,
    onBackground = NavyDeep,
    surface = White,
    onSurface = NavyDeep,
    surfaceVariant = Gray100,
    onSurfaceVariant = Gray800,
    outline = Gray400,
    error = ErrorRed,
    onError = White
)

// Helper import for LightColorScheme
private fun Color(color: Long) = androidx.compose.ui.graphics.Color(color)

@Composable
fun BuyBitTheme(
    darkTheme: Boolean = true, // Default dark theme for premium feel
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.setDecorFitsSystemWindows(window, false)
            val windowInsetsController = WindowCompat.getInsetsController(window, view)
            windowInsetsController.isAppearanceLightStatusBars = !darkTheme
            windowInsetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
