package com.example.rpg_sim.data.repo

import com.example.rpg_sim.domain.model.Player
import kotlinx.coroutines.flow.Flow

interface PlayerRepository {
    suspend fun getPlayer(): Player?
    fun observePlayer(): Flow<Player?>
    suspend fun createOrReplace(player: Player)
    suspend fun deletePlayer()
}