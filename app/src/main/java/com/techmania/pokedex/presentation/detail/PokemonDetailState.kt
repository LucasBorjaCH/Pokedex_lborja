package com.techmania.pokedex.presentation.detail

import com.techmania.pokedex.domain.model.Pokemon

data class PokemonDetailState(
    val isLoading: Boolean = false,
    val pokemon: Pokemon? = null,
    val isFavorite: Boolean = false,
    val error: String? = null
)