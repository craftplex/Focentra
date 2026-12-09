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
    primaryContainer = Color(0xBFD5E9FF),
    onPrimaryContainer = Color(0xFF193C60),
    secondary = GlassSecondary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xBCE0F4FA),
    onSecondaryContainer = Color(0xFF183F4C),
    tertiary = GlassTertiary,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xBFDDE5FB),
    onTertiaryContainer = Color(0xFF2D416C),
    background = GlassBackground,
    onBackground = GlassTextPrimary,
    surface = GlassSurface,
    onSurface = GlassTextPrimary,
    surfaceVariant = GlassSurfaceVariant,
    onSurfaceVariant = GlassTextSecondary,
    outline = Color(0xFF87A4C2),
    outlineVariant = Color(0x887FA6CC),
    surfaceDim = Color(0xFFE0EAF5),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceContainerLowest = Color(0xFFF9FCFF),
    surfaceContainerLow = Color(0xEFFFFFFF),
    surfaceContainer = Color(0xE8F7FBFF),
    surfaceContainerHigh = Color(0xDCEAF5FF),
    surfaceContainerHighest = Color(0xCFE1F0FC),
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
                        Color(0xFFF9FCFF),
                        GlassBackground,
                        Color(0xFFEAF4FF)
                    )
                )
            )
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 84.dp, y = (-86).dp)
                .size(330.dp)
                .blur(72.dp)
                .background(Color(0xFF9BCBFA).copy(alpha = 0.62f), CircleShape)
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(x = (-96).dp, y = 82.dp)
                .size(380.dp)
                .blur(86.dp)
                .background(Color(0xFFBEDFFF).copy(alpha = 0.76f), CircleShape)
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(x = 120.dp, y = 34.dp)
                .size(260.dp)
                .blur(74.dp)
                .background(Color(0xFFD8E6FF).copy(alpha = 0.86f), CircleShape)
        )
    }
}
