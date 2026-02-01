package com.carthigan.claude.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.carthigan.claude.data.Habit
import com.carthigan.claude.ui.theme.Black
import com.carthigan.claude.ui.theme.GrayDark
import com.carthigan.claude.ui.theme.GrayMedium
import com.carthigan.claude.ui.theme.White
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun HabitCard(
    habit: Habit,
    onDayClick: (LocalDate) -> Unit,
    modifier: Modifier = Modifier
) {
    val today = remember { LocalDate.now() }
    val weekDays = remember {
        // Start from 3 days ago to show context
        (0..6).map { today.minusDays(3 - it.toLong()) }
    }
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        // Habit name
        Text(
            text = habit.name,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = Black,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        // Month label
        Text(
            text = weekDays.first().month.getDisplayName(TextStyle.SHORT, Locale.getDefault()).lowercase(),
            fontSize = 11.sp,
            fontWeight = FontWeight.Normal,
            color = GrayDark,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        // Days row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            weekDays.forEach { date ->
                DayCircle(
                    date = date,
                    isCompleted = habit.isCompletedOn(date),
                    isToday = date == today,
                    isFuture = date.isAfter(today),
                    onClick = { onDayClick(date) }
                )
            }
        }
    }
}

@Composable
private fun DayCircle(
    date: LocalDate,
    isCompleted: Boolean,
    isToday: Boolean,
    isFuture: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .then(
                    when {
                        isCompleted -> Modifier.background(Black, CircleShape)
                        isToday -> Modifier
                            .background(Black, CircleShape)
                        isFuture -> Modifier
                            .background(GrayMedium.copy(alpha = 0.3f), CircleShape)
                        else -> Modifier
                            .background(GrayMedium.copy(alpha = 0.5f), CircleShape)
                    }
                )
                .clickable(enabled = !isFuture) { onClick() }
        ) {
            Text(
                text = date.dayOfMonth.toString(),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = when {
                    isCompleted || isToday -> White
                    else -> Black
                }
            )
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        // Day label
        Text(
            text = date.dayOfWeek.getDisplayName(TextStyle.NARROW, Locale.getDefault()),
            fontSize = 11.sp,
            fontWeight = FontWeight.Normal,
            color = GrayDark
        )
    }
}
