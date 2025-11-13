package com.example.rpg_sim.app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.rpg_sim.feature.hub.HubScreen
import com.example.rpg_sim.feature.onboarding.OnboardingScreen
import com.example.rpg_sim.feature.onboarding.StartGateViewModel

object Routes {
    const val START_GATE = "start_gate"
    const val ONBOARDING = "onboarding"
    const val HUB = "hub"
}

@Composable
fun AppNav() {
    val nav = rememberNavController()

    NavHost(nav, startDestination = Routes.START_GATE) {
        composable(Routes.START_GATE) {
            val vm = hiltViewModel<StartGateViewModel>()
            val destination = vm.startDestination

            LaunchedEffect(key1 = "start-gate-route") {
                nav.navigate(destination) {
                    popUpTo(Routes.START_GATE) { inclusive = true }
                }
            }
        }

        composable(Routes.ONBOARDING) {
            OnboardingScreen(onFinished = {
                nav.navigate(Routes.HUB) {
                    popUpTo(0)
                }
            })
        }

        composable(Routes.HUB) {
            HubScreen(
                onOpenTavern = {},
                onOpenGuard = {},
                onOpenCharacter = {},
                onOpenInventory = {},
                onOpenShop = {},
                onOpenStable = {},
                onOpenMail = {},
                onOpenLeaderboard = {},
                onOpenSettings = {},
                onGoToActive = {},
                onClaimDaily = {},
                onOpenUpgrader = {}
            )
        }
    }
}