package com.techmania.pokedex.domain.usecase

import androidx.compose.ui.geometry.Offset
import com.techmania.pokedex.domain.model.Pokemon
import com.techmania.pokedex.domain.repository.PokemonRepository

class GetPokemonsUseCase(
    private val repository: PokemonRepository
){
    suspend operator fun invoke(limit: Int= 20, offset: Int=0): Result<List<Pokemon>>{
        return runCatching {
            repository.getPokemons(limit, offset)
        }
    }
}