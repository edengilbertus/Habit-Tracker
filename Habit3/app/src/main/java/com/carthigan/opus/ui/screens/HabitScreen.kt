package com.carthigan.opus.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.carthigan.opus.ui.theme.OffWhiteBg

@Composable
fun HabitScreen() {
    Scaffold(
        containerColor = OffWhiteBg,
        floatingActionButton = {
            IconButton(
                onClick = { /* Add Habit */ },
                modifier = Modifier.padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    tint = Color.Black,
                    modifier = Modifier.size(32.dp)
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End,
        bottomBar = {
            BottomNavigationBar()
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
        ) {
            item { Spacer(modifier = Modifier.height(40.dp)) }
            
            item {
                HabitItem("sleep 8hrs", listOf(10, 11, 12))
            }
            
            item { Spacer(modifier = Modifier.height(32.dp)) }
            
            item {
                HabitItem("meditate", listOf(10, 12))
            }
            
            item { Spacer(modifier = Modifier.height(32.dp)) }
            
            item {
                HabitItem("exercise", listOf(10, 11))
            }
            
            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }
}

@Composable
fun HabitItem(title: String, completedDays: List<Int>) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "jan",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.padding(start = 4.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        CalendarRow(completedDays)
    }
}

@Composable
fun CalendarRow(completedDays: List<Int>) {
    val days = listOf(
        DayData(10, "M"), DayData(11, "T"), DayData(12, "W"),
        DayData(13, "T"), DayData(14, "F"), DayData(15, "S"),
        DayData(16, "S")
    )
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        days.forEach { day ->
            val isCompleted = completedDays.contains(day.number)
            DayItem(day, isCompleted)
        }
    }
}

data class DayData(val number: Int, val dayOfWeek: String)

@Composable
fun DayItem(day: DayData, isCompleted: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(
                    color = if (isCompleted) Color.Black else Color.White,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = day.number.toString(),
                color = if (isCompleted) Color.White else Color.Black,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = day.dayOfWeek,
            fontSize = 10.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun BottomNavigationBar() {
    Surface(
        tonalElevation = 0.dp,
        color = Color.Transparent,
        modifier = Modifier.fillMaxWidth().height(80.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Home, contentDescription = "Home", modifier = Modifier.size(28.dp))
            }
            IconButton(onClick = {}) {
                Icon(Icons.Default.Home, contentDescription = "Stats", modifier = Modifier.size(24.dp), tint = Color.LightGray)
            }
            IconButton(onClick = {}) {
                Icon(Icons.Default.Person, contentDescription = "Profile", modifier = Modifier.size(24.dp), tint = Color.LightGray)
            }
        }
    }
}
