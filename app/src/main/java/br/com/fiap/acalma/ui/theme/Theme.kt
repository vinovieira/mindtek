package br.com.fiap.mindtek.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = mindtekPrimary,
    onPrimary = Color.White,
    secondary = mindtekSecondary,
    onSecondary = Color.White,
    tertiary = mindtekSecondaryVariant,
    onTertiary = Color.White,
    background = lightBackground,
    onBackground = lightOnBackground,
    surface = lightSurface,
    onSurface = lightOnSurface,
    surfaceVariant = lightSurfaceVariant,
    onSurfaceVariant = lightOnSurfaceVariant,
    outline = lightOutline,
    outlineVariant = lightOutlineVariant
)

private val DarkColors = darkColorScheme(
    primary = mindtekPrimary,
    onPrimary = Color.White,
    secondary = mindtekSecondary,
    onSecondary = Color.White,
    tertiary = mindtekSecondaryVariant,
    onTertiary = Color.White,
    background = darkBackground,
    onBackground = darkOnBackground,
    surface = darkSurface,
    onSurface = darkOnSurface,
    surfaceVariant = darkSurfaceVariant,
    onSurfaceVariant = darkOnSurfaceVariant,
    outline = darkOutline,
    outlineVariant = darkOutlineVariant
)

@Composable
fun MindtekTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
