package com.example.gamevault.ui.screens.catalog

import com.example.gamevault.domain.model.Game

data class CatalogUiState(
    val games: List<Game> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)