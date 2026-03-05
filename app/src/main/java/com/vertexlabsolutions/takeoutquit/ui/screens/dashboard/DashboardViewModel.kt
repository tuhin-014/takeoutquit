package com.vertexlabsolutions.takeoutquit.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vertexlabsolutions.takeoutquit.data.repository.SettingsRepository
import com.vertexlabsolutions.takeoutquit.data.repository.TakeoutRepository
import com.vertexlabsolutions.takeoutquit.domain.model.LoggedDay
import com.vertexlabsolutions.takeoutquit.domain.model.UserSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.YearMonth
import java.time.temporal.ChronoUnit
import javax.inject.Inject

data class DashboardUiState(
    val totalDays: Int = 0,
    val totalSaved: Double = 0.0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val monthDays: Int = 0,
    val monthSaved: Double = 0.0,
    val isTodayLogged: Boolean = false,
    val settings: UserSettings = UserSettings(),
    val showSuccessMessage: Boolean = false
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: TakeoutRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    private val _loggedDays = MutableStateFlow<List<LoggedDay>>(emptyList())

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            combine(
                repository.getTotalDaysLogged(),
                repository.getTotalSaved(),
                settingsRepository.settings,
                repository.getAllLoggedDays()
            ) { totalDays, totalSaved, settings, loggedDays ->
                _loggedDays.value = loggedDays
                val isTodayLogged = loggedDays.any { it.date == LocalDate.now() }
                
                val currentStreak = calculateCurrentStreak(loggedDays.map { it.date })
                val bestStreak = calculateBestStreak(loggedDays.map { it.date })
                
                val now = LocalDate.now()
                val monthStart = now.withDayOfMonth(1)
                val monthEnd = now
                val monthLoggedDays = loggedDays.filter { 
                    !it.date.isBefore(monthStart) && !it.date.isAfter(monthEnd) 
                }
                val monthDays = monthLoggedDays.size
                val monthSaved = monthLoggedDays.sumOf { it.savedAmount }

                DashboardUiState(
                    totalDays = totalDays,
                    totalSaved = totalSaved,
                    currentStreak = currentStreak,
                    bestStreak = bestStreak,
                    monthDays = monthDays,
                    monthSaved = monthSaved,
                    isTodayLogged = isTodayLogged,
                    settings = settings
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun toggleToday() {
        viewModelScope.launch {
            val currentState = _uiState.value
            val today = LocalDate.now()
            val savedAmount = currentState.settings.avgMealCost
            
            val added = repository.toggleDay(today, savedAmount)
            
            _uiState.update { it.copy(showSuccessMessage = added) }
            
            kotlinx.coroutines.delay(2000)
            _uiState.update { it.copy(showSuccessMessage = false) }
        }
    }

    private fun calculateCurrentStreak(dates: List<LocalDate>): Int {
        if (dates.isEmpty()) return 0
        
        val sortedDates = dates.sortedDescending()
        val today = LocalDate.now()
        
        // Check if today or yesterday is logged (streak can continue)
        if (sortedDates.first() != today && sortedDates.first() != today.minusDays(1)) {
            return 0
        }
        
        var streak = 1
        var currentDate = sortedDates.first()
        
        for (i in 1 until sortedDates.size) {
            val prevDate = sortedDates[i]
            if (ChronoUnit.DAYS.between(prevDate, currentDate) == 1L) {
                streak++
                currentDate = prevDate
            } else {
                break
            }
        }
        
        return streak
    }

    private fun calculateBestStreak(dates: List<LocalDate>): Int {
        if (dates.isEmpty()) return 0
        
        val sortedDates = dates.sortedDescending().distinct()
        var bestStreak = 1
        var currentStreak = 1
        
        for (i in 1 until sortedDates.size) {
            if (ChronoUnit.DAYS.between(sortedDates[i], sortedDates[i - 1]) == 1L) {
                currentStreak++
                bestStreak = maxOf(bestStreak, currentStreak)
            } else {
                currentStreak = 1
            }
        }
        
        return bestStreak
    }

    fun dismissSuccessMessage() {
        _uiState.update { it.copy(showSuccessMessage = false) }
    }
}
