package com.example.rpg_sim.ui.components.layouts

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Paid
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.rpg_sim.R

@Composable
fun Header(
    modifier: Modifier = Modifier,
    name: String,
    goldText: String,
    diamondsText: String,
    energyText: String,
    @DrawableRes avatarRes: Int = R.drawable.placeholder,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .padding(16.dp)
            .windowInsetsPadding(WindowInsets.statusBars),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    )  {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(avatarRes),
                    contentDescription = "Avatar",
                    modifier = Modifier.clip(CircleShape)
                )
            }

            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
        }

        Row (
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MetricPill(
                icon = Icons.Filled.Paid,
                text = goldText,
                description = "Gold",
                container = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
                content = MaterialTheme.colorScheme.onPrimary
            )

            MetricPill(
                icon = Icons.Filled.Diamond,
                text = diamondsText,
                description = "Diamonds",
                container = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
                content = MaterialTheme.colorScheme.onPrimary
            )

            MetricPill(
                icon = Icons.Filled.Bolt,
                text = energyText,
                description = "Energy",
                container = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
                content = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}