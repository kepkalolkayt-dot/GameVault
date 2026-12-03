package com.example.gamevault.domain.usecase

import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.repository.GameRepository
import javax.inject.Inject

class GetGamesUseCase @Inject constructor(
    private val repository: GameRepository
) {
    suspend operator fun invoke(): List<Game> {
        return repository.getGames()
    }
}