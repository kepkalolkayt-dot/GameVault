package com.example.gamevault.domain.usecase

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GameUseCasesTest {

    private lateinit var repository: FakeGameRepository
    private lateinit var getGamesUseCase: GetGamesUseCase
    private lateinit var searchGamesUseCase: SearchGamesUseCase
    private lateinit var getGameDetailsUseCase: GetGameDetailsUseCase
    private lateinit var toggleFavoriteUseCase: ToggleFavoriteUseCase
    private lateinit var updateGameTrackingUseCase: UpdateGameTrackingUseCase

    @Before
    fun setUp() {
        repository = FakeGameRepository()
        getGamesUseCase = GetGamesUseCase(repository)
        searchGamesUseCase = SearchGamesUseCase(repository)
        getGameDetailsUseCase = GetGameDetailsUseCase(repository)
        toggleFavoriteUseCase = ToggleFavoriteUseCase(repository)
        updateGameTrackingUseCase = UpdateGameTrackingUseCase(repository)
    }

    @Test
    fun `getGames returns full list of games`() = runBlocking {
        val games = getGamesUseCase()
        assertEquals(3, games.size)
        assertEquals("Valorant", games.first().title)
    }

    @Test
    fun `searchGames filters by title and genre ignoring case`() = runBlocking {
        val byTitle = searchGamesUseCase("genshin")
        assertEquals(1, byTitle.size)
        assertEquals("Genshin Impact", byTitle.first().title)

        val byGenre = searchGamesUseCase("SHOOTER")
        assertEquals(2, byGenre.size)
    }

    @Test
    fun `getGameDetails returns game when id exists and null otherwise`() = runBlocking {
        val existing = getGameDetailsUseCase(2)
        assertNotNull(existing)
        assertEquals("HoYoverse", existing?.developer)

        val missing = getGameDetailsUseCase(999)
        assertNull(missing)
    }

    @Test
    fun `toggleFavorite adds and removes game from favorites`() = runBlocking {
        val game = getGamesUseCase().first()

        toggleFavoriteUseCase(game)
        val afterAdd = repository.getFavoriteGames().first()
        assertEquals(1, afterAdd.size)
        assertTrue(afterAdd.first().isFavorite)

        toggleFavoriteUseCase(game)
        val afterRemove = repository.getFavoriteGames().first()
        assertTrue(afterRemove.isEmpty())
    }

    @Test
    fun `updateGameTracking saves status rating and note`() = runBlocking {
        val game = getGamesUseCase().first()
        toggleFavoriteUseCase(game)

        updateGameTrackingUseCase(
            id = game.id,
            status = "Пройдено",
            rating = 5,
            note = "Отличный шутер"
        )

        val updated = getGameDetailsUseCase(game.id)
        assertNotNull(updated)
        assertFalse(updated?.status.isNullOrBlank())
        assertEquals("Пройдено", updated?.status)
        assertEquals(5, updated?.userRating)
        assertEquals("Отличный шутер", updated?.userNote)
    }
}