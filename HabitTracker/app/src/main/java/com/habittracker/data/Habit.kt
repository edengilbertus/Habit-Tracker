package com.habittracker.data

data class Habit(
    val id: String,
    val name: String,
    val monthLabel: String,
    val weeklyProgress: List<DayProgress>
)

data class DayProgress(
    val dayNumber: Int,
    val dayLabel: String,
    val isCompleted: Boolean
)

// Sample data matching the design
object SampleData {
    val habits = listOf(
        Habit(
            id = "1",
            name = "sleep 8hrs",
            monthLabel = "jan",
            weeklyProgress = listOf(
                DayProgress(10, "M", true),
                DayProgress(11, "T", true),
                DayProgress(12, "W", true),
                DayProgress(13, "T", false),
                DayProgress(14, "F", false),
                DayProgress(15, "S", false),
                DayProgress(16, "S", false)
            )
        ),
        Habit(
            id = "2",
            name = "meditate",
            monthLabel = "jan",
            weeklyProgress = listOf(
                DayProgress(10, "M", true),
                DayProgress(11, "T", false),
                DayProgress(12, "W", true),
                DayProgress(13, "T", false),
                DayProgress(14, "F", false),
                DayProgress(15, "S", false),
                DayProgress(16, "S", false)
            )
        ),
        Habit(
            id = "3",
            name = "exercise",
            monthLabel = "jan",
            weeklyProgress = listOf(
                DayProgress(10, "M", true),
                DayProgress(11, "T", true),
                DayProgress(12, "W", false),
                DayProgress(13, "T", false),
                DayProgress(14, "F", false),
                DayProgress(15, "S", false),
                DayProgress(16, "S", false)
            )
        )
    )
}