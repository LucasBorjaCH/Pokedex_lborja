package com.techmania.pokedex.presentation.detail

sealed interface PokemonDetailIntent {
    data class LoadDetail(val pokemonId: Int) : PokemonDetailIntent
    data object ToggleFavorite : PokemonDetailIntent
}