package com.techmania.pokedex.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.techmania.pokedex.presentation.navigation.BottomNavItem
import com.techmania.pokedex.ui.theme.PokedexTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.techmania.pokedex.presentation.pokemon.PokemonListScreen
import com.techmania.pokedex.presentation.pokemon.PokemonListViewModel

@Composable
fun HomeScreen(
    onPokemonClick: (Int) -> Unit
) {
    val bottomNavController = rememberNavController()

    // Fondo degradado unificado para toda la pantalla principal
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1E293B),
                        Color(0xFF0F172A),
                        Color(0xFF020617)
                    )
                )
            )
    ) {
        Scaffold(
            containerColor = Color.Transparent, // Permite ver el fondo degradado
            bottomBar = {
                PokedexBottomBar(navController = bottomNavController)
            }
        ) { innerPadding ->
            NavHost(
                navController = bottomNavController,
                startDestination = BottomNavItem.Pokemon.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(BottomNavItem.Pokemon.route) {
                    // 1. Obtenemos el ViewModel
                    val viewModel: PokemonListViewModel = viewModel()

                    // 2. Observamos el estado reactivo MVI
                    val state by viewModel.state.collectAsState()

                    // 3. Renderizamos la pantalla enviando Estado, Intents y Callbacks
                    PokemonListScreen(
                        state = state,
                        onIntent = viewModel::onIntent,
                        onPokemonClick = onPokemonClick
                    )
                }

                composable(BottomNavItem.Favorites.route) {
                    val favoritesViewModel: com.techmania.pokedex.presentation.favorites.FavoritesViewModel = viewModel()
                    val favoritesState by favoritesViewModel.state.collectAsState()

                    com.techmania.pokedex.presentation.favorites.FavoritesScreen(
                        state = favoritesState,
                        onRemoveFavorite = favoritesViewModel::removeFavorite,
                        onPokemonClick = onPokemonClick
                    )
                }
            }
        }
    }
}

@Composable
fun PokedexBottomBar(navController: NavHostController) {
    val items = listOf(
        BottomNavItem.Pokemon,
        BottomNavItem.Favorites
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = Color(0xCC0F172A) // Color con transparencia para efecto glass
    ) {
        items.forEach { item ->
            val isSelected = currentRoute == item.route
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(id = item.iconRes),
                        contentDescription = item.title,
                        modifier = Modifier.size(24.dp),
                        tint = Color.Unspecified
                    )
                },
                label = {
                    Text(
                        text = item.title,
                        color = if (isSelected) Color(0xFF60A5FA) else Color.Gray
                    )
                },
                selected = isSelected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color(0xFF1E293B)
                )
            )
        }
    }
}

@Preview(showBackground = true, name = "Home Preview")
@Composable
fun HomeScreenPreview() {
    PokedexTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF1E293B),
                            Color(0xFF0F172A),
                            Color(0xFF020617)
                        )
                    )
                )
        ) {
            Scaffold(
                containerColor = Color.Transparent,
                bottomBar = {
                    PokedexBottomBar(navController = rememberNavController())
                }
            ) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}