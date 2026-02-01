package com.carthigan.kimi.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import com.carthigan.kimi.ui.theme.BarChart
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.carthigan.kimi.data.Habit
import com.carthigan.kimi.data.HabitWeek
import java.time.LocalDate

@Composable
fun HomeScreen(
    habits: List<Habit>,
    onToggleHabit: (String, LocalDate) -> Unit,
    onAddHabit: () -> Unit
) {
    val currentWeek = remember { HabitWeek.fromDate(LocalDate.now()) }
    
    Scaffold(
        bottomBar = { BottomNavigationBar() },
        containerColor = Color.White
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
        ) {
            // Top bar with add button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(
                    onClick = onAddHabit,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add habit",
                        tint = Color.Black,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Habits list
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                items(habits) { habit ->
                    HabitItem(
                        habit = habit,
                        week = currentWeek,
                        onToggleDate = { date -> onToggleHabit(habit.id, date) }
                    )
                }
            }
        }
    }
}

@Composable
fun HabitItem(
    habit: Habit,
    week: HabitWeek,
    onToggleDate: (LocalDate) -> Unit
) {
    Column {
        // Habit name
        Text(
            text = habit.name,
            style = TextStyle(
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Month label
        Text(
            text = week.days.firstOrNull()?.month ?: "",
            style = TextStyle(
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Days of the week
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            week.days.forEach { day ->
                val isCompleted = habit.isCompletedOn(day.date)
                DayCircle(
                    day = day.dayOfMonth.toString(),
                    dayOfWeek = day.dayOfWeek,
                    isCompleted = isCompleted,
                    onClick = { onToggleDate(day.date) }
                )
            }
        }
    }
}

@Composable
fun DayCircle(
    day: String,
    dayOfWeek: String,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(if (isCompleted) Color.Black else Color(0xFFF5F5F5))
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = day,
                style = TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isCompleted) Color.White else Color.Black
                )
            )
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        Text(
            text = dayOfWeek,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )
        )
    }
}

@Composable
fun BottomNavigationBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(Color.White),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BottomNavItem(
            icon = Icons.Default.Home,
            isSelected = true
        )
        BottomNavItem(
            icon = BarChart,
            isSelected = false
        )
        BottomNavItem(
            icon = Icons.Default.Person,
            isSelected = false
        )
    }
}

@Composable
fun BottomNavItem(
    icon: ImageVector,
    isSelected: Boolean
) {
    Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (isSelected) Color.Black else Color.LightGray,
        modifier = Modifier.size(24.dp)
    )
}

@Preview
@Composable
fun HomeScreenPreview() {
    val sampleHabits = listOf(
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
    
    HomeScreen(
        habits = sampleHabits,
        onToggleHabit = { _, _ -> },
        onAddHabit = {}
    )
}