package com.example.rpg_sim.feature.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.rpg_sim.domain.model.PlayerClass
import com.example.rpg_sim.feature.onboarding.steps.StepAppearance
import com.example.rpg_sim.feature.onboarding.steps.StepClass
import com.example.rpg_sim.feature.onboarding.steps.StepName
import com.example.rpg_sim.feature.onboarding.steps.StepSummary

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit,
    vm: OnboardingViewModel = hiltViewModel<OnboardingViewModel>()
) {
    val state by vm.state.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
            .consumeWindowInsets(WindowInsets.ime)
            .windowInsetsPadding(WindowInsets.systemBars)
    ) {
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
                )
                .padding(24.dp),
        ) {

            Column (

            ) {
                when (state.step) {
                    OnbStep.NAME -> {
                        StepName(
                            name = state.name,
                            error = state.nameError,
                            onNameChange = vm::onNameChange,
                            onNext = { vm.next() }
                        )
                    }

                    OnbStep.CLASS -> {
                        StepClass(
                            selectedClass = state.clazz,
                            onSelectClass = vm::onSelectClass,
                            onNext = { vm.next() },
                            onBack = { vm.back() }
                        )
                    }

                    OnbStep.APPEARANCE -> {
                        StepAppearance(
                            clazz = state.clazz,
                            selectedPortraitId = state.portraitId,
                            onSelectPortrait = vm::onSelectPortrait,
                            onNext = { vm.next() },
                            onBack = { vm.back() }
                        )
                    }

                    OnbStep.SUMMARY -> {
                        StepSummary(
                            name = state.name,
                            clazz = state.clazz,
                            portraitId = state.portraitId,
                            isSaving = state.isSaving,
                            onBack = { vm.back() },
                            onConfirm = { vm.finish(onFinished) }
                        )
                    }
                }

                Text("Version 0.1.0", modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        }
    }
}