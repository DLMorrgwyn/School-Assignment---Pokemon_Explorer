package com.example.pokemonexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.example.pokemonexplorer.data.repository.PokemonRepository
import com.example.pokemonexplorer.viewmodel.PokemonViewModel
import com.example.pokemonexplorer.viewmodel.PokemonViewModelFactory
import com.example.pokemonexplorer.ui.theme.PokemonExplorerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = PokemonRepository()
        val factory = PokemonViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)
            .get(PokemonViewModel::class.java)

        //MileStone 1: API demonstration
        if (savedInstanceState == null) {
            //viewModel.getPokemonList(20, 0)
           viewModel.getPokemonDetail(1)
        }

        setContent {
            PokemonExplorerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Text(
                       text =" Pokémon Explorer - Milestone 1",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

