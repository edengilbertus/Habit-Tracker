package com.habittracker.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.habittracker.ui.theme.NavIconActive
import com.habittracker.ui.theme.NavIconInactive

sealed class BottomNavItem(
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val route: String
) {
    object Home : BottomNavItem(Icons.Outlined.Home, "home")
    object Stats : BottomNavItem(Icons.Outlined.BarChart, "stats")
    object Profile : BottomNavItem(Icons.Outlined.Person, "profile")
}

@Composable
fun BottomNavBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Home icon
        IconButton(
            onClick = { onNavigate(BottomNavItem.Home.route) }
        ) {
            Icon(
                imageVector = BottomNavItem.Home.icon,
                contentDescription = "Home",
                tint = if (currentRoute == BottomNavItem.Home.route) NavIconActive else NavIconInactive,
                modifier = Modifier.size(28.dp)
            )
        }
        
        // Stats icon
        IconButton(
            onClick = { onNavigate(BottomNavItem.Stats.route) }
        ) {
            Icon(
                imageVector = BottomNavItem.Stats.icon,
                contentDescription = "Statistics",
                tint = if (currentRoute == BottomNavItem.Stats.route) NavIconActive else NavIconInactive,
                modifier = Modifier.size(28.dp)
            )
        }
        
        // Profile icon
        IconButton(
            onClick = { onNavigate(BottomNavItem.Profile.route) }
        ) {
            Icon(
                imageVector = BottomNavItem.Profile.icon,
                contentDescription = "Profile",
                tint = if (currentRoute == BottomNavItem.Profile.route) NavIconActive else NavIconInactive,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
fun AddButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add habit",
            tint = NavIconActive,
            modifier = Modifier.size(28.dp)
        )
    }
}