package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = DarkRosePrimary,
    onPrimary = DarkOnRosePrimary,
    primaryContainer = DarkBlushContainer,
    onPrimaryContainer = DarkOnBlushContainer,
    secondary = DarkSageSecondary,
    onSecondary = DarkOnSageSecondary,
    secondaryContainer = DarkMintContainer,
    onSecondaryContainer = DarkOnMintContainer,
    tertiary = DarkRosePrimary,
    onTertiary = DarkOnRosePrimary,
    tertiaryContainer = DarkSurfaceVariant,
    onTertiaryContainer = DarkTextPrimary,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextMuted,
    outline = DarkOutline,
)

private val LightColorScheme = lightColorScheme(
    primary = RosePrimary,
    onPrimary = OnRosePrimary,
    primaryContainer = BlushContainer,
    onPrimaryContainer = OnBlushContainer,
    secondary = SageSecondary,
    onSecondary = OnSageSecondary,
    secondaryContainer = MintContainer,
    onSecondaryContainer = OnMintContainer,
    tertiary = PetalTertiary,
    onTertiary = OnPetalTertiary,
    tertiaryContainer = SoftLeafContainer,
    onTertiaryContainer = OnSoftLeafContainer,
    background = CreamBlushBackground,
    onBackground = DeepInkText,
    surface = WarmSurface,
    onSurface = DeepInkText,
    surfaceVariant = WarmSurfaceVariant,
    onSurfaceVariant = MutedInkText,
    outline = SoftRoseOutline,
)

val PortfolioShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
)

@Composable
fun SahlaPortfolioTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = PortfolioShapes,
        content = content,
    )
}
