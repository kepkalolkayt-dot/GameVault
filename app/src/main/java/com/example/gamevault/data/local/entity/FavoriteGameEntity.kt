package com.example.gamevault.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.gamevault.domain.model.Game

@Entity(tableName = "favorite_games")
data class FavoriteGameEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val thumbnail: String,
    val shortDescription: String,
    val genre: String,
    val platform: String,
    val publisher: String,
    val developer: String,
    val releaseDate: String,
    val status: String = "В планах",
    val userRating: Int = 0,
    val userNote: String = ""
) {
    fun toDomain(): Game {
        return Game(
            id = id,
            title = title,
            thumbnail = thumbnail,
            shortDescription = shortDescription,
            genre = genre,
            platform = platform,
            publisher = publisher,
            developer = developer,
            releaseDate = releaseDate,
            isFavorite = true,
            status = status,
            userRating = userRating,
            userNote = userNote
        )
    }
}

fun Game.toFavoriteEntity(): FavoriteGameEntity {
    return FavoriteGameEntity(
        id = id,
        title = title,
        thumbnail = thumbnail,
        shortDescription = shortDescription,
        genre = genre,
        platform = platform,
        publisher = publisher,
        developer = developer,
        releaseDate = releaseDate,
        status = status,
        userRating = userRating,
        userNote = userNote
    )
}