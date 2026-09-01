package com.techmania.pokedex.domain.repository

import com.techmania.pokedex.domain.model.Pokemon
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    suspend fun getPokemons(limit: Int = 151, offset: Int = 0): List<Pokemon>
    suspend fun getPokemonDetail(id: Int): Pokemon
    fun getFavoritePokemons(): Flow<List<Pokemon>>
    suspend fun addFavorite(pokemon: Pokemon)
    suspend fun removeFavorite(id: Int)
    fun isFavorite(id: Int): Flow<Boolean>
}