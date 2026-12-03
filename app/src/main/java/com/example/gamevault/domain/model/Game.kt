package com.example.gamevault.domain.model

data class Game(
    val id: Int,
    val title: String,
    val thumbnail: String,
    val shortDescription: String,
    val genre: String,
    val platform: String,
    val publisher: String,
    val developer: String,
    val releaseDate: String,
    val isFavorite: Boolean = false,
    val status: String = "В планах",
    val userRating: Int = 0,
    val userNote: String = ""
)