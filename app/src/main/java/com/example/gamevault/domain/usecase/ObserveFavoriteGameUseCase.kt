package com.example.gamevault.domain.usecase

import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.repository.GameRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveFavoriteGameUseCase @Inject constructor(
    private val repository: GameRepository
) {
    operator fun invoke(id: Int): Flow<Game?> {
        return repository.observeFavoriteById(id)
    }
}