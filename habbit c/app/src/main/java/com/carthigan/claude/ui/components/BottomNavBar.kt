package com.carthigan.claude.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.carthigan.claude.R
import com.carthigan.claude.ui.theme.Black
import com.carthigan.claude.ui.theme.GrayDark

enum class NavItem {
    HOME, STATS, PROFILE
}

@Composable
fun BottomNavBar(
    selectedItem: NavItem,
    onItemSelected: (NavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp, horizontal = 48.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { onItemSelected(NavItem.HOME) }) {
            Icon(
                painter = painterResource(
                    id = if (selectedItem == NavItem.HOME) R.drawable.ic_home_filled else R.drawable.ic_home
                ),
                contentDescription = "Home",
                modifier = Modifier.size(24.dp),
                tint = if (selectedItem == NavItem.HOME) Black else GrayDark
            )
        }
        
        IconButton(onClick = { onItemSelected(NavItem.STATS) }) {
            Icon(
                painter = painterResource(
                    id = if (selectedItem == NavItem.STATS) R.drawable.ic_stats_filled else R.drawable.ic_stats
                ),
                contentDescription = "Stats",
                modifier = Modifier.size(24.dp),
                tint = if (selectedItem == NavItem.STATS) Black else GrayDark
            )
        }
        
        IconButton(onClick = { onItemSelected(NavItem.PROFILE) }) {
            Icon(
                painter = painterResource(
                    id = if (selectedItem == NavItem.PROFILE) R.drawable.ic_profile_filled else R.drawable.ic_profile
                ),
                contentDescription = "Profile",
                modifier = Modifier.size(24.dp),
                tint = if (selectedItem == NavItem.PROFILE) Black else GrayDark
            )
        }
    }
}
