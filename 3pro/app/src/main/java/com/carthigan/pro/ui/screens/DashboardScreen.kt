package com.carthigan.pro.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.carthigan.pro.model.DayStatus
import com.carthigan.pro.model.Habit
import com.carthigan.pro.model.mockHabits
import com.carthigan.pro.ui.theme.DarkGrayText
import com.carthigan.pro.ui.theme.GrayText
import com.carthigan.pro.ui.theme.LightBackground
import com.carthigan.pro.ui.theme.PrimaryBlack
import com.carthigan.pro.ui.theme.PrimaryWhite

@Composable
fun DashboardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBackground)
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, bottom = 24.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add Habit",
                tint = PrimaryBlack
            )
        }

        // Habit List
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            items(mockHabits) { habit ->
                HabitItem(habit = habit)
            }
        }

        // Bottom Navigation
        BottomNavigationBar()
    }
}

@Composable
fun HabitItem(habit: Habit) {
    Column {
        Text(
            text = habit.title,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = PrimaryBlack
            ),
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Text(
            text = "jan", // hardcoded for now based on design
            style = MaterialTheme.typography.labelSmall.copy(color = GrayText),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(habit.history) { dayStatus ->
                DayItem(dayStatus = dayStatus)
            }
        }
    }
}

@Composable
fun DayItem(dayStatus: DayStatus) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(if (dayStatus.isCompleted) PrimaryBlack else Color.Transparent)
                .clickable { /* Toggle completion */ },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = dayStatus.date,
                color = if (dayStatus.isCompleted) PrimaryWhite else DarkGrayText,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = dayStatus.dayOfWeek,
            style = MaterialTheme.typography.bodySmall.copy(color = GrayText)
        )
    }
}

@Composable
fun BottomNavigationBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { /* Navigate Home */ }) {
            Icon(imageVector = Icons.Default.Home, contentDescription = "Home", tint = PrimaryBlack)
        }
        IconButton(onClick = { /* Navigate Stats */ }) {
            // Using Search icon as placeholder for stats/graph icon in design
             Icon(imageVector = Icons.Default.Search, contentDescription = "Stats", tint = GrayText)
        }
        IconButton(onClick = { /* Navigate Profile */ }) {
            Icon(imageVector = Icons.Default.Person, contentDescription = "Profile", tint = GrayText)
        }
    }
}
