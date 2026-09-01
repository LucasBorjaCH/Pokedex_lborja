package com.techmania.pokedex.presentation.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.techmania.pokedex.presentation.common.TypeBadge

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonDetailScreen(
    state: PokemonDetailState,
    onIntent: (PokemonDetailIntent) -> Unit,
    onBackClick: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }
    var showMovesSheet by remember { mutableStateOf(false) }
    var showEvolutionsSheet by remember { mutableStateOf(false) }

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
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = state.pokemon?.name?.replaceFirstChar { it.uppercase() } ?: "Detalle",
                            color = Color.White
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Volver",
                                tint = Color.White
                            )
                        }
                    },
                    actions = {
                        if (state.pokemon != null) {
                            // Botón de Favorito
                            IconButton(onClick = { onIntent(PokemonDetailIntent.ToggleFavorite) }) {
                                Icon(
                                    imageVector = if (state.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Favorito",
                                    tint = if (state.isFavorite) Color.Red else Color.Gray
                                )
                            }

                            // 👈 DropdownMenu para Opciones Extra por cada Pokemon
                            Box {
                                IconButton(onClick = { showMenu = !showMenu }) {
                                    Icon(
                                        imageVector = Icons.Default.MoreVert,
                                        contentDescription = "Opciones",
                                        tint = Color.White
                                    )
                                }
                                DropdownMenu(
                                    expanded = showMenu,
                                    onDismissRequest = { showMenu = false },
                                    modifier = Modifier.background(Color(0xFF1E293B))
                                ) {
                                    DropdownMenuItem(
                                        text = { Text("Movimientos", color = Color.White) },
                                        onClick = {
                                            showMenu = false
                                            showMovesSheet = true
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text("Evoluciones", color = Color.Gray) }, // Lo implementaremos en el siguiente paso
                                        onClick = {
                                            showMenu = false
                                            showEvolutionsSheet= true //abre el panel de evoluciones
                                        }
                                    )
                                }
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(color = Color(0xFF60A5FA))
                } else if (state.error != null) {
                    Text(text = state.error, color = MaterialTheme.colorScheme.error)
                } else if (state.pokemon != null) {
                    val pokemon = state.pokemon
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        AsyncImage(
                            model = pokemon.imageUrl,
                            contentDescription = pokemon.name,
                            modifier = Modifier.size(200.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "#${pokemon.id.toString().padStart(3, '0')}",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.Gray
                        )
                        Text(
                            text = pokemon.name.replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.headlineLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // Generación
                        Surface(
                            color = Color(0xFF334155),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(
                                text = "Gen I (Kanto)",
                                color = Color(0xFF94A3B8),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelMedium
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Tipos
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            pokemon.types.forEach { type -> TypeBadge(type = type) }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Altura y Peso
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xFF0F172A).copy(alpha = 0.6f))
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            InfoItem(title = "Altura", value = "${pokemon.height} m")
                            InfoItem(title = "Peso", value = "${pokemon.weight} kg")
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Estadísticas Base
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A).copy(alpha = 0.6f)),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "Estadísticas Base",
                                    color = Color.White,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                StatBar(label = "HP", value = pokemon.hp, max = 255, color = Color(0xFFEF4444))
                                StatBar(label = "Ataque", value = pokemon.attack, max = 190, color = Color(0xFFF97316))
                                StatBar(label = "Defensa", value = pokemon.defense, max = 230, color = Color(0xFFEAB308))
                                StatBar(label = "Velocidad", value = pokemon.speed, max = 180, color = Color(0xFF3B82F6))
                            }
                        }
                    }
                }
            }

            // 👈 Panel Inferior Desplegable para Mostrar los Movimientos
            if (showMovesSheet && state.pokemon != null) {
                ModalBottomSheet(
                    onDismissRequest = { showMovesSheet = false },
                    containerColor = Color(0xFF0F172A)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Movimientos de ${state.pokemon.name.replaceFirstChar { it.uppercase() }}",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.heightIn(max = 400.dp)
                        ) {
                            items(state.pokemon.moves) { moveName ->
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E293B)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = moveName,
                                        color = Color(0xFF60A5FA),
                                        modifier = Modifier.padding(12.dp),
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 👈 Panel Inferior Desplegable para Mostrar las Evoluciones
            if (showEvolutionsSheet && state.pokemon != null) {
                ModalBottomSheet(
                    onDismissRequest = { showEvolutionsSheet = false },
                    containerColor = Color(0xFF0F172A)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Cadena Evolutiva",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 20.dp)
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 24.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            state.pokemon.evolutions.forEachIndexed { index, evo ->
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    AsyncImage(
                                        model = evo.imageUrl,
                                        contentDescription = evo.name,
                                        modifier = Modifier.size(80.dp)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "#${evo.id.toString().padStart(3, '0')}",
                                        color = Color.Gray,
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }

                                if (index < state.pokemon.evolutions.size - 1) {
                                    Text(
                                        text = "➔",
                                        color = Color(0xFF60A5FA),
                                        style = MaterialTheme.typography.headlineMedium
                                    )
                                }
                            }
                        }
                    }
                }
            }

        }
    }
}

@Composable
fun InfoItem(title: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = title, color = Color.Gray, style = MaterialTheme.typography.labelMedium)
        Text(text = value, color = Color.White, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun StatBar(label: String, value: Int, max: Int, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = Color.Gray, modifier = Modifier.weight(1f))
        Text(text = value.toString(), color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.width(36.dp))
        LinearProgressIndicator(
            progress = { (value.toFloat() / max.toFloat()).coerceIn(0f, 1f) },
            modifier = Modifier
                .weight(2.5f)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = Color(0xFF334155)
        )
    }
}