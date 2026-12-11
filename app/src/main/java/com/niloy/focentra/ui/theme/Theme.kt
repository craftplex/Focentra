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
    onPrimary = Color(0xFFFFF8F1),
    primaryContainer = Color(0xD6F1D2BB),
    onPrimaryContainer = Color(0xFF61351F),
    secondary = GlassSecondary,
    onSecondary = Color(0xFFFFF8F1),
    secondaryContainer = Color(0xD6E8D7C8),
    onSecondaryContainer = Color(0xFF49382A),
    tertiary = GlassTertiary,
    onTertiary = Color(0xFFFFF8F1),
    tertiaryContainer = Color(0xD6DDE2D2),
    onTertiaryContainer = Color(0xFF384538),
    background = GlassBackground,
    onBackground = GlassTextPrimary,
    surface = GlassSurface,
    onSurface = GlassTextPrimary,
    surfaceVariant = GlassSurfaceVariant,
    onSurfaceVariant = GlassTextSecondary,
    outline = Color(0xFFB0987B),
    outlineVariant = Color(0xB3C8B79E),
    surfaceDim = Color(0xFFE0D5C4),
    surfaceBright = Color(0xFFF2E8DA),
    surfaceContainerLowest = Color(0xF5F0E7DB),
    surfaceContainerLow = Color(0xE9E8DCCB),
    surfaceContainer = Color(0xDDE4D6C5),
    surfaceContainerHigh = Color(0xD6DFD0BD),
    surfaceContainerHighest = Color(0xCCD8C8B3),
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
                        Color(0xFFF4EDE2),
                        Color(0xFFE9DDCA),
                        Color(0xFFDCCBB2)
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
                            Color(0xFFE5A271).copy(alpha = 0.66f),
                            Color(0xFFF0C49A).copy(alpha = 0.42f),
                            Color(0xFFF5DDC0).copy(alpha = 0.16f),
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
                            Color(0xFFC78959).copy(alpha = 0.56f),
                            Color(0xFFE2B98C).copy(alpha = 0.38f),
                            Color(0xFFF4E4D0).copy(alpha = 0.18f),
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
                            Color(0xFFA9A984).copy(alpha = 0.5f),
                            Color(0xFFD3C69F).copy(alpha = 0.34f),
                            Color(0xFFF0E6D2).copy(alpha = 0.16f),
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
                            Color(0xFFD98B5C).copy(alpha = 0.44f),
                            Color(0xFFE9BB8F).copy(alpha = 0.28f),
                            Color(0xFFF2E4D0).copy(alpha = 0.1f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )
    }
}
