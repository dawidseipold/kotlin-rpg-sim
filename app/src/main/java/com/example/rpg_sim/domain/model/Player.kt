package com.example.rpg_sim.domain.model

data class Player(
    val id: String = "local",
    val name: String,
    val clazz: PlayerClass,
    val appearance: Appearance,
    val level: Int = 1,
    val xp: Int = 0,
    val gold: Int = 0,
    val diamonds: Int = 0
)

enum class PlayerClass { WARRIOR, MAGE, ARCHER }

data class Appearance(
    val portraitId: String
)