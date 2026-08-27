package com.techmania.pokedex.presentation.pokemon

import com.techmania.pokedex.domain.model.Pokemon

data class PokemonListState(
    val isLoading: Boolean= false,
    val pokemons: List<Pokemon> = emptyList(),
    val error: String? = null
)