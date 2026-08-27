package com.techmania.pokedex.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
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