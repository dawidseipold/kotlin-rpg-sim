package com.example.rpg_sim.feature.onboarding.data

import androidx.annotation.DrawableRes
import com.example.rpg_sim.R
import com.example.rpg_sim.domain.model.PlayerClass

fun portraitsFor(clazz: PlayerClass): List<String> =
    when (clazz) {
        PlayerClass.WARRIOR -> listOf("warrior_01", "warrior_02", "warrior_03", "warrior_04")
        PlayerClass.MAGE    -> listOf("mage_01", "mage_02", "mage_03", "mage_04")
        PlayerClass.ARCHER  -> listOf("archer_01", "archer_02", "archer_03", "archer_04")
    }

@DrawableRes
fun idToDrawableRes(id: String): Int = when (id) {
    "warrior_01" -> R.drawable.warrior_01
    "warrior_02" -> R.drawable.warrior_02
    "warrior_03" -> R.drawable.warrior_03
    "warrior_04" -> R.drawable.warrior_04
    "mage_01"    -> R.drawable.mage_01
    "mage_02"    -> R.drawable.mage_02
    "mage_03"    -> R.drawable.mage_03
    "mage_04"    -> R.drawable.mage_04
    "archer_01"  -> R.drawable.archer_01
    "archer_02"  -> R.drawable.archer_02
    "archer_03"  -> R.drawable.archer_03
    "archer_04"  -> R.drawable.archer_04
    else -> R.drawable.placeholder
}