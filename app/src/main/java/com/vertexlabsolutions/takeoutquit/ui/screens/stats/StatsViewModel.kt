package com.vertexlabsolutions.takeoutquit.ui.screens.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vertexlabsolutions.takeoutquit.data.repository.TakeoutRepository
import com.vertexlabsolutions.takeoutquit.domain.model.LoggedDay
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject

data class MonthData(
    val month: YearMonth,
    val days: Int,
    val saved: Double
)

data class StatsUiState(
    val totalDays: Int = 0,
    val totalSaved: Double = 0.0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val monthlyData: Map<YearMonth, MonthData> = emptyMap()
)

@HiltViewModel
class StatsViewModel @Inject constructor(
    private val repository: TakeoutRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatsUiState())
    val uiState: StateFlow<StatsUiState> = _uiState.asStateFlow()

    init {
        loadStats()
    }

    private fun loadStats() {
        viewModelScope.launch {
            combine(
                repository.getTotalDaysLogged(),
                repository.getTotalSaved(),
                repository.getAllLoggedDays()
            ) { totalDays, totalSaved, loggedDays ->
                val currentStreak = calculateCurrentStreak(loggedDays.map { it.date })
                val bestStreak = calculateBestStreak(loggedDays.map { it.date })
                
                // Calculate monthly breakdown for last 6 months
                val months = (0..5).map { YearMonth.now().minusMonths(it.toLong()) }
                val monthlyData = months.associateWith { month ->
                    val startOfMonth = month.atDay(1)
                    val endOfMonth = month.atEndOfMonth()
                    
                    val monthLoggedDays = loggedDays.filter {
                        !it.date.isBefore(startOfMonth) && !it.date.isAfter(endOfMonth)
                    }
                    
                    MonthData(
                        month = month,
                        days = monthLoggedDays.size,
                        saved = monthLoggedDays.sumOf { it.savedAmount }
                    )
                }

                StatsUiState(
                    totalDays = totalDays,
                    totalSaved = totalSaved,
                    currentStreak = currentStreak,
                    bestStreak = bestStreak,
                    monthlyData = monthlyData
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    private fun calculateCurrentStreak(dates: List<LocalDate>): Int {
        if (dates.isEmpty()) return 0
        
        val sortedDates = dates.sortedDescending().distinct()
        val today = LocalDate.now()
        
        if (sortedDates.first() != today && sortedDates.first() != today.minusDays(1)) {
            return 0
        }
        
        var streak = 1
        var currentDate = sortedDates.first()
        
        for (i in 1 until sortedDates.size) {
            val prevDate = sortedDates[i]
            if (prevDate == currentDate.minusDays(1)) {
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
            if (sortedDates[i] == sortedDates[i - 1].minusDays(1)) {
                currentStreak++
                bestStreak = maxOf(bestStreak, currentStreak)
            } else {
                currentStreak = 1
            }
        }
        
        return bestStreak
    }
}
