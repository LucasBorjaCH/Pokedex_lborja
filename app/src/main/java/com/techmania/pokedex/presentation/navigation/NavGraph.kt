package com.techmania.pokedex.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.techmania.pokedex.di.AppContainer
import com.techmania.pokedex.presentation.detail.PokemonDetailIntent
import com.techmania.pokedex.presentation.detail.PokemonDetailScreen
import com.techmania.pokedex.presentation.detail.PokemonDetailViewModel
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
                onPokemonClick = { pokemonId ->
                    navController.navigate(Screen.Detail.createRoute(pokemonId))
                }
            )
        }

        composable(
            route = Screen.Detail.route, // "pokemon_detail/{pokemonId}"
            arguments = listOf(
                navArgument("pokemonId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val pokemonId = backStackEntry.arguments?.getInt("pokemonId") ?: 0

            val detailViewModel = remember {
                PokemonDetailViewModel(
                    getPokemonDetailUseCase = AppContainer.getPokemonDetailUseCase,
                    toggleFavoriteUseCase = AppContainer.toggleFavoriteUseCase
                )
            }

            LaunchedEffect(pokemonId) {
                detailViewModel.onIntent(PokemonDetailIntent.LoadDetail(pokemonId))
            }

            val state by detailViewModel.state.collectAsState()

            PokemonDetailScreen(
                state = state,
                onIntent = detailViewModel::onIntent,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}