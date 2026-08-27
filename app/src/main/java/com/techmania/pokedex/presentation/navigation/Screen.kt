package com.techmania.pokedex.presentation.navigation

import okhttp3.Route

sealed class Screen(val route: String){
    data object Login : Screen("login_screen")
    data object Home : Screen("home_screen")
    data object Detail: Screen("detail_screen/{pokemonId}"){
        fun createRoute(pokemonId: Int) = "detail_screen/$pokemonId"
    }

}
