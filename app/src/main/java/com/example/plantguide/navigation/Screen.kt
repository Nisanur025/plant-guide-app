package com.example.plantguide.navigation

import android.net.Uri

sealed class Screen(val route:String) {
    object HomeScreen: Screen("home_screen")
    object MyPlantsScreen: Screen("my_plants_screen")
    object AssistantScreen : Screen("assistant")
    object CalendarScreen : Screen("calendar_screen")
    object ProfileScreen : Screen("profile_screen")
    object SettingsScreen : Screen("settings")
    object NotificationScreen : Screen("notification")
    object PlantDetailScreen : Screen("plants_detail_screen/{plantId}") {
        fun createRoute(plantId: Any) = "plants_detail_screen/$plantId"
    }
    data object CameraScreen : Screen("camera_screen?plantName={plantName}") {
        fun createRoute(plantName: String? = null) =
            if (plantName.isNullOrBlank()) "camera_screen"
            else "camera_screen?plantName=${Uri.encode(plantName)}"
    }
    object PhotoAnalysisDetailScreen : Screen("photo_analysis_detail")
    object MyNotesScreen: Screen("my_notes_screen")
    object PlantingCalendar: Screen("planting_calendar")
    object SplashScreen: Screen("splash_screen")
    object OnBoardingScreen: Screen("onboarding_screen")
    object LoginScreen: Screen("login_screen")
    object ForgotPasswordScreen: Screen("forgot_password_screen")
    object RegisterScreen: Screen("register_screen")
}