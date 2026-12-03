package com.example.gamevault.domain.usecase

import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.repository.GameRepository
import javax.inject.Inject

class GetGameDetailsUseCase @Inject constructor(
    private val repository: GameRepository
) {
    suspend operator fun invoke(id: Int): Game? {
        return repository.getGameById(id)
    }
}