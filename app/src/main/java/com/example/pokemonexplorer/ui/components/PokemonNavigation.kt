package com.example.pokemonexplorer.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.pokemonexplorer.ui.theme.NavigationBackground
import com.example.pokemonexplorer.ui.theme.PokemonExplorerTheme
import androidx.compose.ui.tooling.preview.Preview

/*@Preview(showBackground = true)
@Composable
private fun PokemonNavigationPreview() {
    PokemonExplorerTheme {
        PokemonNavigation(
            selectedScreen = "explore",
            onScreenSelected = {}
        )
    }
}*/
@Composable
fun PokemonNavigation(
    selectedScreen: String,
    onScreenSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = NavigationBackground
    ) {
        NavigationBarItem(
            selected = selectedScreen == "explore",
            onClick = { onScreenSelected("explore")},
            icon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null
                )
            },
            label = {Text("Explore")},
            colors = NavigationBarItemDefaults.colors(
                MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.onPrimary,
                selectedTextColor = MaterialTheme.colorScheme.primary
            )
        )
        NavigationBarItem(
            selected = selectedScreen == "favorites",
            onClick = { onScreenSelected("favorites")},
            icon = {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null
                )
            },
                label = { Text("Favourites") },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = MaterialTheme.colorScheme.primary,
                    selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                    selectedTextColor = MaterialTheme.colorScheme.primary
                )
                )
            }
    }
