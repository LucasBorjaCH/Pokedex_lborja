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
    @SerializedName("types") val types: List<TypeSlotDto>,
    @SerializedName("stats") val stats: List<StatSlotDto> = emptyList(),
    @SerializedName("moves") val moves: List<MoveSlotDto> = emptyList()
)

data class TypeSlotDto(
    @SerializedName("type") val type: TypeDto
)

data class TypeDto(
    @SerializedName("name") val name: String
)

data class StatSlotDto(
    @SerializedName("base_stat") val baseStat: Int,
    @SerializedName("stat") val stat: StatInfoDto
)

data class StatInfoDto(
    @SerializedName("name") val name: String
)

data class MoveSlotDto(
    @SerializedName("move") val move: MoveInfoDto
)

data class MoveInfoDto(
    @SerializedName("name") val name: String
)


