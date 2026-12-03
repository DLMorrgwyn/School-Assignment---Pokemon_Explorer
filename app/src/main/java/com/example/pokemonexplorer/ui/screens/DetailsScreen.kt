package com.example.pokemonexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pokemonexplorer.ui.components.*
import com.example.pokemonexplorer.ui.theme.ImagePanelBackground

@Composable
fun DetailsScreen(
    pokemonID: Int,
    name: String,
    images: List<Any>,
    types: List<String>,
    abilities: List<String>,
    abilityDescriptions: Map<String, String?>,
    height: Int,
    weight: Int,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Text(
                text = name.replaceFirstChar { it.uppercase() },
                style = typography.headlineMedium,
                modifier = Modifier.weight(1f)
            )

            PokemonFavoriteButton(
                isFavorite = isFavorite,
                onClick = onFavoriteClick
            )
        }
        Text(
            text = "#${pokemonID.toString().padStart(3, '0')}",
            style = typography.labelLarge
        )

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            color = ImagePanelBackground,
            shape = RoundedCornerShape(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                PokemonImage(
                    imageSource = images.firstOrNull(),
                    name = name,
                    modifier = Modifier.size(200.dp)
                )
            }
        }
        HorizontalDivider()

        Text(
            text = "Types",
            style = typography.titleLarge
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            types.sorted().forEach { type ->
                PokemonTypeLabel(type = type)
            }
        }

        HorizontalDivider()

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Height")
                Text(
                    text = "${height / 10.0} m",
                    style = typography.titleLarge
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Weight")
                Text(
                    text = "${weight / 10.0} kg",
                    style = typography.titleLarge
                )
            }
        }

        HorizontalDivider()

        Text(
            text = "Abilities",
            style = typography.titleLarge
        )

        abilities.sorted().forEach { ability ->
            Text(
                text = ability
                    .replace("-", " ")
                    .replaceFirstChar { it.uppercase() },
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            abilityDescriptions[ability]?.let { description ->
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }
        }
    }
}



