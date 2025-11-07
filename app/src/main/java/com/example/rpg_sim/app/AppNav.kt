package com.example.rpg_sim.app

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
//import com.example.rpg_sim.feature.hub.HubScreen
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

            androidx.compose.runtime.LaunchedEffect(destination) {
                nav.navigate(destination) {
                    popUpTo(Routes.START_GATE) {
                        inclusive = true
                    }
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

//        composable(Routes.HUB) {
//            HubScreen()
//        }
    }
}