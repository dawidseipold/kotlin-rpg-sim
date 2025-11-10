package com.example.rpg_sim.feature.onboarding.steps

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.rpg_sim.domain.model.PlayerClass
import com.example.rpg_sim.feature.onboarding.components.ClassCard
import com.example.rpg_sim.ui.components.buttons.PrimaryButton
import com.example.rpg_sim.ui.components.buttons.SecondaryButton

@Composable
fun StepClass(
    selectedClass: PlayerClass?,
    onSelectClass: (PlayerClass) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit
) {
    Column (
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Pick your class", style = MaterialTheme.typography.titleLarge)

        Column(
            modifier = Modifier
                .heightIn(min = 240.dp, max = 520.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ClassCard(
                clazz = PlayerClass.WARRIOR,
                title = "Paladyn",
                icon = Icons.Filled.Shield,
                description = "Wojownik światłości łączący siłę z boskimi mocami.",
                stats = listOf("Siła" to 12, "Wiara" to 10, "Wytrzymałość" to 11),
                selectedClass = selectedClass,
                onSelectClass = { onSelectClass(PlayerClass.WARRIOR) }
            )

            ClassCard(
                clazz = PlayerClass.MAGE,
                title = "Czarodziej",
                icon = Icons.Filled.AutoAwesome,
                description = "Mistrz magii żywiołów, kontroluje pole bitwy z dystansu.",
                stats = listOf("Inteligencja" to 12, "Mana" to 11, "Wytrzymałość" to 9),
                selectedClass = selectedClass,
                onSelectClass = { onSelectClass(PlayerClass.MAGE) }
            )

            ClassCard(
                clazz = PlayerClass.ARCHER,
                title = "Łotrzyk",
                icon = Icons.AutoMirrored.Filled.DirectionsRun,
                description = "Zwinny specjalista od cichych eliminacji i krytyków.",
                stats = listOf("Zręczność" to 12, "Szczęście" to 10, "Wytrzymałość" to 10),
                selectedClass = selectedClass,
                onSelectClass = { onSelectClass(PlayerClass.ARCHER) }
            )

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
                    enabled = selectedClass != null,
                    onClick = {
                        onNext()
                    }
                )
            }
        }
    }
}