package com.techmania.pokedex.domain.usecase

import com.techmania.pokedex.domain.model.Pokemon
import com.techmania.pokedex.domain.repository.PokemonRepository

class GetPokemonDetailUseCase(
    private val repository: PokemonRepository
) {
    // El operador 'invoke' nos permite llamar a la clase como si fuera una función
    suspend operator fun invoke(id: Int): Result<Pokemon> {
        return try {
            val pokemon = repository.getPokemonDetail(id)
            Result.success(pokemon)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}