package com.example.rpg_sim.feature.hub

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rpg_sim.data.repo.PlayerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class HubDebugViewModel @Inject constructor(
    private val playerRepo: PlayerRepository
) : ViewModel() {
    fun resetPlayer(onDone: () -> Unit) {
        viewModelScope.launch {
            playerRepo.deletePlayer()
            onDone()
        }
    }
}