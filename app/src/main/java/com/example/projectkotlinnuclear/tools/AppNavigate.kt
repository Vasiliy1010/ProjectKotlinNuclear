package com.example.projectkotlinnuclear.tools

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projectkotlinnuclear.screens.*

@Composable
fun AppNavigate() {
    val navController = rememberNavController()
    val events = listOf(
        Event(1, "Название мероприятия 1", "Краткое описание первого события", "Список Организаторов", "Полное описание"),
        Event(2, "Название мероприятия 2", "Краткое описание второго события", "Список Организаторов", "Полное описание"),
        Event(3, "Название мероприятия 3", "Краткое описание третьего события","Список Организаторов", "Полное описание")
    )

    NavHost(navController = navController, startDestination = "registration") {
        composable("registration") {
            LoginScreen(
                onLogin = { navController.navigate("login") },
                onSearchEvent = { navController.navigate("main_search") }
            )
        }

        composable("login") {
            LoginScreen2(
                onLogin2 = { navController.navigate("registration") },
                onSearchEvent = { navController.navigate("main_search") }
            )
        }

        composable("main_search") {
            SearchEvent(
                onMapEvent = { navController.navigate("map") },
                onEventDetail = { id -> navController.navigate("event_detail/$id") },
                onCreateEvent = { navController.navigate("create") },
                onProfile = { navController.navigate("profile") }
            )
        }

        composable("event_detail/{eventId}") { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId")?.toIntOrNull()
            val event = events.find { it.id == eventId }
            if (event != null) {
                EventDetail(
                    event = event,
                    onBack = { navController.popBackStack() },
                    onMapEvent = { navController.navigate("map") },
                    onHome = { navController.navigate("main_search") },
                    onCreateEvent = { navController.navigate("create") },
                    onProfile = { navController.navigate("profile") }
                )
            }
        }

        composable("map") {
            Map(
                onHome = { navController.navigate("main_search") },
                onCreateEvent = { navController.navigate("create") },
                onProfile = { navController.navigate("profile") }
            )
        }

        composable("create") {
            CreateEvent(
                onSearchEvent = { navController.navigate("main_search") },
                onMapEvent = { navController.navigate("map") },
                onProfile = { navController.navigate("profile") }
            )
        }

        composable("profile") {
            Profile(
                onHome = { navController.navigate("main_search") },
                onMapEvent = { navController.navigate("map") },
                onCreateEvent = { navController.navigate("create") }
            )
        }
    }
}