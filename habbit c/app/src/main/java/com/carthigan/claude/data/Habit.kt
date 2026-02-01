package com.carthigan.claude.data

import java.time.LocalDate
import java.util.UUID

data class Habit(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val completedDays: Set<LocalDate> = emptySet()
) {
    fun isCompletedOn(date: LocalDate): Boolean = date in completedDays
    
    fun toggleCompletion(date: LocalDate): Habit {
        val newDays = if (date in completedDays) {
            completedDays - date
        } else {
            completedDays + date
        }
        return copy(completedDays = newDays)
    }
}
