package com.carthigan.kimi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.carthigan.kimi.data.Habit
import com.carthigan.kimi.ui.screens.AddHabitScreen
import com.carthigan.kimi.ui.screens.HomeScreen
import com.carthigan.kimi.ui.screens.OnboardingScreen
import com.carthigan.kimi.ui.theme.KimiTheme
import java.time.LocalDate
import java.util.UUID

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KimiTheme {
                HabitTrackerApp()
            }
        }
    }
}

@Composable
fun HabitTrackerApp() {
    val navController = rememberNavController()
    var habits by remember {
        mutableStateOf(
            listOf(
                Habit(
                    id = "1",
                    name = "sleep 8hrs",
                    completedDates = setOf(
                        LocalDate.now().minusDays(4),
                        LocalDate.now().minusDays(3),
                        LocalDate.now().minusDays(2)
                    )
                ),
                Habit(
                    id = "2",
                    name = "meditate",
                    completedDates = setOf(
                        LocalDate.now().minusDays(4),
                        LocalDate.now().minusDays(2)
                    )
                ),
                Habit(
                    id = "3",
                    name = "exercise",
                    completedDates = setOf(
                        LocalDate.now().minusDays(4),
                        LocalDate.now().minusDays(3)
                    )
                )
            )
        )
    }
    
    NavHost(navController = navController, startDestination = "onboarding") {
        composable("onboarding") {
            OnboardingScreen(
                onGetStarted = {
                    navController.navigate("home") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                }
            )
        }
        
        composable("home") {
            HomeScreen(
                habits = habits,
                onToggleHabit = { habitId, date ->
                    habits = habits.map { habit ->
                        if (habit.id == habitId) {
                            habit.toggleDate(date)
                        } else {
                            habit
                        }
                    }
                },
                onAddHabit = {
                    navController.navigate("add_habit")
                }
            )
        }
        
        composable("add_habit") {
            AddHabitScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSave = { habitName ->
                    val newHabit = Habit(
                        id = UUID.randomUUID().toString(),
                        name = habitName,
                        completedDates = emptySet()
                    )
                    habits = habits + newHabit
                    navController.popBackStack()
                }
            )
        }
    }
}