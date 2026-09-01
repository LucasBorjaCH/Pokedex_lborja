package com.techmania.pokedex.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techmania.pokedex.domain.usecase.GetPokemonDetailUseCase
import com.techmania.pokedex.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PokemonDetailViewModel(
    private val getPokemonDetailUseCase: GetPokemonDetailUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PokemonDetailState())
    val state: StateFlow<PokemonDetailState> = _state.asStateFlow()

    // Único punto de entrada de acciones del usuario
    fun onIntent(intent: PokemonDetailIntent) {
        when (intent) {
            is PokemonDetailIntent.LoadDetail -> loadPokemonDetail(intent.pokemonId)
            is PokemonDetailIntent.ToggleFavorite -> toggleFavorite()
        }
    }

    private fun loadPokemonDetail(pokemonId: Int) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            getPokemonDetailUseCase(pokemonId)
                .onSuccess { pokemon ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            pokemon = pokemon,
                            isFavorite = pokemon.isFavorite
                        )
                    }
                }
                .onFailure { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = error.localizedMessage ?: "Error al cargar el detalle del Pokémon"
                        )
                    }
                }
        }
    }

    private fun toggleFavorite() {
        val currentPokemon = _state.value.pokemon ?: return
        viewModelScope.launch {
            val newStatus = !currentPokemon.isFavorite
            toggleFavoriteUseCase(currentPokemon)
            _state.update {
                it.copy(
                    isFavorite = newStatus,
                    pokemon = currentPokemon.copy(isFavorite = newStatus)
                )
            }
        }
    }
}