package com.vertexlabsolutions.takeoutquit.ui.screens.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vertexlabsolutions.takeoutquit.data.repository.SettingsRepository
import com.vertexlabsolutions.takeoutquit.data.repository.TakeoutRepository
import com.vertexlabsolutions.takeoutquit.domain.model.LoggedDay
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject

data class CalendarUiState(
    val currentMonth: YearMonth = YearMonth.now(),
    val loggedDates: Set<LocalDate> = emptySet(),
    val avgMealCost: Double = 25.0,
    val message: String? = null
)

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val repository: TakeoutRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalendarUiState())
    val uiState: StateFlow<CalendarUiState> = _uiState.asStateFlow()

    init {
        loadLoggedDays()
    }

    private fun loadLoggedDays() {
        viewModelScope.launch {
            combine(
                repository.getAllLoggedDays(),
                settingsRepository.settings
            ) { loggedDays, settings ->
                val currentMonth = _uiState.value.currentMonth
                val startOfMonth = currentMonth.atDay(1)
                val endOfMonth = currentMonth.atEndOfMonth()
                
                val monthLoggedDays = loggedDays.filter { 
                    !it.date.isBefore(startOfMonth) && !it.date.isAfter(endOfMonth) 
                }
                
                _uiState.update { state ->
                    state.copy(
                        loggedDates = loggedDays.map { it.date }.toSet(),
                        avgMealCost = settings.avgMealCost,
                        message = null
                    )
                }
            }.collect()
        }
    }

    fun previousMonth() {
        _uiState.update { it.copy(currentMonth = it.currentMonth.minusMonths(1)) }
        loadLoggedDays()
    }

    fun nextMonth() {
        _uiState.update { it.copy(currentMonth = it.currentMonth.plusMonths(1)) }
        loadLoggedDays()
    }

    fun toggleDate(date: LocalDate) {
        val today = LocalDate.now()
        val sevenDaysAgo = today.minusDays(7)
        
        // Only allow toggling today or past 7 days
        if (date.isAfter(today) || date.isBefore(sevenDaysAgo)) {
            _uiState.update { it.copy(message = "Can only toggle today or past 7 days") }
            return
        }

        viewModelScope.launch {
            val savedAmount = _uiState.value.avgMealCost
            val wasAdded = repository.toggleDay(date, savedAmount)
            
            val message = if (wasAdded) {
                "Day logged! You saved $${String.format("%.2f", savedAmount)}"
            } else {
                "Day removed"
            }
            
            _uiState.update { 
                it.copy(
                    loggedDates = if (wasAdded) {
                        it.loggedDates + date
                    } else {
                        it.loggedDates - date
                    },
                    message = message
                ) 
            }
        }
    }

    fun dismissMessage() {
        _uiState.update { it.copy(message = null) }
    }
}
