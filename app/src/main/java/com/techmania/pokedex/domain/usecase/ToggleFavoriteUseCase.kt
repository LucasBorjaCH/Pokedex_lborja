package com.techmania.pokedex.domain.usecase

import com.techmania.pokedex.domain.model.Pokemon
import com.techmania.pokedex.domain.repository.PokemonRepository

class ToggleFavoriteUseCase(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(pokemon: Pokemon) {
        if (pokemon.isFavorite) {
            repository.removeFavorite(pokemon.id)
        } else {
            repository.addFavorite(pokemon)
        }
    }
}