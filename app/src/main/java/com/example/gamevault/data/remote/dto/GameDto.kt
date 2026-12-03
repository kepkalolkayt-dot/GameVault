package com.example.gamevault.data.remote.dto

import com.example.gamevault.domain.model.Game
import com.google.gson.annotations.SerializedName

data class GameDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("thumbnail")
    val thumbnail: String,
    @SerializedName("short_description")
    val shortDescription: String,
    @SerializedName("description")
    val description: String? = null,
    @SerializedName("genre")
    val genre: String,
    @SerializedName("platform")
    val platform: String,
    @SerializedName("publisher")
    val publisher: String,
    @SerializedName("developer")
    val developer: String,
    @SerializedName("release_date")
    val releaseDate: String
) {
    fun toDomain(): Game {
        return Game(
            id = id,
            title = title,
            thumbnail = thumbnail,
            shortDescription = description ?: shortDescription,
            genre = genre,
            platform = platform,
            publisher = publisher,
            developer = developer,
            releaseDate = releaseDate
        )
    }
}