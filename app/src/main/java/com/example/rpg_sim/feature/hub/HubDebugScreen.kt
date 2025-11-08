package com.example.rpg_sim.feature.hub

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HubDebugScreen(
    onResetToOnboarding: () -> Unit,
    vm: HubDebugViewModel = hiltViewModel()
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hub placeholder",
            modifier = Modifier.padding(16.dp)
        )
        Button(
            onClick = { vm.resetPlayer(onDone = onResetToOnboarding) },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Reset player (debug)")
        }
    }
}