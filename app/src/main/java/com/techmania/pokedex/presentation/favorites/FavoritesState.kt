package com.techmania.pokedex.presentation.favorites

import com.techmania.pokedex.domain.model.Pokemon

data class FavoritesState(
    val isLoading: Boolean = false,
    val favorites: List<Pokemon> = emptyList(),
    val error: String? = null
)