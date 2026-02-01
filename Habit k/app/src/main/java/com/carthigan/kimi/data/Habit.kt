package com.carthigan.kimi.data

import java.time.LocalDate
import java.time.format.DateTimeFormatter

data class Habit(
    val id: String,
    val name: String,
    val completedDates: Set<LocalDate> = emptySet()
) {
    fun isCompletedOn(date: LocalDate): Boolean = completedDates.contains(date)
    
    fun toggleDate(date: LocalDate): Habit {
        return if (completedDates.contains(date)) {
            copy(completedDates = completedDates - date)
        } else {
            copy(completedDates = completedDates + date)
        }
    }
}

data class HabitWeek(
    val startDate: LocalDate,
    val days: List<HabitDay>
) {
    companion object {
        fun fromDate(date: LocalDate): HabitWeek {
            val startOfWeek = date.minusDays(date.dayOfWeek.value.toLong() - 1)
            val days = (0..6).map { offset ->
                HabitDay(
                    date = startOfWeek.plusDays(offset.toLong()),
                    dayOfWeek = startOfWeek.plusDays(offset.toLong()).dayOfWeek.name.take(1)
                )
            }
            return HabitWeek(startOfWeek, days)
        }
    }
}

data class HabitDay(
    val date: LocalDate,
    val dayOfWeek: String
) {
    val dayOfMonth: Int = date.dayOfMonth
    val month: String = date.format(DateTimeFormatter.ofPattern("MMM")).lowercase()
}