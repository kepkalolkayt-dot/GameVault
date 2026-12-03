package com.example.gamevault.ui.navigation

sealed class Screen(val route: String, val title: String) {
    data object Catalog : Screen("catalog", "Каталог игр")
    data object Favorites : Screen("favorites", "Избранное")
    data object About : Screen("about", "О приложении")
    data object Details : Screen("details/{gameId}", "Детали игры") {
        fun createRoute(gameId: Int) = "details/$gameId"
    }
}