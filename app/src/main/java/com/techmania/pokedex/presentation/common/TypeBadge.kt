package com.techmania.pokedex.presentation.common

import android.graphics.Color.alpha
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techmania.pokedex.R

@Composable
fun TypeBadge(type: String){
    val (iconRes, badgeColor) = when (type.lowercase()){
        "normal" -> R.drawable.ic_type_normal to Color(0xFFA8A77A)
        "fire" -> R.drawable.ic_type_fire to Color(0xFFEE8130)
        "water" -> R.drawable.ic_type_water to Color(0xFF6390F0)
        "electric" -> R.drawable.ic_type_electric to Color(0xFFF7D02C)
        "grass" -> R.drawable.ic_type_grass to Color(0xFF7AC74C)
        "ice" -> R.drawable.ic_type_ice to Color(0xFF96D9D6)
        "bug" -> R.drawable.ic_type_bug to Color(0xFFA6B91A)
        "dragon" -> R.drawable.ic_type_dragon to Color(0xFF6F35FC)
        "fighting" -> R.drawable.ic_type_fighting to Color(0xFFC22E28)
        "flying" -> R.drawable.ic_type_flying to Color(0xFFA98FF3)
        "ghost" -> R.drawable.ic_type_ghost to Color(0xFF735797)
        "ground" -> R.drawable.ic_type_ground to Color(0xFFE2BF65)
        "poison" -> R.drawable.ic_type_poison to Color(0xFFA33EA1)
        "psychic" -> R.drawable.ic_type_psychic to Color(0xFFF95587)
        "rock" -> R.drawable.ic_type_rock to Color(0xFFB6A136)
        "steel" -> R.drawable.ic_type_steel to Color(0xFFB7B7CE)
        "dark" -> R.drawable.ic_type_dark to Color(0xFF705746)
        "fairy" -> R.drawable.ic_type_fairy to Color(0xFFD685AD)
        else -> R.drawable.ic_type_normal to Color(0xFF777777)
    }

    Surface(
        shape= RoundedCornerShape(16.dp),
        color = badgeColor.copy(alpha=0.3f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical= 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = type,
                modifier = Modifier.size(18.dp)
            )

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = type.replaceFirstChar { it.uppercase() },
                color = Color.White,
                fontSize = 12.sp
            )
        }
    }
}