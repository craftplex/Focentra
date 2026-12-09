package com.niloy.focentra.ui.theme

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val FocentraGlassColorScheme = lightColorScheme(
    primary = GlassPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0x70D5E9FF),
    onPrimaryContainer = Color(0xFF193C60),
    secondary = GlassSecondary,
    onSecondary = Color.White,
    secondaryContainer = Color(0x70E0F4FA),
    onSecondaryContainer = Color(0xFF183F4C),
    tertiary = GlassTertiary,
    onTertiary = Color.White,
    tertiaryContainer = Color(0x70DDE5FB),
    onTertiaryContainer = Color(0xFF2D416C),
    background = GlassBackground,
    onBackground = GlassTextPrimary,
    surface = GlassSurface,
    onSurface = GlassTextPrimary,
    surfaceVariant = GlassSurfaceVariant,
    onSurfaceVariant = GlassTextSecondary,
    outline = Color(0xFF87A4C2),
    outlineVariant = Color(0xB3A9C9E6),
    surfaceDim = Color(0xFFE0EAF5),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceContainerLowest = Color(0xEDFFFFFF),
    surfaceContainerLow = Color(0x80FFFFFF),
    surfaceContainer = Color(0x73F7FBFF),
    surfaceContainerHigh = Color(0x66EAF5FF),
    surfaceContainerHighest = Color(0x59E1F0FC),
    surfaceTint = GlassPrimary
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FocentraTheme(
    themeName: String = "glass",
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.statusBarColor = Color.Transparent.toArgb()
                window.navigationBarColor = Color.Transparent.toArgb()
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = true
            }
        }
    }

    CompositionLocalProvider(
        LocalRippleConfiguration provides null
    ) {
        MaterialTheme(
            colorScheme = FocentraGlassColorScheme,
            typography = Typography,
            content = content
        )
    }
}

@Composable
fun FocentraGlassBackdrop(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFBFDFF),
                        Color(0xFFEAF4FF),
                        Color(0xFFDCEBFC)
                    )
                )
            )
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 96.dp, y = (-92).dp)
                .size(430.dp)
                .blur(90.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFF398BD8).copy(alpha = 0.82f),
                            Color(0xFF72B8F2).copy(alpha = 0.52f),
                            Color(0xFF9BCBFA).copy(alpha = 0.16f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-106).dp, y = 96.dp)
                .size(500.dp)
                .blur(104.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFF4A9FE7).copy(alpha = 0.76f),
                            Color(0xFF85C4F8).copy(alpha = 0.48f),
                            Color(0xFFDAEEFF).copy(alpha = 0.18f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = 146.dp, y = 34.dp)
                .size(360.dp)
                .blur(90.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFF8DAEF0).copy(alpha = 0.68f),
                            Color(0xFFB7CFFF).copy(alpha = 0.46f),
                            Color(0xFFE9F0FF).copy(alpha = 0.16f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .offset(x = (-188).dp, y = (-12).dp)
                .size(360.dp)
                .blur(92.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color(0xFF5FA6E8).copy(alpha = 0.56f),
                            Color(0xFF9CCBFA).copy(alpha = 0.32f),
                            Color(0xFFDDEEFF).copy(alpha = 0.1f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )
    }
}
