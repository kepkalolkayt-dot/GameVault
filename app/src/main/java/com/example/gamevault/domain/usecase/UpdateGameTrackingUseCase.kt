package com.example.gamevault.domain.usecase

import com.example.gamevault.domain.repository.GameRepository
import javax.inject.Inject

class UpdateGameTrackingUseCase @Inject constructor(
    private val repository: GameRepository
) {
    suspend operator fun invoke(id: Int, status: String, rating: Int, note: String) {
        repository.updateGameTracking(id, status, rating, note)
    }
}