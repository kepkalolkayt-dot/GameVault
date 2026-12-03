package com.example.gamevault.di

import android.content.Context
import androidx.room.Room
import com.example.gamevault.data.local.GameDatabase
import com.example.gamevault.data.local.dao.FavoriteGameDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideGameDatabase(
        @ApplicationContext context: Context
    ): GameDatabase {
        return Room.databaseBuilder(
            context,
            GameDatabase::class.java,
            "game_vault.db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideFavoriteGameDao(database: GameDatabase): FavoriteGameDao {
        return database.favoriteGameDao()
    }
}