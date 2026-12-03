package com.example.gamevault.domain.usecase

import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.repository.GameRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoriteGamesUseCase @Inject constructor(
    private val repository: GameRepository
) {
    operator fun invoke(): Flow<List<Game>> {
        return repository.getFavoriteGames()
    }
}