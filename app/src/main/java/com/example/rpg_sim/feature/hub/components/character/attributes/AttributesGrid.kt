package com.example.rpg_sim.feature.hub.components.character.attributes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.SportsMma
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

data class AttributeInfo(
    val label: String,
    val icon: ImageVector,
    val value: String,
    val cost: String
)

// Placeholder z danymi
val attributes = listOf(
    AttributeInfo("Strength", Icons.Default.SportsMma, "12", "150"),
    AttributeInfo("Dexterity", Icons.Default.LocalFireDepartment, "25", "150"),
    AttributeInfo("Intelligence", Icons.AutoMirrored.Filled.MenuBook, "10", "150000"),
    AttributeInfo("Vitality", Icons.Default.Favorite, "15", "150"),
    AttributeInfo("Luck", Icons.Default.Star, "8", "150")
)

@Composable
fun AttributesGrid(onOpenUpgrader: (String) -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        attributes.forEach { attribute ->
            AttributesRow(
                attribute = attribute,
                onClick = { onOpenUpgrader(attribute.label) }
            )
        }
    }
}