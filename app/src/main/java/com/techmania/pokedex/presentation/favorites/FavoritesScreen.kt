package com.techmania.pokedex.presentation.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techmania.pokedex.presentation.pokemon.PokemonCard

@Composable
fun FavoritesScreen(
    state: FavoritesState,
    onRemoveFavorite: (com.techmania.pokedex.domain.model.Pokemon) -> Unit,
    onPokemonClick: (Int) -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (state.isLoading) {
            CircularProgressIndicator(color = Color(0xFF60A5FA))
        }

        if (state.favorites.isEmpty() && !state.isLoading) {
            Text(
                text = "No tienes Pokémon favoritos guardados",
                color = Color.Gray,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        if (state.favorites.isNotEmpty()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items=state.favorites,
                    key={it.id}
                ){pokemon ->
                    PokemonCard(
                        pokemon = pokemon,
                        onPokemonClick = { onPokemonClick(pokemon.id) },
                        onFavoriteClick = { onRemoveFavorite(pokemon) }
                    )
                }
            }
        }
    }
}