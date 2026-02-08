package com.example.projectkotlinnuclear.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.projectkotlinnuclear.tools.PanelDown
import com.yandex.mapkit.MapKitFactory
import com.yandex.mapkit.mapview.MapView

@Composable
fun Map(onHome: () -> Unit, onCreateEvent: () -> Unit, onProfile: () -> Unit) {
    var hasLocationPermission by remember { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        permissions ->
        hasLocationPermission = permissions.values.all { it }
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION))
    }

    Scaffold(
        bottomBar = {
            PanelDown(selectedTab = "map", onHome = onHome, onCreateEvent = onCreateEvent, onProfile = onProfile)
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {

            if (hasLocationPermission) {
                YandexMapContainer()
                MapOverlays()
            } else {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Для работы карты нужен доступ к местоположению")
                }
            }
        }
    }
}

@Composable
fun YandexMapContainer() {
    AndroidView(
        factory = { ctx ->
            MapView(ctx).apply {
                MapKitFactory.getInstance().onStart()
                val mapKit = MapKitFactory.getInstance()
                val userLocationLayer = mapKit.createUserLocationLayer(mapWindow)
                userLocationLayer.isVisible = true
            }
        },
        modifier = Modifier.fillMaxSize(),
        onRelease = { it.onStop() }
    )
}

@Composable
fun MapOverlays() {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(16.dp).statusBarsPadding(),
        shape = RoundedCornerShape(28.dp),
        color = Color.White.copy(alpha = 0.95f),
        shadowElevation = 4.dp
    ) {
        Column(modifier = Modifier.padding(bottom = 12.dp)) {
            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Поиск", color = Color.Gray) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = Color.Gray
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Фильтр", "Концерты", "Фестивали", "Кино").forEach { tag ->
                    AssistChip(
                        onClick = {},
                        label = { Text(tag, fontSize = 12.sp) },
                        shape = RoundedCornerShape(12.dp),
                        colors = AssistChipDefaults.assistChipColors(containerColor = Color(0xFFB2E2ED), labelColor = Color.Black),
                        border = null
                    )
                }
            }
        }
    }
}