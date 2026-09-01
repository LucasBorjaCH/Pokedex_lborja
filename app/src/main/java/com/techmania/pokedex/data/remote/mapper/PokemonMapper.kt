package com.techmania.pokedex.data.remote.mapper

import com.techmania.pokedex.data.remote.dto.PokemonDetailDto
import com.techmania.pokedex.domain.model.Pokemon
import kotlin.collections.find

fun PokemonDetailDto.toDomain(isFavorite: Boolean = false): Pokemon {
    val hpStat = stats.find { it.stat.name == "hp" }?.baseStat ?: 0
    val attackStat = stats.find { it.stat.name == "attack" }?.baseStat ?: 0
    val defenseStat = stats.find { it.stat.name == "defense" }?.baseStat ?: 0
    val speedStat = stats.find { it.stat.name == "speed" }?.baseStat ?: 0

    return Pokemon(
        id = id,
        name = name,
        imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png",
        types = types.map { it.type.name },
        isFavorite = isFavorite,
        height = height,
        weight = weight,
        hp = hpStat,
        attack = attackStat,
        defense = defenseStat,
        speed = speedStat,

        moves = moves.take(15).map {moveSlot ->
            moveSlot.move.name.replace("-", " ").replaceFirstChar { it.uppercase() }
        }
    )
}