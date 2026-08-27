package com.techmania.pokedex.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techmania.pokedex.di.AppContainer
import com.techmania.pokedex.domain.model.Pokemon
import com.techmania.pokedex.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase = AppContainer.toggleFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FavoritesState())
    val state: StateFlow<FavoritesState> = _state.asStateFlow()

    init {
        loadFavorites()
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                // Nombre corregido según la interfaz PokemonRepository
                AppContainer.pokemonRepository.getFavoritePokemons().collect { favoritesList ->
                    _state.update { currentState ->
                        currentState.copy(isLoading = false, favorites = favoritesList)
                    }
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(isLoading = false, error = e.localizedMessage ?: "Error al cargar favoritos")
                }
            }
        }
    }

    fun removeFavorite(pokemon: Pokemon) {
        viewModelScope.launch {
            toggleFavoriteUseCase(pokemon)
        }
    }
}