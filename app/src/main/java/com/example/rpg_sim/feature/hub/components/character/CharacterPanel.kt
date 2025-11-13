package com.example.rpg_sim.feature.hub.components.character

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.rpg_sim.feature.hub.components.character.attributes.AttributesGrid
import com.example.rpg_sim.feature.hub.components.character.attributes.AttributesRow
import com.example.rpg_sim.feature.hub.components.character.equipment.EquipmentGrid
import com.example.rpg_sim.feature.hub.components.character.stats.StatsGrid
import com.example.rpg_sim.ui.components.buttons.PrimaryButton

@Composable
fun CharacterPanel(
    onOpenCharacter: () -> Unit,
    onOpenInventory: () -> Unit,
    onOpenUpgrader: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Character Overview",
            style = MaterialTheme.typography.titleLarge
        )

        SectionCard(title = "Attributes") {
            AttributesGrid(
                onOpenUpgrader = onOpenUpgrader
            )
        }

        SectionCard(title = "Stats") {
            StatsGrid()
        }


        SectionCard(title = "Inventory") {
            EquipmentGrid()

            PrimaryButton(
                text = "Manage Inventory"
            )
        }
    }
}