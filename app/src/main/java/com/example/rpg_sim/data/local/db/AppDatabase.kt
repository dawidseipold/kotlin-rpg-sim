package com.example.rpg_sim.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.rpg_sim.data.local.dao.PlayerDao
import com.example.rpg_sim.data.local.entity.PlayerEntity

@Database(
    entities = [PlayerEntity::class],
    version = 1,
    exportSchema = false
)

abstract class AppDatabase : RoomDatabase() {
    abstract fun playerDao(): PlayerDao
}