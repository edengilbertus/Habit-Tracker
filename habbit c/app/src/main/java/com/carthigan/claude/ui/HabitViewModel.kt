package com.carthigan.claude.ui

import androidx.lifecycle.ViewModel
import com.carthigan.claude.data.Habit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate

data class HabitUiState(
    val habits: List<Habit> = emptyList(),
    val showSplash: Boolean = true
)

class HabitViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(HabitUiState(
        habits = listOf(
            Habit(
                name = "sleep 8hrs",
                completedDays = setOf(
                    LocalDate.now().minusDays(3),
                    LocalDate.now().minusDays(2),
                    LocalDate.now().minusDays(1)
                )
            ),
            Habit(
                name = "meditate",
                completedDays = setOf(
                    LocalDate.now().minusDays(3),
                    LocalDate.now().minusDays(1)
                )
            ),
            Habit(
                name = "exercise",
                completedDays = setOf(
                    LocalDate.now().minusDays(3),
                    LocalDate.now().minusDays(2)
                )
            )
        )
    ))
    val uiState: StateFlow<HabitUiState> = _uiState.asStateFlow()
    
    fun dismissSplash() {
        _uiState.update { it.copy(showSplash = false) }
    }
    
    fun addHabit(name: String) {
        if (name.isBlank()) return
        val newHabit = Habit(name = name.lowercase())
        _uiState.update { state ->
            state.copy(habits = state.habits + newHabit)
        }
    }
    
    fun toggleHabitCompletion(habitId: String, date: LocalDate) {
        _uiState.update { state ->
            val updatedHabits = state.habits.map { habit ->
                if (habit.id == habitId) {
                    habit.toggleCompletion(date)
                } else {
                    habit
                }
            }
            state.copy(habits = updatedHabits)
        }
    }
    
    fun deleteHabit(habitId: String) {
        _uiState.update { state ->
            state.copy(habits = state.habits.filter { it.id != habitId })
        }
    }
}
