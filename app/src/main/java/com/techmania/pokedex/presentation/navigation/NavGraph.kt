package com.techmania.pokedex.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.techmania.pokedex.presentation.home.HomeScreen
import com.techmania.pokedex.presentation.login.LoginScreen
import com.techmania.pokedex.presentation.login.LoginViewModel

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(route = Screen.Login.route) {
            val viewModel: LoginViewModel = viewModel()
            val state by viewModel.state.collectAsState()

            LoginScreen(
                state = state,
                onIntent = viewModel::onIntent,
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(route = Screen.Home.route) {
            HomeScreen(
                onPokemonClick = {pokemonId ->
                    navController.navigate(Screen.Detail.createRoute(pokemonId))
                }
            )
        }
    }
}