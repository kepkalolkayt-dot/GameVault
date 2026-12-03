package com.example.gamevault.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = NeonCyan80,
    onPrimary = Color(0xFF00363D),
    secondary = SlateBlueGrey80,
    tertiary = ElectricMint80,
    background = DarkSurface,
    surface = DarkSurface,
    surfaceVariant = DarkSurfaceVariant,
    onBackground = Color(0xFFE1E3E8),
    onSurface = Color(0xFFE1E3E8)
)

private val LightColorScheme = lightColorScheme(
    primary = DeepOcean40,
    onPrimary = Color.White,
    secondary = SlateBlueGrey40,
    tertiary = DeepEmerald40,
    background = LightSurface,
    surface = LightSurface,
    surfaceVariant = LightSurfaceVariant,
    onBackground = Color(0xFF171C22),
    onSurface = Color(0xFF171C22)
)

@Composable
fun GameVaultTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}