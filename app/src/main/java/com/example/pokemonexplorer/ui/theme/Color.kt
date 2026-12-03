package com.example.pokemonexplorer.ui.theme

import androidx.compose.ui.graphics.Color


// BACKGROUNDS
val PageBackground = Color(0xFF171A21)
val NavigationBackground = Color(0xFF20242C)

val AppBackground = Color(0xFF0F1420)
val CardBackground = Color(0xFF232B3B)

val ImagePanelBackground = Color(0xFFF2F4F8)
val SearchBackground = Color(0xFFF2F4F8)

// TEXT
val PrimaryText = Color(0xFFF4F4F4)
val SecondaryText = Color(0xFFA7ABB7)

val SearchTextColor = Color(0xFF1E2430)

// CONTROLS
val AccentColor = Color(0xFFF5CE52)
val FavoriteActive = Color(0xFFE65B61)
val FavoriteInactive = Color(0xFFA7ABB7)
val DividerColor = Color(0xFF3C414C)

val SearchPlaceholderColor = Color(0xFF5F6878)

val SearchBorderColor = Color(0xFFB8C1D1)

// POKÉMON TYPE COLORS

val TypeBug = Color(0xFFA8B820)
val TypeNormal = Color(0xFFA8A77A)
val TypeFire = Color(0xFFEE8130)
val TypeWater = Color(0xFF6390F0)
val TypeElectric = Color(0xFFF7D02C)
val TypeFlying = Color(0xFF96D9D6)
val TypeGrass = Color(0xFF7AC74C)
val TypeFighting = Color(0xFFC22E28)
val TypePoison = Color(0xFFA33EA1)
val TypePsychic = Color(0xFFA98FF3)
val TypeDragon = Color(0xFF6F35FC)
val TypeDark = Color(0xFF705746)
val TypeSteel = Color(0xFFB7B7CE)
val TypeFairy = Color(0xFFF95587)

fun pokemonTypeColor(type: String): Color {
    return when (type.lowercase()) {
        "bug" -> TypeBug
        "normal" -> TypeNormal
        "fire" -> TypeFire
        "water" -> TypeWater
        "electric" -> TypeElectric
        "flying" -> TypeFlying
        "grass" -> TypeGrass
        "fighting" -> TypeFighting
        "poison" -> TypePoison
        "psychic" -> TypePsychic
        "dragon" -> TypeDragon
        "dark" -> TypeDark
        "steel" -> TypeSteel
        "fairy" -> TypeFairy
        else -> SecondaryText
    }
}
