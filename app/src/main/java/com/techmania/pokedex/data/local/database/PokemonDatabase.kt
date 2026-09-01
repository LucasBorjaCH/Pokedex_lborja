package com.techmania.pokedex.data.local.database

import android.content.Context
// IMPORTS DE ROOM 3
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import com.techmania.pokedex.data.local.dao.PokemonDao
import com.techmania.pokedex.data.local.entity.PokemonEntity

@Database(entities = [PokemonEntity::class], version = 1, exportSchema = false)
abstract class PokemonDatabase : RoomDatabase() {
    abstract fun pokemonDao(): PokemonDao

    companion object {
        @Volatile
        private var INSTANCE: PokemonDatabase? = null

        fun getDatabase(context: Context): PokemonDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PokemonDatabase::class.java,
                    "pokemon_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}