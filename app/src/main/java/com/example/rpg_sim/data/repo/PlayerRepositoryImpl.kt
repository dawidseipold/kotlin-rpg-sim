package com.example.rpg_sim.data.repo

import com.example.rpg_sim.data.local.dao.PlayerDao
import com.example.rpg_sim.data.mappers.toDomain
import com.example.rpg_sim.data.mappers.toEntity
import com.example.rpg_sim.domain.model.Player
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlayerRepositoryImpl(
    private val dao: PlayerDao
) : PlayerRepository {
    override suspend fun getPlayer(): Player? = dao.get()?.toDomain()
    override fun observePlayer(): Flow<Player?> = dao.observe().map { it?.toDomain() }
    override suspend fun createOrReplace(player: Player) = dao.upsert(player.toEntity())
    override suspend fun deletePlayer() = dao.deleteAll()
}