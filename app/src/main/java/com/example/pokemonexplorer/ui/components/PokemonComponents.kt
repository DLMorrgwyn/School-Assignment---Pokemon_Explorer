package com.example.pokemonexplorer.ui.components


import androidx.compose.runtime.Composable
import coil.compose.AsyncImage
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import com.example.pokemonexplorer.ui.theme.FavoriteActive
import com.example.pokemonexplorer.ui.theme.FavoriteInactive
import com.example.pokemonexplorer.ui.theme.pokemonTypeColor
import com.example.pokemonexplorer.ui.theme.PokemonExplorerTheme
import androidx.compose.ui.tooling.preview.Preview
import com.example.pokemonexplorer.R

/*@Preview(showBackground = true)
@Composable
private fun PokemonTypeLabelPreview() {
    PokemonExplorerTheme {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PokemonTypeLabel("grass")
            PokemonTypeLabel("fire")
            PokemonTypeLabel("water")
        }
    }
}*/

@Composable
fun PokemonImage(
    imageSource: Any?,
    name: String,
    modifier: Modifier = Modifier
) {
    AsyncImage(
        model = imageSource,
        contentDescription = name,
        modifier = modifier,
        contentScale = ContentScale.Fit
    )
}
@Composable
fun PokemonFavoriteButton(
    isFavorite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if (isFavorite)
                Icons.Filled.Favorite
            else
                Icons.Outlined.FavoriteBorder,
            contentDescription = if (isFavorite)
                "Remove from favorites"
            else "Add to favorites",
            tint = if (isFavorite)
            FavoriteActive
            else
            FavoriteInactive
        )
    }
}
@Composable
fun PokemonTypeLabel (
    type: String,
    modifier: Modifier = Modifier
) {
    val typeColor = pokemonTypeColor(type)
    val typeIcon = pokemonTypeIcon(type)

    Surface(
        modifier = modifier,
        color = typeColor.copy(alpha = 0.15f),
        contentColor = typeColor,
        shape = MaterialTheme.shapes.small
    ) {
        Row(
            modifier = Modifier.padding(6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            typeIcon?.let {
                Icon(
                    painter = painterResource(it),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(18.dp)
                )
            }
            Text(
                text = type.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

fun pokemonTypeIcon(type: String): Int? {
    return when (type.lowercase()) {
        "normal" -> R.drawable.normal
        "fire" -> R.drawable.fire
        "water" -> R.drawable.water
        "electric" -> R.drawable.electric
        "grass" -> R.drawable.grass
        "fighting" -> R.drawable.fighting
        "poison" -> R.drawable.poison
        "psychic" -> R.drawable.psychic
        "dragon" -> R.drawable.dragon
        "dark" -> R.drawable.dark
        "steel" -> R.drawable.steel
        "fairy" -> R.drawable.fairy
        else -> null
    }
}
