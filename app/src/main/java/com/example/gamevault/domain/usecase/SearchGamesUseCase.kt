package com.example.gamevault.domain.usecase

import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.repository.GameRepository
import javax.inject.Inject

class SearchGamesUseCase @Inject constructor(
    private val repository: GameRepository
) {
    suspend operator fun invoke(query: String): List<Game> {
        if (query.isBlank()) return repository.getGames()
        return repository.searchGames(query)
    }
}