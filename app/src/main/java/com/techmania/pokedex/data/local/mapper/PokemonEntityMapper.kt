package com.techmania.pokedex.data.local.mapper

import com.techmania.pokedex.data.local.entity.PokemonEntity
import com.techmania.pokedex.domain.model.Pokemon

fun Pokemon.toEntity(): PokemonEntity{
    return PokemonEntity(
        id = id,
        name = name,
        imageUrl= imageUrl,
        types= types.joinToString(","),
        height=height,
        weight= weight
    )
}

fun PokemonEntity.toDomain(): Pokemon {
    return Pokemon(
        id = id,
        name = name,
        imageUrl= imageUrl,
        types = if (types.isEmpty()) emptyList() else types.split(","),
        height = height,
        weight = weight,
        isFavorite = true
    )
}