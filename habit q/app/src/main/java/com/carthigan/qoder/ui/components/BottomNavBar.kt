package com.carthigan.qoder.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carthigan.qoder.ui.theme.LightBackground
import com.carthigan.qoder.ui.theme.NavIconActive
import com.carthigan.qoder.ui.theme.NavIconInactive
import com.carthigan.qoder.ui.theme.QoderTheme

sealed class BottomNavItem(
    val route: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
    val contentDescription: String
) {
    data object Home : BottomNavItem(
        route = "home",
        icon = Icons.Outlined.Home,
        selectedIcon = Icons.Filled.Home,
        contentDescription = "Home"
    )
    
    data object Stats : BottomNavItem(
        route = "stats",
        icon = Icons.Outlined.Home, // Placeholder, we'll use custom
        selectedIcon = Icons.Filled.Home,
        contentDescription = "Stats"
    )
    
    data object Profile : BottomNavItem(
        route = "profile",
        icon = Icons.Outlined.Person,
        selectedIcon = Icons.Filled.Person,
        contentDescription = "Profile"
    )
}

@Composable
fun BottomNavBar(
    selectedItem: Int = 0,
    onItemSelected: (Int) -> Unit = {}
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = LightBackground
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp, horizontal = 60.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Home icon
            IconButton(onClick = { onItemSelected(0) }) {
                Icon(
                    imageVector = if (selectedItem == 0) Icons.Filled.Home else Icons.Outlined.Home,
                    contentDescription = "Home",
                    modifier = Modifier.size(28.dp),
                    tint = if (selectedItem == 0) NavIconActive else NavIconInactive
                )
            }
            
            // Stats icon (bar chart)
            IconButton(onClick = { onItemSelected(1) }) {
                StatsIcon(
                    isSelected = selectedItem == 1,
                    tint = if (selectedItem == 1) NavIconActive else NavIconInactive
                )
            }
            
            // Profile icon
            IconButton(onClick = { onItemSelected(2) }) {
                Icon(
                    imageVector = if (selectedItem == 2) Icons.Filled.Person else Icons.Outlined.Person,
                    contentDescription = "Profile",
                    modifier = Modifier.size(28.dp),
                    tint = if (selectedItem == 2) NavIconActive else NavIconInactive
                )
            }
        }
    }
}

@Composable
fun StatsIcon(
    isSelected: Boolean,
    tint: Color,
    modifier: Modifier = Modifier
) {
    androidx.compose.foundation.Canvas(
        modifier = modifier.size(28.dp)
    ) {
        val barWidth = 4.dp.toPx()
        val spacing = 6.dp.toPx()
        val heights = listOf(0.4f, 0.7f, 1f)
        val totalWidth = (barWidth * 3) + (spacing * 2)
        val startX = (size.width - totalWidth) / 2
        
        heights.forEachIndexed { index, heightRatio ->
            val barHeight = size.height * heightRatio * 0.7f
            val x = startX + (index * (barWidth + spacing))
            val y = size.height - barHeight - (size.height * 0.1f)
            
            drawRoundRect(
                color = tint,
                topLeft = androidx.compose.ui.geometry.Offset(x, y),
                size = androidx.compose.ui.geometry.Size(barWidth, barHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(2.dp.toPx())
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BottomNavBarPreview() {
    QoderTheme(darkTheme = false) {
        BottomNavBar()
    }
}
