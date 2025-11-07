package com.example.rpg_sim.feature.onboarding

import androidx.lifecycle.ViewModel
import com.example.rpg_sim.app.Routes
import com.example.rpg_sim.domain.model.Player
import com.example.rpg_sim.domain.usecase.GetPlayerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@HiltViewModel
class StartGateViewModel @Inject constructor(
    getPlayer: GetPlayerUseCase
) : ViewModel() {
    val startDestination: String = runBlocking {
        if (getPlayer() == null) Routes.ONBOARDING else Routes.HUB
    }
}