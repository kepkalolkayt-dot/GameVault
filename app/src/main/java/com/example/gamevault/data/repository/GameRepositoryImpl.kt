package com.example.gamevault.data.repository

import com.example.gamevault.data.local.dao.FavoriteGameDao
import com.example.gamevault.data.local.entity.toFavoriteEntity
import com.example.gamevault.data.remote.FreeToGameApi
import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.repository.GameRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameRepositoryImpl @Inject constructor(
    private val api: FreeToGameApi,
    private val favoriteDao: FavoriteGameDao
) : GameRepository {

    private var cachedGames: List<Game> = emptyList()

    override suspend fun getGames(): List<Game> {
        if (cachedGames.isEmpty()) {
            cachedGames = api.getGames().map { it.toDomain() }
        }
        return cachedGames
    }

    override suspend fun searchGames(query: String): List<Game> {
        val games = getGames()
        return games.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.genre.contains(query, ignoreCase = true)
        }
    }

    override suspend fun getGameById(id: Int): Game? {
        val remoteGame = try {
            api.getGameById(id).toDomain()
        } catch (e: Exception) {
            cachedGames.find { it.id == id }
        }
        val localFavorite = favoriteDao.getFavoriteById(id)
        return when {
            remoteGame != null && localFavorite != null -> remoteGame.copy(
                isFavorite = true,
                status = localFavorite.status,
                userRating = localFavorite.userRating,
                userNote = localFavorite.userNote
            )
            remoteGame != null -> remoteGame
            localFavorite != null -> localFavorite.toDomain()
            else -> null
        }
    }

    override fun getFavoriteGames(): Flow<List<Game>> {
        return favoriteDao.getAllFavorites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun observeFavoriteById(id: Int): Flow<Game?> {
        return favoriteDao.observeFavoriteById(id).map { entity ->
            entity?.toDomain()
        }
    }

    override suspend fun toggleFavorite(game: Game) {
        val existing = favoriteDao.getFavoriteById(game.id)
        if (existing != null) {
            favoriteDao.deleteFavoriteById(game.id)
        } else {
            favoriteDao.insertFavorite(game.toFavoriteEntity())
        }
    }

    override suspend fun updateGameTracking(id: Int, status: String, rating: Int, note: String) {
        favoriteDao.updateTracking(id, status, rating, note)
    }
}