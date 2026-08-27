package com.techmania.pokedex.domain.model

import androidx.compose.ui.text.font.FontWeight

data class Pokemon (
    val id: Int,
    val name: String,
    val imageUrl: String,
    val types: List<String> =emptyList(),
    val height: Int=0,
    val weight: Int =0,
    val isFavorite: Boolean= false
)