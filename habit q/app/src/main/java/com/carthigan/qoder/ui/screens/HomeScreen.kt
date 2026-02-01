package com.carthigan.qoder.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.carthigan.qoder.data.Habit
import com.carthigan.qoder.data.HabitRepository
import com.carthigan.qoder.ui.components.BottomNavBar
import com.carthigan.qoder.ui.theme.CompletedDay
import com.carthigan.qoder.ui.theme.InactiveDay
import com.carthigan.qoder.ui.theme.InactiveDayBorder
import com.carthigan.qoder.ui.theme.LightBackground
import com.carthigan.qoder.ui.theme.QoderTheme
import com.carthigan.qoder.ui.theme.TextPrimary
import com.carthigan.qoder.ui.theme.TextSecondary

@Composable
fun HomeScreen() {
    var selectedNavItem by remember { mutableIntStateOf(0) }
    
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBackground),
        containerColor = LightBackground,
        bottomBar = {
            BottomNavBar(
                selectedItem = selectedNavItem,
                onItemSelected = { selectedNavItem = it }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .statusBarsPadding()
        ) {
            // Top bar with add button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                IconButton(
                    onClick = { /* Add habit */ },
                    modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add habit",
                        modifier = Modifier.size(28.dp),
                        tint = TextPrimary
                    )
                }
            }
            
            // Habits list
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                items(HabitRepository.sampleHabits) { habit ->
                    HabitCard(habit = habit)
                }
                
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun HabitCard(
    habit: Habit,
    modifier: Modifier = Modifier
) {
    val weekDays = listOf("M", "T", "W", "T", "F", "S", "S")
    val dates = (10..16).toList() // Jan 10-16
    
    Column(modifier = modifier.fillMaxWidth()) {
        // Habit name
        Text(
            text = habit.name,
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // Month label
        Text(
            text = "jan",
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Date circles row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            dates.forEach { date ->
                val isCompleted = habit.completedDays.contains(date)
                DayCircle(
                    date = date,
                    isCompleted = isCompleted
                )
            }
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        // Day labels row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            weekDays.forEachIndexed { index, day ->
                Box(
                    modifier = Modifier.size(40.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = day,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
            }
        }
    }
}

@Composable
fun DayCircle(
    date: Int,
    isCompleted: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(40.dp)
            .clip(CircleShape)
            .then(
                if (isCompleted) {
                    Modifier.background(CompletedDay)
                } else {
                    Modifier
                        .background(InactiveDay)
                        .border(1.dp, InactiveDayBorder, CircleShape)
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = date.toString(),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (isCompleted) FontWeight.SemiBold else FontWeight.Normal,
                fontSize = 14.sp
            ),
            color = if (isCompleted) Color.White else TextSecondary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    QoderTheme(darkTheme = false) {
        HomeScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun HabitCardPreview() {
    QoderTheme(darkTheme = false) {
        HabitCard(
            habit = Habit(
                id = 1,
                name = "sleep 8hrs",
                completedDays = setOf(10, 11, 12)
            ),
            modifier = Modifier.padding(16.dp)
        )
    }
}
