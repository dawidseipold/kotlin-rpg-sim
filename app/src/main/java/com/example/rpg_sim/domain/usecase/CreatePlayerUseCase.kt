package com.example.rpg_sim.domain.usecase

import com.example.rpg_sim.data.repo.PlayerRepository
import com.example.rpg_sim.domain.model.Player

class CreatePlayerUseCase(private val repo: PlayerRepository) {
    suspend operator fun invoke(player: Player) {
        repo.createOrReplace(player)
    }
}