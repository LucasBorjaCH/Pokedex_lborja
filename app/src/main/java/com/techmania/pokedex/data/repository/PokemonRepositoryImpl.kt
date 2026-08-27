package com.techmania.pokedex.data.repository

import androidx.compose.ui.geometry.Offset
import com.techmania.pokedex.data.local.dao.PokemonDao
import com.techmania.pokedex.data.local.mapper.toDomain
import com.techmania.pokedex.data.local.mapper.toEntity
import com.techmania.pokedex.data.remote.api.PokemonApi
import com.techmania.pokedex.data.remote.mapper.toDomain
import com.techmania.pokedex.domain.model.Pokemon
import com.techmania.pokedex.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PokemonRepositoryImpl(
    private val api: PokemonApi,
    private val dao: PokemonDao
) : PokemonRepository {

    override suspend fun getPokemons(limit: Int, offset: Int): List<Pokemon>{
        val response= api.getPokemonList(limit, offset)
        return response.results.map{ entry ->
            val id= entry.url.trimEnd('/').split('/').last().toInt()
            getPokemonDetail(id)
        }
    }

    override suspend fun getPokemonDetail(id: Int): Pokemon{
        val detailDto= api.getPokemonDetail(id)
        return detailDto.toDomain()
    }

    override fun getFavoritePokemons() : Flow<List<Pokemon>> {
        return dao.getFavoritePokemons().map { entities ->
            entities.map{it.toDomain() }
        }
    }

    override suspend fun addFavorite(pokemon: Pokemon){
        dao.insertFavorite(pokemon.toEntity())
    }

    override suspend fun removeFavorite(id: Int){
        dao.deleteFavoriteById(id)
    }

    override fun isFavorite(id: Int): Flow<Boolean> {
        return dao.isFavorite(id)
    }

}