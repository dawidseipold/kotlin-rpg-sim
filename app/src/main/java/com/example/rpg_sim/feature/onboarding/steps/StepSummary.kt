package com.example.rpg_sim.feature.onboarding.steps

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.rpg_sim.domain.model.PlayerClass
import com.example.rpg_sim.feature.onboarding.components.ClassChip
import com.example.rpg_sim.feature.onboarding.components.PortraitPreview
import com.example.rpg_sim.feature.onboarding.data.idToDrawableRes
import com.example.rpg_sim.feature.onboarding.utils.classIconFor
import com.example.rpg_sim.feature.onboarding.utils.displayClass
import com.example.rpg_sim.ui.components.buttons.PrimaryButton
import com.example.rpg_sim.ui.components.buttons.SecondaryButton

@Composable
fun StepSummary(
    name: String?,
    clazz: PlayerClass?,
    portraitId: String?,
    isSaving: Boolean,
    onBack: () -> Unit,
    onConfirm: () -> Unit
) {
    if (name.isNullOrBlank() || clazz == null || portraitId.isNullOrBlank()) {
        LaunchedEffect(key1 = "summary_back_invalid") { onBack() }
        return
    }

    val classIcon = classIconFor(clazz)
    val classColor = MaterialTheme.colorScheme.primary

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        Text("Summary",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 240.dp, max = 520.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PortraitPreview(
                portraitId = portraitId,
                resId = idToDrawableRes(portraitId)
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                ClassChip(
                    icon = classIcon,
                    label = displayClass(clazz),
                    container = classColor.copy(alpha = 0.15f),
                    content = classColor
                )
            }

            // Placeholder for future quick stats row/cards
            // QuickStatsRow(ap = "—", hp = "—", speed = "—")

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SecondaryButton(
                    text = "Back",
                    onClick = onBack
                )
                PrimaryButton(
                    text = if (isSaving) "Creating..." else "Begin Adventure",
                    enabled = !isSaving,
                    onClick = onConfirm
                )
            }
        }
    }
}