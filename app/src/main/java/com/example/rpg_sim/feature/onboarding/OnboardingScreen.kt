package com.example.rpg_sim.feature.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.rpg_sim.domain.model.PlayerClass

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit,
    vm: OnboardingViewModel = hiltViewModel<OnboardingViewModel>()
) {
    val state by vm.state.collectAsState()

    Surface(modifier = Modifier.fillMaxSize()) {
        // tło – możesz podmienić na obraz z karczmą
        Box(Modifier.fillMaxSize()) {
            // Header image (opcjonalny)
            // Image(painterResource(R.drawable.tavern_bg), null, Modifier.fillMaxWidth(), contentScale = ContentScale.Crop)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    when (state.step) {
                        OnbStep.NAME -> StepName(state.name, state.nameError, vm::onNameChange)
                        OnbStep.CLASS -> StepClass(onPick = vm::onSelectClass)
                        OnbStep.APPEARANCE -> StepAppearance(
                            clazz = state.clazz,
                            onPick = vm::onSelectPortrait
                        )
                        OnbStep.SUMMARY -> StepSummary(
                            name = state.name,
                            clazz = state.clazz!!,
                            portraitId = state.portraitId!!
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TextButton(onClick = vm::back, enabled = state.step != OnbStep.NAME) {
                        Text("Back")
                    }
                    if (state.step == OnbStep.SUMMARY) {
                        Button(
                            onClick = { vm.finish(onFinished) },
                            enabled = !state.isSaving
                        ) {
                            if (state.isSaving) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp))
                            } else {
                                Text("Begin Adventure")
                            }
                        }
                    } else {
                        Button(onClick = vm::next, enabled = state.canNext) {
                            Text("Next")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StepName(name: String, error: String?, onChange: (String) -> Unit) {
    Column(Modifier.fillMaxWidth()) {
        Text("Forge your legend")
        Spacer(Modifier.height(12.dp))
        Text("Enter your character's name")
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = name,
            onValueChange = onChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text("e.g., Elara the Bold") },
            isError = error != null,
            supportingText = { if (error != null) Text(error) }
        )
    }
}

@Composable
private fun StepClass(onPick: (PlayerClass) -> Unit) {
    // uproszczone – zamiast kart z obrazami dodaj trzy przyciski
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Choose Class")
        Spacer(Modifier.height(16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ClassButton("Wojownik", PlayerClass.WARRIOR, onPick)
            ClassButton("Czarodziej", PlayerClass.MAGE, onPick)
            ClassButton("Łucznik", PlayerClass.ARCHER, onPick)
        }
    }
}

@Composable
private fun ClassButton(label: String, clazz: PlayerClass, onPick: (PlayerClass) -> Unit) {
    Button(onClick = { onPick(clazz) }) { Text(label) }
}

@Composable
private fun StepAppearance(clazz: PlayerClass?, onPick: (String) -> Unit) {
    // placeholder: trzy portrety wg klasy
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Pick your look")
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { onPick("${clazz?.name?.lowercase()}_01") }) { Text("Portrait 1") }
            Button(onClick = { onPick("${clazz?.name?.lowercase()}_02") }) { Text("Portrait 2") }
            Button(onClick = { onPick("${clazz?.name?.lowercase()}_03") }) { Text("Portrait 3") }
        }
    }
}

@Composable
private fun StepSummary(name: String, clazz: PlayerClass, portraitId: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Summary")
        Spacer(Modifier.height(8.dp))
        Text("Name: $name")
        Text("Class: $clazz")
        Text("Portrait: $portraitId")
    }
}