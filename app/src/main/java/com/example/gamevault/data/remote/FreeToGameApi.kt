package com.example.gamevault.data.remote

import com.example.gamevault.data.remote.dto.GameDto
import retrofit2.http.GET
import retrofit2.http.Query

interface FreeToGameApi {

    @GET("games")
    suspend fun getGames(): List<GameDto>

    @GET("game")
    suspend fun getGameById(
        @Query("id") id: Int
    ): GameDto

    companion object {
        const val BASE_URL = "https://www.freetogame.com/api/"
    }
}