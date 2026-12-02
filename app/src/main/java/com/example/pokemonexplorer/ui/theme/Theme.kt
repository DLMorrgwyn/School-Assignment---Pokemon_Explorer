package com.example.pokemonexplorer.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val PokemonColorScheme = darkColorScheme(
    primary = AccentColor,
    onPrimary = PageBackground,
    secondary = FavoriteActive,
    onSecondary = PageBackground,
    background = PageBackground,
    onBackground = PrimaryText,
    surface = CardBackground,
    onSurface = PrimaryText,
    surfaceVariant = SearchBackground,
    onSurfaceVariant = SecondaryText,
    outline = DividerColor
)
@Composable
fun PokemonExplorerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PokemonColorScheme,
        typography = Typography,
        content = content
    )
}