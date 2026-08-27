package com.techmania.pokedex.di

import android.content.Context
import com.techmania.pokedex.data.local.dao.PokemonDao
import com.techmania.pokedex.data.local.entity.PokemonEntity
import com.techmania.pokedex.data.remote.api.PokemonApi
import com.techmania.pokedex.data.repository.PokemonRepositoryImpl
import com.techmania.pokedex.domain.repository.PokemonRepository
import com.techmania.pokedex.domain.usecase.GetPokemonsUseCase
import com.techmania.pokedex.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppContainer {

    private lateinit var applicationContext: Context

    fun init(context: Context) {
        applicationContext = context.applicationContext
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(PokemonApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val pokemonApi: PokemonApi by lazy {
        retrofit.create(PokemonApi::class.java)
    }

    // DAO Fake en memoria sin generar Room de fondo
    private val fakePokemonDao = object : PokemonDao {
        override fun getFavoritePokemons(): Flow<List<PokemonEntity>> = flowOf(emptyList())
        override suspend fun insertFavorite(pokemon: PokemonEntity) {}
        override suspend fun deleteFavoriteById(id: Int) {}
        override fun isFavorite(id: Int): Flow<Boolean> = flowOf(false)
    }

    val pokemonRepository: PokemonRepository by lazy {
        PokemonRepositoryImpl(pokemonApi, fakePokemonDao)
    }

    val getPokemonsUseCase by lazy { GetPokemonsUseCase(pokemonRepository) }
    val toggleFavoriteUseCase by lazy { ToggleFavoriteUseCase(pokemonRepository) }
}