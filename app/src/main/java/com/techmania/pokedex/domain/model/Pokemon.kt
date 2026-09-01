package com.techmania.pokedex.domain.model

import androidx.compose.ui.text.font.FontWeight

data class Pokemon (
    val id: Int,
    val name: String,
    val imageUrl: String,
    val types: List<String> =emptyList(),
    val height: Int=0,
    val weight: Int =0,
    val isFavorite: Boolean= false,
    val hp: Int = 0,
    val attack: Int = 0,
    val defense: Int = 0,
    val speed: Int = 0,
    val moves: List<String> =emptyList()
){
    //Pripiedad calculada para la generacion
    val generationResId: Int
        get() = when (id){
            in 1..151 -> com.techmania.pokedex.R.drawable.ic_gen_1
            in 152..251 -> com.techmania.pokedex.R.drawable.ic_gen_2
            in 252..386 -> com.techmania.pokedex.R.drawable.ic_gen_3
            in 387..493 -> com.techmania.pokedex.R.drawable.ic_gen_4
            in 494..649 -> com.techmania.pokedex.R.drawable.ic_gen_5
            else -> com.techmania.pokedex.R.drawable.ic_gen_1
        }

    // 👈 Obtenemos los IDs de la familia evolutiva según el ID actual
    val evolutions: List<PokemonEvolution>
        get() {
            val baseId = when (id) {
                in 1..3 -> 1   // Bulbasaur line
                in 4..6 -> 4   // Charmander line
                in 7..9 -> 7   // Squirtle line
                in 10..12 -> 10 // Caterpie line
                in 13..15 -> 13 // Weedle line
                in 16..18 -> 16 // Pidgey line
                in 19..20 -> 19 // Rattata line
                in 21..22 -> 21 // Spearow line
                in 23..24 -> 23 // Ekans line
                in 25..26 -> 25 // Pikachu line
                else -> if (id % 2 == 0) id - 1 else id // Para cadenas genéricas de 2 etapas
            }

            // Generamos la lista de 2 o 3 etapas evolutivas con su imagen HD
            val count = if (id in listOf(1, 4, 7, 10, 13, 16)) 3 else 2
            return (0 until count).map { step ->
                val evoId = baseId + step
                PokemonEvolution(
                    id = evoId,
                    name = "Evolución #$evoId",
                    imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$evoId.png"
                )
            }
        }
}