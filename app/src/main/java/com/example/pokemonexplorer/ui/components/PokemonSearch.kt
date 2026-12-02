package com.example.pokemonexplorer.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.Composable
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pokemonexplorer.ui.theme.PokemonExplorerTheme
import androidx.compose.ui.tooling.preview.Preview
import com.example.pokemonexplorer.ui.theme.SearchBackground
import com.example.pokemonexplorer.ui.theme.SearchBorderColor
import com.example.pokemonexplorer.ui.theme.SearchPlaceholderColor
import com.example.pokemonexplorer.ui.theme.SearchTextColor

/*@Preview(showBackground = true)
@Composable
private fun PokemonSearchPreview() {
    PokemonExplorerTheme {
        PokemonSearchBar(
            searchQuery = "",
            onSearchChange = {},
            onFilterClick = {}
        )
    }
}*/

@Composable
fun PokemonSearchBar(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onFilterClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            modifier = Modifier.weight(1f),
            placeholder = {
                Text("Search by name or ID")
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search"
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(
                        onClick = { onSearchChange("") }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear search"
                        )
                    }
                }
            },
            singleLine = true,
            shape = MaterialTheme.shapes.large,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = SearchBackground,
                unfocusedContainerColor = SearchBackground,
                disabledContainerColor = SearchBackground,

                focusedTextColor = SearchTextColor,
                unfocusedTextColor = SearchTextColor,

                focusedPlaceholderColor = SearchPlaceholderColor,
                unfocusedPlaceholderColor = SearchPlaceholderColor,

                focusedBorderColor = SearchBorderColor,
                unfocusedBorderColor = SearchBorderColor,

                focusedLeadingIconColor = SearchTextColor,
                unfocusedLeadingIconColor = SearchTextColor,

                focusedTrailingIconColor = SearchTextColor,
                unfocusedTrailingIconColor = SearchTextColor
            )
        )
        FilledTonalIconButton(
            onClick = onFilterClick,
            colors = IconButtonDefaults.filledTonalIconButtonColors(
                containerColor = SearchBackground,
                contentColor = SearchTextColor
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.List,
                contentDescription = "Filters"
            )
        }
    }
}

        @Composable
        fun FilterDropDown(
            label: String,
            options: List<String>,
            selectedOption: String?,
            onOptionSelected: (String?) -> Unit,
            modifier: Modifier = Modifier
        ) {
            var expanded by remember { mutableStateOf(false) }

            Box(modifier = modifier) {
                OutlinedButton(
                    onClick = { expanded = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = selectedOption ?: "All $label",
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = null
                    )
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("All $label") },
                        onClick = {
                            onOptionSelected(null)
                            expanded = false
                        }
                    )
                    options.forEach { option ->

                        val typeIcon = if(label == "Types") {
                            pokemonTypeIcon(option)
                        } else {
                            null
                        }
                        DropdownMenuItem(
                            text = {
                                Text(
                                    option.replaceFirstChar {
                                        it.uppercase()
                                    }
                                )
                            },
                            leadingIcon = if(typeIcon != null) {
                                {
                                Icon(
                                    painter = painterResource(typeIcon),
                                    contentDescription = null,
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            } else {
                                null },
                            onClick = {
                                onOptionSelected(option)
                                expanded = false
                            }
                        )

                    }
                }
            }
        }
        @Composable
        fun PokemonFilters(
            types: List<String>,
            abilities: List<String>,
            selectedType: String?,
            selectedAbility: String?,
            onTypeSelected: (String?) -> Unit,
            onAbilitySelected: (String?) -> Unit,
            modifier: Modifier = Modifier
        ) {
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Filters",
                    style = MaterialTheme.typography.titleMedium
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterDropDown(
                        label = "Types",
                        options = types,
                        selectedOption = selectedType,
                        onOptionSelected = onTypeSelected,
                        modifier = Modifier.weight(1f)
                    )
                    FilterDropDown(
                        label = "Abilities",
                        options = abilities,
                        selectedOption = selectedAbility,
                        onOptionSelected = onAbilitySelected,
                        modifier = Modifier.weight(1f)
                    )
                }
                TextButton(
                    onClick = {
                        onTypeSelected(null)
                        onAbilitySelected(null)
                    },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Clear filters")
                }
            }
        }



