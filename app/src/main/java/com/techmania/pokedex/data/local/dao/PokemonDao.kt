package com.techmania.pokedex.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import com.techmania.pokedex.data.local.entity.PokemonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PokemonDao {

    @Query("SELECT * FROM pokemon_favorites")
    fun getFavoritePokemons(): Flow<List<PokemonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(pokemon: PokemonEntity): Unit // 👈 Se declara : Unit explícito

    @Query("DELETE FROM pokemon_favorites WHERE id = :id")
    suspend fun deleteFavoriteById(id: Int): Unit // 👈 Se declara : Unit explícito

    @Query("SELECT EXISTS(SELECT 1 FROM pokemon_favorites WHERE id = :id)")
    fun isFavorite(id: Int): Flow<Boolean>
}