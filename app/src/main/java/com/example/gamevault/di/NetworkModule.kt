package com.example.gamevault.di

import com.example.gamevault.data.local.dao.FavoriteGameDao
import com.example.gamevault.data.remote.FreeToGameApi
import com.example.gamevault.data.repository.GameRepositoryImpl
import com.example.gamevault.domain.repository.GameRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(FreeToGameApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideFreeToGameApi(retrofit: Retrofit): FreeToGameApi {
        return retrofit.create(FreeToGameApi::class.java)
    }

    @Provides
    @Singleton
    fun provideGameRepository(
        api: FreeToGameApi,
        favoriteDao: FavoriteGameDao
    ): GameRepository {
        return GameRepositoryImpl(api, favoriteDao)
    }
}