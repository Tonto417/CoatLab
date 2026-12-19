package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ColorElevatedHighest = androidx.compose.ui.graphics.Color(0xFF283140)

private val CoatLabDarkColorScheme = darkColorScheme(
    primary = PrecisionCyan,
    onPrimary = OnPrecisionCyan,
    primaryContainer = PrecisionCyanContainer,
    onPrimaryContainer = PrecisionCyan,
    secondary = KandyAmber,
    onSecondary = OnKandyAmber,
    secondaryContainer = KandyAmberContainer,
    onSecondaryContainer = KandyAmber,
    tertiary = BoothEmerald,
    onTertiary = OnBoothEmerald,
    tertiaryContainer = BoothEmeraldContainer,
    onTertiaryContainer = BoothEmerald,
    background = BoothObsidian,
    onBackground = InkPrimary,
    surface = GunmetalSurface,
    onSurface = InkPrimary,
    surfaceVariant = BrushedSlate,
    onSurfaceVariant = InkSecondary,
    surfaceContainerLowest = BoothObsidian,
    surfaceContainerLow = GunmetalSurface,
    surfaceContainer = BrushedSlate,
    surfaceContainerHigh = ElevatedCarbon,
    surfaceContainerHighest = ColorElevatedHighest,
    outline = SubtleSteelOutline,
    outlineVariant = MachinedSteelBorder,
    error = PrimerRose,
    onError = InkPrimary,
    errorContainer = PrimerRoseContainer,
    onErrorContainer = PrimerRose
)

val CoatLabShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(22.dp)
)

@Composable
fun CoatLabTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CoatLabDarkColorScheme,
        typography = CoatLabTypography,
        shapes = CoatLabShapes,
        content = content
    )
}
