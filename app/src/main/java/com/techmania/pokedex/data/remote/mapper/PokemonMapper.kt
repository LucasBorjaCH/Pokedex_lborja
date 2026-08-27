package com.techmania.pokedex.data.remote.mapper

import com.techmania.pokedex.data.remote.dto.PokemonDetailDto
import com.techmania.pokedex.domain.model.Pokemon

fun PokemonDetailDto.toDomain(): Pokemon {
    val formattedImageUrl= "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"

    return Pokemon(
        id= this.id,
        name= this.name.replaceFirstChar {it.uppercase()},
        imageUrl = formattedImageUrl,
        types= this.types.map {it.type.name},
        height= this.height,
        weight= this.weight,
        isFavorite= false
    )
}
