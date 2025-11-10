package com.example.rpg_sim.feature.onboarding.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Shield
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.rpg_sim.domain.model.PlayerClass

fun displayClass(clazz: PlayerClass): String = when (clazz) {
    PlayerClass.WARRIOR -> "Warrior"
    PlayerClass.MAGE -> "Mage"
    PlayerClass.ARCHER -> "Archer"
}

fun classIconFor(clazz: PlayerClass): ImageVector = when (clazz) {
    PlayerClass.WARRIOR -> Icons.Filled.Shield
    PlayerClass.MAGE -> Icons.Filled.AutoAwesome
    PlayerClass.ARCHER -> Icons.AutoMirrored.Filled.DirectionsRun
}