package com.example.rpg_sim.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "players")
data class PlayerEntity(
    @PrimaryKey val id: String = "local",
    val name: String,
    val clazz: String,
    val portraitId: String,
    val level: Int,
    val xp: Int,
    val gold: Int,
    val diamonds: Int
)