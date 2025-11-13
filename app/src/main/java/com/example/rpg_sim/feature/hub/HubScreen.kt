package com.example.rpg_sim.feature.hub

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.rpg_sim.R
import com.example.rpg_sim.feature.hub.components.ActiveTimerCard
import com.example.rpg_sim.feature.hub.components.character.CharacterPanel
import com.example.rpg_sim.feature.hub.components.DailyRewardCard
import com.example.rpg_sim.feature.hub.components.FabMenu
import com.example.rpg_sim.feature.hub.utils.compactNumber
import com.example.rpg_sim.feature.onboarding.data.idToDrawableRes
import com.example.rpg_sim.ui.components.layouts.Header

@Composable
fun HubScreen(
    onOpenCharacter: () -> Unit,
    onOpenTavern: () -> Unit,
    onOpenGuard: () -> Unit,
    onOpenShop: () -> Unit,
    onOpenStable: () -> Unit,
    onOpenMail: () -> Unit,
    onOpenLeaderboard: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenInventory: () -> Unit,
    onOpenUpgrader: (String) -> Unit,
    onGoToActive: () -> Unit,
    onClaimDaily: () -> Unit,
    vm: HubViewModel = hiltViewModel<HubViewModel>()
) {
    val state by vm.ui.collectAsState()

    val goldText = compactNumber(state.gold)
    val diamondsText = compactNumber(state.diamonds)
    val energyText = "${state.energy}/${state.maxEnergy}"
    val avatarRes = state.portraitId
        ?.let { idToDrawableRes(it) }
        ?: R.drawable.placeholder

    Box(modifier = Modifier
        .fillMaxSize()
        .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Header(
                name = state.name.ifBlank { "Adventurer" },
                goldText = goldText,
                diamondsText = diamondsText,
                energyText = energyText,
                avatarRes = avatarRes
            )

            state.activeTimer?.let {
                ActiveTimerCard(
                    label = it.label,
                    remaining = it.remainingText,
                    onGo = onGoToActive
                )
            }

            if (state.dailyRewardAvailable) {
                DailyRewardCard(onClaim = onClaimDaily)
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                CharacterPanel(
                    onOpenInventory = onOpenInventory,
                    onOpenCharacter = onOpenCharacter,
                    onOpenUpgrader = onOpenUpgrader
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
        ) {
            FabMenu(
                onOpenTavern = onOpenTavern,
                onOpenGuard = onOpenGuard,
                onOpenCharacter = onOpenCharacter,
                onOpenShop = onOpenShop,
                onOpenStable = onOpenStable,
                onOpenMail = onOpenMail,
                onOpenLeaderboard = onOpenLeaderboard,
                onOpenSettings = onOpenSettings
            )
        }
    }
}