package com.example.rpg_sim.feature.onboarding.steps

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.rpg_sim.ui.components.buttons.PrimaryButton
import com.example.rpg_sim.ui.components.inputs.PrimaryTextField

@Composable
fun StepName(
    name: String,
    error: String?,
    onNameChange: (String) -> Unit,
    onNext: () -> Unit
) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column (
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Forge your legend",
                style = MaterialTheme.typography.titleLarge
            )
        }

        PrimaryTextField(
            value = name,
            onValueChange = onNameChange,
            placeholder = "e.g., Uranus",
            error = error,
            imeAction = ImeAction.Done,
            onImeAction = {
                if (error == null && name.isNotBlank()) onNext()
            },
            labelText = "Enter your name"
        )

        PrimaryButton(
            text = "Next",
            enabled = error == null && name.isNotBlank(),
            onClick = {
                onNext()
            }
        )
    }
}