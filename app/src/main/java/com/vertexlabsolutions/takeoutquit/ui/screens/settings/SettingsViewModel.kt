package com.vertexlabsolutions.takeoutquit.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vertexlabsolutions.takeoutquit.data.repository.SettingsRepository
import com.vertexlabsolutions.takeoutquit.data.repository.TakeoutRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val avgMealCost: Double = 25.0,
    val notificationsEnabled: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val takeoutRepository: TakeoutRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        viewModelScope.launch {
            settingsRepository.settings.collect { settings ->
                _uiState.value = SettingsUiState(
                    avgMealCost = settings.avgMealCost,
                    notificationsEnabled = settings.notificationsEnabled
                )
            }
        }
    }

    fun updateAvgMealCost(cost: Double) {
        viewModelScope.launch {
            settingsRepository.updateAvgMealCost(cost)
        }
    }

    fun updateNotifications(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepository.updateNotificationsEnabled(enabled)
        }
    }

    fun resetAllData() {
        viewModelScope.launch {
            takeoutRepository.deleteAll()
        }
    }
}
