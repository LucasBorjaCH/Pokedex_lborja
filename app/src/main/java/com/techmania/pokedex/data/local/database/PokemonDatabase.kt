package com.techmania.pokedex.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.techmania.pokedex.data.local.dao.PokemonDao
import com.techmania.pokedex.data.local.entity.PokemonEntity

@Database(entities= [PokemonEntity::class], version= 1, exportSchema = false)
abstract class PokemonDatabase : RoomDatabase(){
    abstract fun pokemonDao(): PokemonDao
}