package com.example.gamevault.domain.repository

import com.example.gamevault.domain.model.Game
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun getGames(): List<Game>
    suspend fun searchGames(query: String): List<Game>
    suspend fun getGameById(id: Int): Game?
    fun getFavoriteGames(): Flow<List<Game>>
    fun observeFavoriteById(id: Int): Flow<Game?>
    suspend fun toggleFavorite(game: Game)
    suspend fun updateGameTracking(id: Int, status: String, rating: Int, note: String)
}