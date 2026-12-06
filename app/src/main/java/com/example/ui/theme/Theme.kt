package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val MagicLightColorScheme = lightColorScheme(
    primary = BerryPurple,
    onPrimary = Color.White,
    primaryContainer = SoftLavender,
    onPrimaryContainer = BerryPurple,
    secondary = CoralPink,
    onSecondary = Color.White,
    secondaryContainer = PeachGlow,
    onSecondaryContainer = DeepInk,
    tertiary = MintGreen,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD8F8F4),
    onTertiaryContainer = DeepInk,
    background = WarmCream,
    onBackground = DeepInk,
    surface = SoftPaper,
    onSurface = DeepInk,
    surfaceVariant = Color(0xFFF4F1FA),
    onSurfaceVariant = MutedInk,
    outline = Color(0xFFD8D4E8)
)

val MagicShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = MagicLightColorScheme,
        typography = Typography,
        shapes = MagicShapes,
        content = content
    )
}
