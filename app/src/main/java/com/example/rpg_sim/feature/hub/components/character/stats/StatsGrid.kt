package com.example.rpg_sim.feature.hub.components.character.stats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

data class StatInfo(
    val label: String,
    val value: String,
    val icon: ImageVector
)

val characterStats = listOf(
    StatInfo("Health", "350", Icons.Outlined.FavoriteBorder),
    StatInfo("Attack Speed", "1.24x", Icons.Outlined.Speed),
    StatInfo("Crit Chance", "37%", Icons.Outlined.Star),
    StatInfo("Armor", "120", Icons.Outlined.Shield)
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StatsGrid() {
    // Using FlowRow with maxItemsInEachRow = 2 to create our 2-column grid
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        maxItemsInEachRow = 2,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        characterStats.forEach { stat ->
            StatsCard(
                stat = stat,
                // Modifier.weight(1f) ensures each card takes up equal space in the row
                modifier = Modifier.weight(1f)
            )
        }
    }
}