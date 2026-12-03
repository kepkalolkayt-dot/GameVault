package com.example.gamevault.ui.screens.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamevault.domain.model.Game
import com.example.gamevault.domain.usecase.GetGameDetailsUseCase
import com.example.gamevault.domain.usecase.ObserveFavoriteGameUseCase
import com.example.gamevault.domain.usecase.ToggleFavoriteUseCase
import com.example.gamevault.domain.usecase.UpdateGameTrackingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DetailsUiState(
    val game: Game? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val statusInput: String = "В планах",
    val ratingInput: Int = 0,
    val noteInput: String = "",
    val isTrackingSaved: Boolean = false
)

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getGameDetailsUseCase: GetGameDetailsUseCase,
    private val observeFavoriteGameUseCase: ObserveFavoriteGameUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val updateGameTrackingUseCase: UpdateGameTrackingUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val gameId: Int = savedStateHandle.get<Int>("gameId") ?: 0

    private val _uiState = MutableStateFlow(DetailsUiState())
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    init {
        loadGameDetails()
        observeFavoriteStatus()
    }

    fun loadGameDetails() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val game = getGameDetailsUseCase(gameId)
                if (game != null) {
                    _uiState.update {
                        it.copy(
                            game = game,
                            isLoading = false,
                            statusInput = game.status,
                            ratingInput = game.userRating,
                            noteInput = game.userNote
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(isLoading = false, error = "Информация об игре не найдена")
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Не удалось загрузить описание игры"
                    )
                }
            }
        }
    }

    private fun observeFavoriteStatus() {
        viewModelScope.launch {
            observeFavoriteGameUseCase(gameId).collect { favoriteGame ->
                _uiState.update { state ->
                    val currentGame = state.game ?: return@update state
                    if (favoriteGame != null) {
                        state.copy(
                            game = currentGame.copy(
                                isFavorite = true,
                                status = favoriteGame.status,
                                userRating = favoriteGame.userRating,
                                userNote = favoriteGame.userNote
                            ),
                            statusInput = favoriteGame.status,
                            ratingInput = favoriteGame.userRating,
                            noteInput = favoriteGame.userNote
                        )
                    } else {
                        state.copy(
                            game = currentGame.copy(isFavorite = false),
                            isTrackingSaved = false
                        )
                    }
                }
            }
        }
    }

    fun onToggleFavorite() {
        val currentState = _uiState.value
        val currentGame = currentState.game ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(
                currentGame.copy(
                    status = currentState.statusInput,
                    userRating = currentState.ratingInput,
                    userNote = currentState.noteInput
                )
            )
        }
    }

    fun onStatusSelected(status: String) {
        _uiState.update { it.copy(statusInput = status, isTrackingSaved = false) }
    }

    fun onRatingSelected(rating: Int) {
        _uiState.update { it.copy(ratingInput = rating, isTrackingSaved = false) }
    }

    fun onNoteChanged(note: String) {
        _uiState.update { it.copy(noteInput = note, isTrackingSaved = false) }
    }

    fun onSaveTracking() {
        val state = _uiState.value
        if (state.game?.isFavorite != true) return
        viewModelScope.launch {
            updateGameTrackingUseCase(
                id = gameId,
                status = state.statusInput,
                rating = state.ratingInput,
                note = state.noteInput.trim()
            )
            _uiState.update { it.copy(isTrackingSaved = true) }
        }
    }
}