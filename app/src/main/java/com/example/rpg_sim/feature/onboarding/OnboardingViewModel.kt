package com.example.rpg_sim.feature.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rpg_sim.domain.model.Appearance
import com.example.rpg_sim.domain.model.Player
import com.example.rpg_sim.domain.model.PlayerClass
import com.example.rpg_sim.domain.usecase.CreatePlayerUseCase
import com.example.rpg_sim.domain.validation.validatePlayerName
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class OnbStep { NAME, CLASS, APPEARANCE, SUMMARY }

data class OnbUiState(
    val step: OnbStep = OnbStep.NAME,
    val name: String = "",
    val nameError: String? = null,
    val clazz: PlayerClass? = null,
    val portraitId: String? = null,
    val isSaving: Boolean = false
) {
    val canNext: Boolean
        get() = when (step) {
            OnbStep.NAME -> name.isNotBlank() && nameError == null
            OnbStep.CLASS -> clazz != null
            OnbStep.APPEARANCE -> portraitId != null
            OnbStep.SUMMARY -> true
        }
}

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val createPlayer: CreatePlayerUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(OnbUiState())
    val state: StateFlow<OnbUiState> = _state

    fun onNameChange(value: String) {
        val res = validatePlayerName(value)
        _state.value = _state.value.copy(
            name = value,
            nameError = if (res.isValid || value.isBlank()) null else res.error
        )
    }

    fun onSelectClass(c: PlayerClass) {
        _state.value = _state.value.copy(clazz = c, portraitId = null)
    }

    fun onSelectPortrait(id: String) {
        _state.value = _state.value.copy(portraitId = id)
    }

    fun next() {
        val s = _state.value
        val next = when (s.step) {
            OnbStep.NAME -> OnbStep.CLASS
            OnbStep.CLASS -> OnbStep.APPEARANCE
            OnbStep.APPEARANCE -> OnbStep.SUMMARY
            OnbStep.SUMMARY -> OnbStep.SUMMARY
            else -> {}
        }

        _state.value = s.copy(step = next as OnbStep)
    }

    fun back() {
        val s = _state.value
        val prev = when (s.step) {
            OnbStep.NAME -> OnbStep.NAME
            OnbStep.CLASS -> OnbStep.NAME
            OnbStep.APPEARANCE -> OnbStep.CLASS
            OnbStep.SUMMARY -> OnbStep.APPEARANCE
            else -> {}
        }
        _state.value = s.copy(step = prev as OnbStep)
    }

    fun finish(onDone: () -> Unit) {
        val s = _state.value
        val res = validatePlayerName(s.name)

        if (!res.isValid) return

        viewModelScope.launch {
            _state.value = s.copy(isSaving = true)

            val normalized = res.normalized!!
            val player = Player(
                name = normalized,
                clazz = s.clazz!!,
                appearance = Appearance(s.portraitId!!),
                level = 1, xp = 0, gold = 0, diamonds = 0
            )

            createPlayer(player)
            onDone()
        }
    }

    private fun validateName(n: String): String? {
        val t = n.trim()
        if (t.isEmpty()) return "Name cannot be empty"
        if (t.length < 3) return "At least 3 characters"
        val regex = Regex("^[A-Za-z0-9 _.-]{3,16}$")
        if (!regex.matches(t)) return "Only letters, digits, space, _ . - (3–16)"
        return null
    }
}