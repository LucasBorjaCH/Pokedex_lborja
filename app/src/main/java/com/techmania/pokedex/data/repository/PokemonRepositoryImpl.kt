package com.techmania.pokedex.data.repository

import com.techmania.pokedex.data.local.dao.PokemonDao
import com.techmania.pokedex.data.local.mapper.toDomain
import com.techmania.pokedex.data.local.mapper.toEntity
import com.techmania.pokedex.data.remote.api.PokemonApi
import com.techmania.pokedex.data.remote.mapper.toDomain
import com.techmania.pokedex.domain.model.Pokemon
import com.techmania.pokedex.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

class PokemonRepositoryImpl(
    private val api: PokemonApi,
    private val dao: PokemonDao
) : PokemonRepository {

    override suspend fun getPokemons(limit: Int, offset: Int): List<Pokemon> {
        // Usamos getPokemonList y le pasamos las variables (sin escribir 'Int')
        val response = api.getPokemonList(limit = limit, offset = offset)
        return response.results.mapIndexed { index, item ->
            val id = offset + index + 1
            val isFav = dao.isFavorite(id).firstOrNull() ?: false
            Pokemon(
                id = id,
                name = item.name,
                imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png",
                types = emptyList(),
                isFavorite = isFav
            )
        }
    }

    override suspend fun getPokemonDetail(id: Int): Pokemon {
        val detailDto = api.getPokemonDetail(id)
        val isFav = dao.isFavorite(id).firstOrNull() ?: false
        return detailDto.toDomain(isFavorite = isFav)
    }

    override fun getFavoritePokemons(): Flow<List<Pokemon>> {
        return dao.getFavoritePokemons().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addFavorite(pokemon: Pokemon) {
        dao.insertFavorite(pokemon.toEntity())
    }

    override suspend fun removeFavorite(id: Int) {
        dao.deleteFavoriteById(id)
    }

    override fun isFavorite(id: Int): Flow<Boolean> {
        return dao.isFavorite(id)
    }
}