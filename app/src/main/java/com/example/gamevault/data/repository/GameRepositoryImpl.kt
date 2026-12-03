package com.example.gamevault.data.repository

import com.example.gamevault.data.remote.FreeToGameApi
import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.repository.GameRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GameRepositoryImpl @Inject constructor(
    private val api: FreeToGameApi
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
        return try {
            api.getGameById(id).toDomain()
        } catch (e: Exception) {
            cachedGames.find { it.id == id }
        }
    }
}