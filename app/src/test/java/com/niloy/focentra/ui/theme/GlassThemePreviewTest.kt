package com.niloy.focentra.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(qualifiers = "w393dp-h873dp-440dpi", sdk = [34])
class GlassThemePreviewTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun rendersTranslucentGlassPanelsOverTheBlurredBackdrop() {
        assertTrue("Glass panels must stay translucent but readable", GlassSurface.alpha in 0.8f..0.95f)
        assertTrue("Variant panels must stay translucent but readable", GlassSurfaceVariant.alpha in 0.8f..0.95f)
        assertTrue("Glass panels need a light-catching edge", GlassBorder.alpha >= 0.69f)
        assertTrue("Glass surfaces should be visibly cool-blue tinted", GlassSurface.blue > GlassSurface.red)
        assertTrue("Variant glass should be visibly cool-blue tinted", GlassSurfaceVariant.blue > GlassSurfaceVariant.red)

        composeTestRule.setContent {
            FocentraTheme {
                Box(modifier = Modifier.fillMaxSize()) {
                    FocentraGlassBackdrop(modifier = Modifier.fillMaxSize())
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        GlassPreviewPanel(
                            title = "Focus Session",
                            subtitle = "A calm, clear space to make progress."
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        GlassPreviewPanel(
                            title = "Today’s progress",
                            subtitle = "Your study insights, softly in view.",
                            color = MaterialTheme.colorScheme.surfaceVariant
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        GlassPreviewPanel(
                            title = "Your next step",
                            subtitle = "Small, focused sessions add up.",
                            color = MaterialTheme.colorScheme.primaryContainer
                        )
                    }
                }
            }
        }

        composeTestRule.onRoot().captureRoboImage(
            filePath = "build/outputs/focentra-glass-preview.png"
        )
    }
}

@androidx.compose.runtime.Composable
private fun GlassPreviewPanel(
    title: String,
    subtitle: String,
    color: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.surface
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, GlassBorder)
    ) {
        Column(modifier = Modifier.padding(horizontal = 22.dp, vertical = 24.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 21.sp,
                    fontWeight = FontWeight.SemiBold
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
