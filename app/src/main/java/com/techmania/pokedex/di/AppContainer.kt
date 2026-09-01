package com.techmania.pokedex.di

import android.content.Context
import com.techmania.pokedex.data.local.dao.PokemonDao
import com.techmania.pokedex.data.local.database.PokemonDatabase
import com.techmania.pokedex.data.remote.api.PokemonApi
import com.techmania.pokedex.data.repository.PokemonRepositoryImpl
import com.techmania.pokedex.domain.repository.PokemonRepository
import com.techmania.pokedex.domain.usecase.GetPokemonDetailUseCase
import com.techmania.pokedex.domain.usecase.GetPokemonsUseCase
import com.techmania.pokedex.domain.usecase.ToggleFavoriteUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppContainer {

    private lateinit var applicationContext: Context

    fun init(context: Context) {
        applicationContext = context.applicationContext
    }

    private val database: PokemonDatabase by lazy {
        PokemonDatabase.getDatabase(applicationContext)
    }

    val pokemonDao: PokemonDao by lazy {
        database.pokemonDao()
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

    val pokemonRepository: PokemonRepository by lazy {
        PokemonRepositoryImpl(pokemonApi, pokemonDao)
    }

    val getPokemonsUseCase by lazy { GetPokemonsUseCase(pokemonRepository) }
    val getPokemonDetailUseCase by lazy { GetPokemonDetailUseCase(pokemonRepository) }
    val toggleFavoriteUseCase by lazy { ToggleFavoriteUseCase(pokemonRepository) }
}