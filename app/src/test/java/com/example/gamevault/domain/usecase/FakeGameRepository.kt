package com.example.gamevault.domain.usecase

import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.repository.GameRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeGameRepository : GameRepository {

    private val remoteGames = listOf(
        Game(
            id = 1,
            title = "Valorant",
            thumbnail = "https://example.com/valorant.jpg",
            shortDescription = "Тактический шутер 5 на 5",
            genre = "Shooter",
            platform = "PC (Windows)",
            publisher = "Riot Games",
            developer = "Riot Games",
            releaseDate = "2020-06-02"
        ),
        Game(
            id = 2,
            title = "Genshin Impact",
            thumbnail = "https://example.com/genshin.jpg",
            shortDescription = "Приключенческая ролевая игра в открытом мире",
            genre = "Action RPG",
            platform = "PC (Windows)",
            publisher = "HoYoverse",
            developer = "HoYoverse",
            releaseDate = "2020-09-28"
        ),
        Game(
            id = 3,
            title = "Warframe",
            thumbnail = "https://example.com/warframe.jpg",
            shortDescription = "Кооперативный научно-фантастический экшен",
            genre = "Shooter",
            platform = "PC (Windows)",
            publisher = "Digital Extremes",
            developer = "Digital Extremes",
            releaseDate = "2013-03-25"
        )
    )

    private val favoritesFlow = MutableStateFlow<List<Game>>(emptyList())

    override suspend fun getGames(): List<Game> = remoteGames

    override suspend fun searchGames(query: String): List<Game> {
        return remoteGames.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.genre.contains(query, ignoreCase = true)
        }
    }

    override suspend fun getGameById(id: Int): Game? {
        val favorite = favoritesFlow.value.find { it.id == id }
        return favorite ?: remoteGames.find { it.id == id }
    }

    override fun getFavoriteGames(): Flow<List<Game>> = favoritesFlow

    override fun observeFavoriteById(id: Int): Flow<Game?> {
        return favoritesFlow.map { list -> list.find { it.id == id } }
    }

    override suspend fun toggleFavorite(game: Game) {
        val current = favoritesFlow.value.toMutableList()
        val index = current.indexOfFirst { it.id == game.id }
        if (index >= 0) {
            current.removeAt(index)
        } else {
            current.add(game.copy(isFavorite = true))
        }
        favoritesFlow.value = current
    }

    override suspend fun updateGameTracking(id: Int, status: String, rating: Int, note: String) {
        favoritesFlow.value = favoritesFlow.value.map { game ->
            if (game.id == id) {
                game.copy(status = status, userRating = rating, userNote = note)
            } else {
                game
            }
        }
    }
}