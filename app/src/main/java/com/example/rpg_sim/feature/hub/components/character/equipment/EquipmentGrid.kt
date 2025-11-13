package com.example.rpg_sim.feature.hub.components.character.equipment

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Face
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.rpg_sim.R

enum class Rarity(val label: String, val color: androidx.compose.ui.graphics.Color) {
    COMMON("Common", Color.White),
    UNCOMMON("Uncommon", Color.Green),
    RARE("Rare", Color.Blue),
    EPIC("Epic", Color.Magenta),
    LEGENDARY("Legendary", Color.Yellow)
}

data class Item(
    val id: Int,
    val name: String,
    val imageRes: Int,
    val rarity: Rarity
)

enum class SlotType(val label: String, val placeholderIcon: ImageVector) {
    HELMET("Helmet", Icons.Outlined.Face),
    ARMOR("Armor", Icons.Outlined.Shield),
    GLOVES("Gloves", Icons.Outlined.Face),
    BOOTS("Boots", Icons.Outlined.Face),
    PRIMARY("Primary", Icons.Outlined.Face),
    SECONDARY("Secondary", Icons.Outlined.Face),
    RING("Ring", Icons.Outlined.Face),
    AMULET("Amulet", Icons.Outlined.Face),
}

data class Slot(
    val type: SlotType,
    val item: Item?
)

val equipmentSlots = listOf(
    // A slot with an item equipped
    Slot(
        type = SlotType.HELMET,
        item = Item(1, "Dragon Helm",  R.drawable.placeholder, Rarity.COMMON)
    ),
    Slot(type = SlotType.ARMOR, item = null),
    Slot(type = SlotType.GLOVES, item = null),
    Slot(type = SlotType.BOOTS, item = null),
    Slot(type = SlotType.PRIMARY, item = null),
    Slot(type = SlotType.SECONDARY, item = null),
    Slot(type = SlotType.RING, item = null),
    Slot(type = SlotType.AMULET, item = null)
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EquipmentGrid() {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        maxItemsInEachRow = 4,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        equipmentSlots.forEach { slot ->
            // Modifier to make each slot take up 1/4 of the width, minus spacing
            EquipmentSlot(
                slot = slot,
                modifier = Modifier.weight(1f)
            )
        }
    }
}