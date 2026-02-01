package com.carthigan.qoder.data

data class Habit(
    val id: Int,
    val name: String,
    val completedDays: Set<Int> // Day numbers that are completed (1-31)
)

// Sample data for the UI
object HabitRepository {
    val sampleHabits = listOf(
        Habit(
            id = 1,
            name = "sleep 8hrs",
            completedDays = setOf(10, 11, 12)
        ),
        Habit(
            id = 2,
            name = "meditate",
            completedDays = setOf(10, 11, 12)
        ),
        Habit(
            id = 3,
            name = "exercise",
            completedDays = setOf(10, 11)
        )
    )
}
