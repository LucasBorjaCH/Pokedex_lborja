package com.techmania.pokedex.presentation.pokemon

import com.techmania.pokedex.domain.model.Pokemon

sealed class PokemonListIntent {
    data object LoadPokemons : PokemonListIntent()
    data class OnToggleFavorite(val pokemon: Pokemon) : PokemonListIntent()
}