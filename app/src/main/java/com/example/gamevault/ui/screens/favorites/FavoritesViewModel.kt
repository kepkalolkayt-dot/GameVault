package com.example.gamevault.ui.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.usecase.GetFavoriteGamesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class FavoritesUiState(
    val games: List<Game> = emptyList(),
    val selectedStatus: String = "Все",
    val totalCount: Int = 0
)

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    getFavoriteGamesUseCase: GetFavoriteGamesUseCase
) : ViewModel() {

    private val _selectedStatus = MutableStateFlow("Все")

    val uiState: StateFlow<FavoritesUiState> = combine(
        getFavoriteGamesUseCase(),
        _selectedStatus
    ) { favorites, status ->
        val filtered = if (status == "Все") {
            favorites
        } else {
            favorites.filter { it.status == status }
        }
        FavoritesUiState(
            games = filtered,
            selectedStatus = status,
            totalCount = favorites.size
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = FavoritesUiState()
    )

    fun onStatusFilterChange(status: String) {
        _selectedStatus.value = status
    }
}