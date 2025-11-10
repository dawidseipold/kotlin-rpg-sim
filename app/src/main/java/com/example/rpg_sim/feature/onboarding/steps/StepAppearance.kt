package com.example.rpg_sim.feature.onboarding.steps

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.rpg_sim.domain.model.PlayerClass
import com.example.rpg_sim.feature.onboarding.components.PortraitTile
import com.example.rpg_sim.feature.onboarding.data.idToDrawableRes
import com.example.rpg_sim.feature.onboarding.data.portraitsFor
import com.example.rpg_sim.ui.components.buttons.PrimaryButton
import com.example.rpg_sim.ui.components.buttons.SecondaryButton

@Composable
fun StepAppearance(
    clazz: PlayerClass?,
    selectedPortraitId: String?,
    onSelectPortrait: (String) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
) {
    if (clazz == null) {
        LaunchedEffect(key1 = "appearance_back_no_class") { onBack() }
        return
    }

    val portraits = portraitsFor(clazz)

    if (portraits.isEmpty()) {
        LaunchedEffect(key1 = "appearance_back_no_portraits") { onBack() }
        return
    }


    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Pick your portrait", style = MaterialTheme.typography.titleLarge)

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 240.dp, max = 520.dp)
        ) {
            items(
                items = portraits,
                key = { it },
                contentType = {"portrait"}
            ) { id ->
                PortraitTile(
                    id = id,
                    selected = id == selectedPortraitId,
                    onClick = { onSelectPortrait(id) },
                    resId = idToDrawableRes(id)
                )
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            SecondaryButton(
                text = "Back",
                onClick = onBack,
            )

            PrimaryButton(
                text = "Next",
                enabled = selectedPortraitId != null,
                onClick = {
                    onNext()
                }
            )
        }
    }
}