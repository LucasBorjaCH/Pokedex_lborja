package com.techmania.pokedex.presentation.navigation

import com.techmania.pokedex.R

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val iconRes: Int
) {
    data object Pokemon : BottomNavItem("pokemon_list_tab", "Pokémon", R.drawable.ic_nav_generations)
    data object Favorites : BottomNavItem("favorites_tab", "Favoritos", R.drawable.ic_nav_discs)
}