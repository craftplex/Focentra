package com.niloy.focentra.ui.theme

import android.app.Activity
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val MidnightColorScheme = darkColorScheme(
    primary = MidnightPrimary,
    onPrimary = Color(0xFF102036),
    primaryContainer = Color(0xB43A5E8B),
    onPrimaryContainer = Color(0xFFE0EDFF),
    secondary = MidnightSecondary,
    onSecondary = Color(0xFF0D302F),
    secondaryContainer = Color(0xA72A5E63),
    onSecondaryContainer = Color(0xFFE1FFFA),
    tertiary = MidnightTertiary,
    onTertiary = Color(0xFF2C1F43),
    tertiaryContainer = Color(0xA64A3D65),
    onTertiaryContainer = Color(0xFFF0E8FF),
    background = MidnightBackground,
    onBackground = MidnightTextPrimary,
    surface = MidnightSurface,
    onSurface = MidnightTextPrimary,
    surfaceVariant = MidnightSurfaceVariant,
    onSurfaceVariant = MidnightTextSecondary,
    outline = Color(0xFF8198B4),
    outlineVariant = Color(0x668BA7C7),
    surfaceTint = MidnightPrimary
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FocentraTheme(
    themeName: String = "midnight",
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = MidnightColorScheme
    val isLight = false

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.statusBarColor = colorScheme.background.toArgb()
                window.navigationBarColor = colorScheme.background.toArgb()
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = isLight
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = isLight
            }
        }
    }

    CompositionLocalProvider(
        LocalRippleConfiguration provides null
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
