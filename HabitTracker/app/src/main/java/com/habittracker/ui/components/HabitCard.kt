package com.habittracker.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habittracker.data.Habit
import com.habittracker.ui.theme.MonthTextGray
import com.habittracker.ui.theme.OnPrimaryLight

@Composable
fun HabitCard(
    habit: Habit,
    modifier: Modifier = Modifier,
    onHabitClick: () -> Unit = {}
) {
    var isPressed by remember { mutableStateOf(false) }
    
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.98f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "card_scale"
    )

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .clickable(
                onClick = onHabitClick,
                onClickLabel = "Open ${habit.name} details"
            )
    ) {
        // Habit name with subtle scale animation on press
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
        ) {
            Text(
                text = habit.name,
                fontSize = 32.sp,
                fontWeight = FontWeight.SemiBold,
                color = OnPrimaryLight,
                letterSpacing = (-0.5).sp
            )
        }
        
        // Month label
        Text(
            text = habit.monthLabel,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = MonthTextGray
        )
        
        // Week progress row with staggered animation
        WeekProgressRow(
            weeklyProgress = habit.weeklyProgress,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}