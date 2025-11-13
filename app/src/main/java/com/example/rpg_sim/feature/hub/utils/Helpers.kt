package com.example.rpg_sim.feature.hub.utils

import android.icu.text.DecimalFormat
import com.example.rpg_sim.R
import com.example.rpg_sim.domain.model.PlayerClass
import com.example.rpg_sim.feature.onboarding.data.idToDrawableRes
import kotlin.math.log10
import kotlin.math.pow

fun compactNumber(number: Number): String {
    val doubleNumber = number.toDouble()
    if (doubleNumber < 1000) {
        return doubleNumber.toLong().toString()
    }

    val suffixes = charArrayOf('k', 'M', 'B', 'T', 'P', 'E')
    val exp = (log10(doubleNumber) / 3.0).toInt()
    val value = doubleNumber / 10.0.pow((exp * 3).toDouble())

    val format = if (value % 1 == 0.0) {
        DecimalFormat("#0")
    } else {
        DecimalFormat("#0.0")
    }

    return String.format("%s%c", format.format(value), suffixes[exp - 1])
}