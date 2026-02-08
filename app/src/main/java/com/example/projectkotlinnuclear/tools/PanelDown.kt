package com.example.projectkotlinnuclear.tools

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person


@Composable
fun PanelDown(selectedTab: String, onCreateEvent: () -> Unit = {}, onHome: () -> Unit = {}, onMapEvent: () -> Unit = {}, onProfile: () -> Unit = {}) {
    NavigationBar(
        containerColor = Color.White,
        modifier = Modifier.height(90.dp)
    ) {
        NavigationBarItem(
            selected = selectedTab == "create",
            onClick = onCreateEvent,
            icon = { Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                Modifier.size(35.dp),
                tint = Color.Gray
            ) },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0xFFB2E2ED))
        )

        NavigationBarItem(
            selected = selectedTab == "home",
            onClick = onHome,
            icon = { Icon(
                imageVector = Icons.Default.Home,
                contentDescription = null,
                Modifier.size(35.dp),
                tint = Color.Gray
            ) },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0xFFB2E2ED))
        )

        NavigationBarItem(
            selected = selectedTab == "map",
            onClick = onMapEvent,
            icon = { Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = null,
                Modifier.size(35.dp),
                tint = Color.Gray
            ) },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0xFFB2E2ED))
        )

        NavigationBarItem(
            selected = selectedTab == "profile",
            onClick = onProfile,
            icon = { Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                Modifier.size(35.dp),
                tint = Color.Gray
            ) },
            colors = NavigationBarItemDefaults.colors(indicatorColor = Color(0xFFB2E2ED))
        )
    }
}