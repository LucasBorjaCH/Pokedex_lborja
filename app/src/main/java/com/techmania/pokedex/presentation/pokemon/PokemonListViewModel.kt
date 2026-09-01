package com.techmania.pokedex.presentation.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techmania.pokedex.di.AppContainer
import com.techmania.pokedex.domain.model.Pokemon
import com.techmania.pokedex.domain.usecase.GetPokemonsUseCase
import com.techmania.pokedex.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PokemonListViewModel(
    private val getPokemonsUseCase: GetPokemonsUseCase = AppContainer.getPokemonsUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase = AppContainer.toggleFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PokemonListState())
    val state: StateFlow<PokemonListState> = _state.asStateFlow()

    init {
        onIntent(PokemonListIntent.LoadPokemons)
    }

    fun onIntent(intent: PokemonListIntent) {
        when (intent) {
            is PokemonListIntent.LoadPokemons -> loadPokemons()
            is PokemonListIntent.OnToggleFavorite -> toggleFavorite(intent.pokemon)
        }
    }

    private fun loadPokemons() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            getPokemonsUseCase(limit = 151, offset = 0)
                .onSuccess { pokemonsList ->
                    _state.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            pokemons = pokemonsList
                        )
                    }
                }
                .onFailure { throwable ->
                    _state.update { currentState ->
                        currentState.copy(
                            isLoading = false,
                            error = throwable.localizedMessage ?: "Error al cargar Pokémon"
                        )
                    }
                }
        }
    }

    private fun toggleFavorite(pokemon: Pokemon) {
        viewModelScope.launch {
            // 1. Ejecutamos el caso de uso enviando el Pokémon actual
            toggleFavoriteUseCase(pokemon)

            // 2. Invertimos el estado local en la lista para actualizar la UI
            _state.update { currentState ->
                val updatedList = currentState.pokemons.map { item ->
                    if (item.id == pokemon.id) {
                        item.copy(isFavorite = !item.isFavorite)
                    } else {
                        item
                    }
                }
                currentState.copy(pokemons = updatedList)
            }
        }
    }
}