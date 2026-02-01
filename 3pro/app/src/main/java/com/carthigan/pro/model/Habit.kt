package com.carthigan.pro.model

import androidx.compose.ui.graphics.Color
import com.carthigan.pro.ui.theme.DarkGrayText
import com.carthigan.pro.ui.theme.PrimaryBlack

data class Habit(
    val id: String,
    val title: String,
    val history: List<DayStatus>
)

data class DayStatus(
    val date: String, // e.g., "10"
    val dayOfWeek: String, // e.g., "M"
    val isCompleted: Boolean,
    val isToday: Boolean = false
)

// Mock Data
val mockHabits = listOf(
    Habit(
        id = "1",
        title = "sleep 8hrs",
        history = listOf(
            DayStatus("10", "M", true),
            DayStatus("11", "T", true),
            DayStatus("12", "W", true),
            DayStatus("13", "T", false),
            DayStatus("14", "F", false),
            DayStatus("15", "S", false),
            DayStatus("16", "S", false)
        )
    ),
    Habit(
        id = "2",
        title = "meditate",
        history = listOf(
            DayStatus("10", "M", true),
            DayStatus("11", "T", false),
            DayStatus("12", "W", true),
            DayStatus("13", "T", false),
            DayStatus("14", "F", false),
            DayStatus("15", "S", false),
            DayStatus("16", "S", false)
        )
    ),
    Habit(
        id = "3",
        title = "exercise",
        history = listOf(
            DayStatus("10", "M", true),
            DayStatus("11", "T", true),
            DayStatus("12", "W", false),
            DayStatus("13", "T", false),
            DayStatus("14", "F", false),
            DayStatus("15", "S", false),
            DayStatus("16", "S", false)
        )
    )
)
