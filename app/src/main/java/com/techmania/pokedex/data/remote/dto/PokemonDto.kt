package com.techmania.pokedex.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PokemonListResponseDto(
    @SerializedName("results") val results: List<PokemonListEntryDto>
)

data class PokemonListEntryDto(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String
)

data class PokemonDetailDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("height") val height: Int,
    @SerializedName("weight") val weight: Int,
    @SerializedName("types") val types: List<TypeSlotDto>
)

data class TypeSlotDto(
    @SerializedName("type") val type: TypeDto
)

data class TypeDto(
    @SerializedName("name") val name: String
)

