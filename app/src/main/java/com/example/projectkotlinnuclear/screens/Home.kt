package com.example.projectkotlinnuclear.screens

import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.example.projectkotlinnuclear.tools.PanelDown
import com.example.projectkotlinnuclear.R

data class Event(
    val id: Int,
    val title: String,
    val description: String,
    val organisers: String,
    val fullDescription: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchEvent(onEventDetail: (Int) -> Unit, onMapEvent: () -> Unit, onCreateEvent: () -> Unit, onProfile: () -> Unit) {
    val view = LocalView.current
    var searching by remember { mutableStateOf("") }
    val events = listOf(
        Event(1, "Название мероприятия", "Краткое описание", "Список Организаторов", "Полное описание"),
        Event(2, "Название мероприятия", "Краткое описание", "Список Организаторов", "Полное описание"),
        Event(3, "Название мероприятия", "Краткое описание", "Список Организаторов", "Полное описание")
    )

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    Scaffold(
        bottomBar = {
            PanelDown(selectedTab = "home", onMapEvent = onMapEvent, onCreateEvent = onCreateEvent, onProfile = onProfile)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).background(Color(0xFFEFEFEF)).padding(16.dp)
        ) {
            TextField(
                value = searching,
                onValueChange = { searching = it },
                placeholder = { Text("Поиск", fontSize = 20.sp, color = Color.Gray) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = Color.Gray
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(events) { event ->
                    EventCard(event = event, onClick = { onEventDetail(event.id) })
                }
            }
        }
    }
}

