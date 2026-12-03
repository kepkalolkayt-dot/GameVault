package com.example.gamevault.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.gamevault.data.local.entity.FavoriteGameEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteGameDao {

    @Query("SELECT * FROM favorite_games ORDER BY title ASC")
    fun getAllFavorites(): Flow<List<FavoriteGameEntity>>

    @Query("SELECT * FROM favorite_games WHERE id = :id LIMIT 1")
    suspend fun getFavoriteById(id: Int): FavoriteGameEntity?

    @Query("SELECT * FROM favorite_games WHERE id = :id LIMIT 1")
    fun observeFavoriteById(id: Int): Flow<FavoriteGameEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(game: FavoriteGameEntity)

    @Query("DELETE FROM favorite_games WHERE id = :id")
    suspend fun deleteFavoriteById(id: Int)

    @Query("UPDATE favorite_games SET status = :status, userRating = :rating, userNote = :note WHERE id = :id")
    suspend fun updateTracking(id: Int, status: String, rating: Int, note: String)
}