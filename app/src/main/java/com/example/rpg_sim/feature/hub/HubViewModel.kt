package com.example.rpg_sim.feature.hub

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rpg_sim.data.repo.PlayerRepository
import com.example.rpg_sim.domain.model.PlayerClass
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlinx.coroutines.launch

data class ActiveTimer(
    val label: String,
    val remainingText: String
)

data class HubUiState(
    val name: String = "",
    val clazz: PlayerClass? = null,
    val level: Int = 1,
    val gold: Int = 0,
    val diamonds: Int = 0,
    val energy: Int = 0,
    val maxEnergy: Int = 100,
    val portraitId: String? = null,
    val activeTimer: ActiveTimer? = null,
    val dailyRewardAvailable: Boolean = false,
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class HubViewModel @Inject constructor(
    private val playerRepo: PlayerRepository
) : ViewModel() {
    private val _ui = MutableStateFlow(HubUiState())
    val ui: StateFlow<HubUiState> = _ui

    init {
        observePlayer()
    }

    private fun observePlayer() {
        viewModelScope.launch {
            playerRepo.observePlayer()
                .map { p ->
                    if (p == null) {
                        _ui.value.copy(isLoading = false, error = null)
                    } else {
                        _ui.value.copy(
                            name = p.name,
                            clazz = p.clazz,
                            level = p.level,
                            gold = p.gold,
                            diamonds = p.diamonds,
                            portraitId = p.appearance.portraitId,
                            isLoading = false,
                            error = null
                        )
                    }
                }
                .catch { e ->
                    _ui.value = _ui.value.copy(isLoading = false, error = e.message ?: "Unknown error")
                }
                .collect { newState -> _ui.value = newState }
        }
    }

    fun resetPlayer(onDone: () -> Unit) {
        viewModelScope.launch {
            playerRepo.deletePlayer()
            onDone()
        }
    }

    fun setActiveTimer(timer: ActiveTimer?) {
        _ui.value = _ui.value.copy(activeTimer = timer)
    }

    fun setDailyRewardAvailable(available: Boolean) {
        _ui.value = _ui.value.copy(dailyRewardAvailable = available)
    }
}