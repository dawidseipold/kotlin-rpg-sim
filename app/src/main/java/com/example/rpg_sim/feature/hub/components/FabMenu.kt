package com.example.rpg_sim.feature.hub.components

import androidx.activity.result.launch
import androidx.compose.animation.core.copy
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warehouse
import androidx.compose.material.icons.outlined.Leaderboard
import androidx.compose.material.icons.outlined.LocalPolice
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Store
import androidx.compose.material.icons.outlined.TableRestaurant
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

data class FabDestination(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FabMenu(
    onOpenTavern: () -> Unit,
    onOpenGuard: () -> Unit,
    onOpenCharacter: () -> Unit,
    onOpenShop: () -> Unit,
    onOpenStable: () -> Unit,
    onOpenMail: () -> Unit,
    onOpenLeaderboard: () -> Unit,
    onOpenSettings: () -> Unit
) {
    var open by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    FloatingActionButton(
        modifier = Modifier
            .border(
                width = 2.dp,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f),
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        onClick = { open = true },
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,

    ) {
        Icon(imageVector = Icons.Outlined.Menu, contentDescription = "Menu")
    }

    if (open) {
        ModalBottomSheet(
            onDismissRequest = { open = false },
            sheetState = sheetState,
        ) {
            SheetContent(
                onOpenCharacter = onOpenCharacter,
                onOpenTavern = onOpenTavern,
                onOpenGuard = onOpenGuard,
                onOpenShop = onOpenShop,
                onOpenStable = onOpenStable,
                onOpenMail = onOpenMail,
                onOpenLeaderboard = onOpenLeaderboard,
                onOpenSettings = onOpenSettings,
                onClose = {
                    scope.launch {
                        sheetState.hide()
                    }.invokeOnCompletion {
                        if (!sheetState.isVisible) {
                            open = false
                        }
                    }
                }
            )
        }
    }
}


@Composable
private fun SheetContent(
    onClose: () -> Unit,
    onOpenTavern: () -> Unit,
    onOpenGuard: () -> Unit,
    onOpenCharacter: () -> Unit,
    onOpenShop: () -> Unit,
    onOpenStable: () -> Unit,
    onOpenMail: () -> Unit,
    onOpenLeaderboard: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val destinations = listOf(
        FabDestination("Character", Icons.Filled.Person) { onClose(); onOpenCharacter() },
        FabDestination("Tavern", Icons.Outlined.TableRestaurant) { onClose(); onOpenTavern() },
        FabDestination("Guard", Icons.Outlined.LocalPolice) { onClose(); onOpenGuard() },
        FabDestination("Shop", Icons.Outlined.Store) { onClose(); onOpenShop() },
        FabDestination("Stable", Icons.Default.Warehouse) { onClose(); onOpenStable() },
        FabDestination("Mail", Icons.Filled.Mail) { onClose(); onOpenMail() },
        FabDestination("Leaderboard", Icons.Outlined.Leaderboard) { onClose(); onOpenLeaderboard() },
        FabDestination("Settings", Icons.Filled.Settings) { onClose(); onOpenSettings() },
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(destinations) { item ->
            FabGridItem(destination = item)
        }
    }
}

@Composable
private fun FabGridItem(destination: FabDestination) {
    Surface(
        modifier = Modifier.clickable { destination.onClick() },
        color = Color.Transparent
    ) {
        Column(
            modifier = Modifier
                .padding(4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(
                imageVector = destination.icon,
                contentDescription = destination.title,
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                text = destination.title,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}