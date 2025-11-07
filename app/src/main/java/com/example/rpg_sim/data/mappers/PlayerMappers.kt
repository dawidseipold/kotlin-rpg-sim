package com.example.rpg_sim.data.mappers

import com.example.rpg_sim.data.local.entity.PlayerEntity
import com.example.rpg_sim.domain.model.Appearance
import com.example.rpg_sim.domain.model.Player
import com.example.rpg_sim.domain.model.PlayerClass

fun PlayerEntity.toDomain() = Player(
    id = id,
    name = name,
    clazz = PlayerClass.valueOf(clazz),
    appearance = Appearance(portraitId),
    level = level,
    xp = xp,
    gold = gold,
    diamonds = diamonds
)

fun Player.toEntity() = PlayerEntity(
    id = id,
    name = name,
    clazz = clazz.name,
    portraitId = appearance.portraitId,
    level = level,
    xp = xp,
    gold = gold,
    diamonds = diamonds
)