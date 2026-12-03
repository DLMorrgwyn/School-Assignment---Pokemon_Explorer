package com.example.pokemonexplorer

import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.pokemonexplorer.navigation.PokemonApp
import com.example.pokemonexplorer.data.repository.PokemonRepository
import com.example.pokemonexplorer.data.local.database.PokemonDB
import com.example.pokemonexplorer.ui.components.PokemonNavigation
import com.example.pokemonexplorer.viewmodel.PokemonViewModel
import com.example.pokemonexplorer.viewmodel.PokemonViewModelFactory
import com.example.pokemonexplorer.ui.theme.PokemonExplorerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = PokemonDB.getDatabase(applicationContext)
        val repository = PokemonRepository(database.pokemonDAO(), applicationContext)
        val factory = PokemonViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)
            .get(PokemonViewModel::class.java)

        setContent {
            PokemonExplorerTheme {
                PokemonApp(viewModel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PokemonNavigationPreview() {
    PokemonExplorerTheme {
        PokemonNavigation(
            selectedScreen = "explore",
            onScreenSelected = {}
        )
    }
}

