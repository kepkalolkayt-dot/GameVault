package com.example.gamevault.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.gamevault.data.local.dao.FavoriteGameDao
import com.example.gamevault.data.local.entity.FavoriteGameEntity

@Database(
    entities = [FavoriteGameEntity::class],
    version = 1,
    exportSchema = false
)
abstract class GameDatabase : RoomDatabase() {
    abstract fun favoriteGameDao(): FavoriteGameDao
}