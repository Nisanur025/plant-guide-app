package com.example.plantguide.ui.screens

import android.content.Context
import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.plantguide.AuthViewModel
import com.example.plantguide.ProfileViewModel
import com.example.plantguide.R
import com.example.plantguide.data.TaskRepository
import com.example.plantguide.model.NavItem
import com.example.plantguide.navigation.Screen
import com.example.plantguide.supabase
import com.example.plantguide.ui.components.CustomBottomBar
import com.example.plantguide.ui.screens.assistant.AssistantScreen
import com.example.plantguide.ui.screens.assistant.ChatMessage
import com.example.plantguide.ui.screens.assistant.components.KEY_CAPTURED_IMAGE
import com.example.plantguide.ui.screens.assistant.components.copyUriToCacheFile
import com.example.plantguide.ui.screens.assistant.sampleMessages
import com.example.plantguide.ui.screens.calendar.CalendarScreen
import com.example.plantguide.ui.screens.forgotpassword.ForgotPassword
import com.example.plantguide.ui.screens.home.HomeScreen
import com.example.plantguide.ui.screens.login.LoginScreen
import com.example.plantguide.ui.screens.mynotes.MyNotesScreen
import com.example.plantguide.ui.screens.myplants.MyPlantsScreen
import com.example.plantguide.ui.screens.notification.NotificationScreen
import com.example.plantguide.ui.screens.onboarding.OnBoardingScreen
import com.example.plantguide.ui.screens.photoanalysis.PhotoAnalysisDetailScreen
import com.example.plantguide.ui.screens.plantdetail.PlantDetailScreen
import com.example.plantguide.ui.screens.plantdetail.components.CameraScreen
import com.example.plantguide.ui.screens.plantingcalendar.PlantingCalendar
import com.example.plantguide.ui.screens.plantingcalendar.PlantingCalendarViewModel
import com.example.plantguide.ui.screens.profile.ProfileScreen
import com.example.plantguide.ui.screens.register.RegisterScreen
import com.example.plantguide.ui.screens.settings.SettingsScreen
import com.example.plantguide.ui.screens.splashscreen.SplashScreen
import com.example.plantguide.ui.theme.PlantGuideTheme
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainScreen() {
    val assistantMessages = remember {
        mutableStateListOf<ChatMessage>().apply { addAll(sampleMessages) }
    }
    val items = listOf(
        NavItem("Ana Sayfa", Screen.HomeScreen.route, R.drawable.ic_home, R.drawable.ic_home),
        NavItem("Bitkilerim", Screen.MyPlantsScreen.route, R.drawable.ic_leaf, R.drawable.ic_leaf),
        NavItem(
            "Takvim",
            Screen.CalendarScreen.route,
            R.drawable.ic_calendar,
            R.drawable.ic_calendar
        ),
        NavItem("Profil", Screen.ProfileScreen.route, R.drawable.ic_person, R.drawable.ic_person)
    )

    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val isCameraRoute = currentRoute?.startsWith("camera_screen") == true

    var pendingPhotoAfterCamera by remember { mutableStateOf(false) }
    var isDetailProcessing by remember { mutableStateOf(false) }

    DisposableEffect(navController) {
        val listener =
            NavController.OnDestinationChangedListener { _, destination: NavDestination, _ ->
                if (destination.route?.startsWith("camera_screen") == true) {
                    pendingPhotoAfterCamera = false
                }
            }
        navController.addOnDestinationChangedListener(listener)
        onDispose {
            navController.removeOnDestinationChangedListener(listener)
        }
    }

    val currentEntryCapturedImage by (backStackEntry?.savedStateHandle
        ?.getStateFlow<String?>(KEY_CAPTURED_IMAGE, null)
        ?.collectAsState()) ?: remember { mutableStateOf(null) }

    if (currentEntryCapturedImage != null) {
        pendingPhotoAfterCamera = false
    }

    val isAssistantWithPendingPhoto =
        currentRoute == Screen.AssistantScreen.route && currentEntryCapturedImage != null
    val isSplashRoute = currentRoute == Screen.SplashScreen.route
    val isOnBoardingRoute = currentRoute == Screen.OnBoardingScreen.route
    val isLoginRoute = currentRoute == Screen.LoginScreen.route
    val isForgotPasswordRoute = currentRoute == Screen.ForgotPasswordScreen.route
    val isRegisterRoute = currentRoute == Screen.RegisterScreen.route
    val isNotificationRoute = currentRoute == Screen.NotificationScreen.route
    val isSettingRoute = currentRoute == Screen.SettingsScreen.route
    val isPlantingCalendarRoute = currentRoute == Screen.PlantingCalendar.route
    val hideBottomBar = isSplashRoute ||
            isOnBoardingRoute ||
            isLoginRoute ||
            isRegisterRoute ||
            isNotificationRoute ||
            isForgotPasswordRoute ||
            isPlantingCalendarRoute ||
            isCameraRoute ||
            isSettingRoute ||
            isDetailProcessing ||
            pendingPhotoAfterCamera ||
            isAssistantWithPendingPhoto ||
            (currentRoute == Screen.PlantDetailScreen.route && currentEntryCapturedImage != null)

    val activeTabRoute = resolveActiveTabRoute(currentRoute)
    val selectedIndex = items.indexOfFirst { it.route == activeTabRoute }
    var rememberMe by rememberSaveable { mutableStateOf(false) }
    val context = LocalContext.current
    val taskError by TaskRepository.error.collectAsState()

    LaunchedEffect(currentRoute) {
        if (currentRoute == Screen.HomeScreen.route || currentRoute == Screen.CalendarScreen.route) {
            TaskRepository.load()
        }
    }

    LaunchedEffect(taskError) {
        taskError?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            TaskRepository.clearError()
        }
    }
    val prefs = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            AnimatedVisibility(
                visible = !hideBottomBar,
                enter = fadeIn(tween(700, easing = FastOutSlowInEasing)),
                exit = ExitTransition.None
            ) {
                CustomBottomBar(
                    items = items,
                    selectedIndex = selectedIndex,
                    onItemClick = { index -> navigateToTab(navController, items[index].route) },
                    onFabClick = { navigateToTab(navController, Screen.AssistantScreen.route) }
                )
            }
        }
    ) { innerPadding ->

        val fabOverhang = 32.dp
        val screenModifier = Modifier
            .fillMaxSize()
            .padding(
                top = innerPadding.calculateTopPadding(),
                bottom = (innerPadding.calculateBottomPadding() - fabOverhang)
                    .coerceAtLeast(0.dp)
            )

        Box(modifier = Modifier.fillMaxSize()) {
            NavHost(
                navController,
                Screen.SplashScreen.route,
                Modifier.fillMaxSize(),
                enterTransition = {
                    fadeIn(tween(700, easing = FastOutSlowInEasing)) +
                            scaleIn(tween(700, easing = FastOutSlowInEasing), initialScale = 0.88f)
                },
                exitTransition = {
                    fadeOut(tween(500, easing = FastOutSlowInEasing))
                },
                popEnterTransition = {
                    fadeIn(tween(700, easing = FastOutSlowInEasing)) +
                            scaleIn(tween(700, easing = FastOutSlowInEasing), initialScale = 0.88f)
                },
                popExitTransition = {
                    fadeOut(tween(500, easing = FastOutSlowInEasing))
                }
            ) {
                composable(Screen.HomeScreen.route) {
                    Box(screenModifier) {
                        HomeScreen(
                            onNotificationClick = { navController.navigate(Screen.NotificationScreen.route) },
                            onOpenCamera = { navController.navigate(Screen.CameraScreen.createRoute()) },
                            onCalendarClick = {
                                navigateToTab(
                                    navController,
                                    Screen.CalendarScreen.route
                                )
                            },
                            onPlantingCalendarClick = {
                                navigateToTab(
                                    navController,
                                    Screen.PlantingCalendar.route
                                )
                            },
                            onJournalClick = { navController.navigate(Screen.MyNotesScreen.route) }
                        )
                    }
                }
                composable(Screen.MyPlantsScreen.route) {
                    Box(screenModifier) {
                        MyPlantsScreen(onPlantClick = { id ->
                            navController.navigate(Screen.PlantDetailScreen.createRoute(id))
                        })
                    }
                }
                composable(Screen.AssistantScreen.route) { entry ->
                    val captured by entry.savedStateHandle
                        .getStateFlow<String?>(KEY_CAPTURED_IMAGE, null)
                        .collectAsState()

                    AssistantScreen(
                        contentPadding = innerPadding,
                        messages = assistantMessages,
                        capturedImagePath = captured,
                        onCapturedImageConsumed = {
                            entry.savedStateHandle[KEY_CAPTURED_IMAGE] = null
                            pendingPhotoAfterCamera = false
                        },
                        onOpenCamera = { navController.navigate(Screen.CameraScreen.createRoute()) },
                        onBack = dropUnlessResumed {
                            pendingPhotoAfterCamera = false
                            if (!navController.popBackStack()) {
                                navigateToTab(navController, Screen.HomeScreen.route)
                            }
                        }
                    )
                }
                composable(Screen.CalendarScreen.route) {
                    Box(screenModifier) {
                        CalendarScreen(
                            onNotesClick = {
                                navigateToTab(
                                    navController,
                                    Screen.MyNotesScreen.route
                                )
                            }
                        )
                    }
                }
                composable(Screen.ProfileScreen.route) {
                    val profileViewModel: ProfileViewModel = viewModel()
                    val context = LocalContext.current

                    LaunchedEffect(Unit) { profileViewModel.load() }

                    LaunchedEffect(profileViewModel.message) {
                        if (profileViewModel.message.isNotEmpty()) {
                            Toast.makeText(context, profileViewModel.message, Toast.LENGTH_LONG)
                                .show()
                            profileViewModel.clearMessage()
                        }
                    }

                    Box(screenModifier) {
                        ProfileScreen(
                            name = profileViewModel.name,
                            email = profileViewModel.email,
                            onSaveProfile = profileViewModel::save,
                            onAssistantClick = {
                                navigateToTab(
                                    navController,
                                    Screen.AssistantScreen.route
                                )
                            },
                            onSettingsClick = { navController.navigate(Screen.SettingsScreen.route) }
                        )
                    }
                }
                composable(Screen.SettingsScreen.route) {
                    val scope = rememberCoroutineScope()
                    Box(screenModifier) {
                        SettingsScreen(
                            onBack = dropUnlessResumed {
                                navController.popBackStack()
                            },
                            onLogout = {
                                scope.launch{
                                    try{
                                        supabase.auth.signOut()
                                    }catch(e : Exception){
                                        // internet yoksa bile telefondaki oturumu sil
                                        supabase.auth.clearSession()
                                    }
                                }
                                prefs.edit().putBoolean("remember_me",false).apply()
                                rememberMe = false
                                assistantMessages.clear()
                                TaskRepository.clear()
                                assistantMessages.addAll(sampleMessages)

                                navController.navigate(Screen.LoginScreen.route) {
                                    popUpTo(navController.graph.id) { inclusive = true }
                                }

                                items.forEach { navController.clearBackStack(it.route) }
                            }
                        )
                    }
                }
                composable(Screen.NotificationScreen.route) {
                    Box(screenModifier) {
                        NotificationScreen(onBack = dropUnlessResumed { navController.popBackStack() })
                    }
                }
                composable(
                    route = Screen.PlantDetailScreen.route,
                    arguments = listOf(navArgument("plantId") { type = NavType.StringType })
                ) { entry ->
                    val captured by entry.savedStateHandle
                        .getStateFlow<String?>(KEY_CAPTURED_IMAGE, null)
                        .collectAsState()

                    val isDetailFullScreen =
                        isDetailProcessing || captured != null || pendingPhotoAfterCamera

                    Box(
                        modifier = if (isDetailFullScreen) {
                            Modifier.fillMaxSize()
                        } else {
                            screenModifier
                        }
                    ) {
                        PlantDetailScreen(
                            plantId = entry.arguments?.getString("plantId"),
                            capturedImagePath = captured,
                            onCapturedImageConsumed = {
                                entry.savedStateHandle[KEY_CAPTURED_IMAGE] = null
                                pendingPhotoAfterCamera = false
                            },
                            onProcessingChanged = { processing -> isDetailProcessing = processing },
                            onBack = dropUnlessResumed {
                                pendingPhotoAfterCamera = false
                                isDetailProcessing = false
                                navController.popBackStack()
                            },
                            onOpenCamera = { plantName ->
                                navController.navigate(Screen.CameraScreen.createRoute(plantName))
                            },
                            onSeeAllPhotoAnalysis = {
                                navController.navigate(Screen.PhotoAnalysisDetailScreen.route)
                            }
                        )
                    }
                }

                composable(
                    route = Screen.CameraScreen.route,
                    arguments = listOf(
                        navArgument("plantName") {
                            type = NavType.StringType
                            nullable = true
                            defaultValue = null
                        }
                    ),
                    enterTransition = {
                        fadeIn(tween(700, easing = FastOutSlowInEasing)) +
                                scaleIn(
                                    tween(700, easing = FastOutSlowInEasing),
                                    initialScale = 0.88f
                                )
                    },
                    popExitTransition = {
                        fadeOut(tween(500, easing = FastOutSlowInEasing))
                    }
                ) { entry ->
                    val context = LocalContext.current
                    val scope = rememberCoroutineScope()

                    fun finishWith(path: String?) {
                        if (navController.currentBackStackEntry != entry) return

                        if (path != null) {
                            pendingPhotoAfterCamera = true
                            navController.previousBackStackEntry
                                ?.savedStateHandle?.set(KEY_CAPTURED_IMAGE, path)
                        } else {
                            pendingPhotoAfterCamera = false
                        }
                        navController.popBackStack()
                    }

                    CameraScreen(
                        plantName = entry.arguments?.getString("plantName"),
                        onClose = dropUnlessResumed {
                            pendingPhotoAfterCamera = false
                            navController.popBackStack()
                        },
                        onPhotoTaken = { file -> finishWith(file.absolutePath) },
                        onImagePicked = { uri ->
                            scope.launch { finishWith(copyUriToCacheFile(context, uri)) }
                        }
                    )
                }
                composable(Screen.PhotoAnalysisDetailScreen.route) {
                    Box(screenModifier) {
                        PhotoAnalysisDetailScreen(onBack = dropUnlessResumed { navController.popBackStack() })
                    }
                }
                composable(Screen.MyNotesScreen.route) {
                    Box(screenModifier) {
                        MyNotesScreen(onBack = dropUnlessResumed { navController.popBackStack() })
                    }
                }
                composable(Screen.PlantingCalendar.route) {
                    val plantingViewModel: PlantingCalendarViewModel = viewModel()
                    val plantingUiState by plantingViewModel.uiState.collectAsStateWithLifecycle()

                    Box(screenModifier) {
                        PlantingCalendar(
                            uiState = plantingUiState,
                            onRetry = plantingViewModel::load,
                            onBack = dropUnlessResumed { navController.popBackStack() }
                        )
                    }
                }
                composable(Screen.SplashScreen.route) {
                    val context = LocalContext.current
                    val scope = rememberCoroutineScope()

                    SplashScreen(
                        modifier = Modifier.fillMaxSize(),
                        onFinished = {
                            scope.launch {
                                supabase.auth.awaitInitialization()
                                val prefs =
                                    context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
                                val rememberMe = prefs.getBoolean("remember_me", false)
                                val onboardingDone = prefs.getBoolean("onboarding_done", false)
                                val hasSession = supabase.auth.currentSessionOrNull() != null

                                if (hasSession && !rememberMe) supabase.auth.clearSession()

                                val target = when {
                                    !onboardingDone -> Screen.OnBoardingScreen.route
                                    hasSession && rememberMe -> Screen.HomeScreen.route
                                    else -> Screen.LoginScreen.route
                                }

                                navController.navigate(target) {
                                    popUpTo(Screen.SplashScreen.route) { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        }
                    )
                }
                composable(Screen.OnBoardingScreen.route) {
                    val context = LocalContext.current
                    val goLogin: () -> Unit = {
                        context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
                            .edit()
                            .putBoolean("onboarding_done", true)
                            .apply()

                        navController.navigate(Screen.LoginScreen.route) {
                            popUpTo(Screen.OnBoardingScreen.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }

                    OnBoardingScreen(
                        onSkipClick = goLogin,
                        onFinished = goLogin
                    )
                }


                composable(Screen.LoginScreen.route) {
                    var email by rememberSaveable { mutableStateOf("") }
                    val passwordState = rememberTextFieldState()
                    val authViewModel: AuthViewModel = viewModel()

                    LoginScreen(
                        email = email,
                        onEmailChange = { email = it },
                        passwordState = passwordState,
                        sunucuMesaji = authViewModel.message,
                        onForgotPasswordClick = { navController.navigate(Screen.ForgotPasswordScreen.route) },
                        onRegisterClick = { navController.navigate(Screen.RegisterScreen.route) },
                        rememberMe = rememberMe,
                        onRememberMeChange = { rememberMe = it },
                        onLoginClick = {
                            authViewModel.signIn(email, passwordState.text.toString()) {
                                prefs.edit().putBoolean("remember_me", rememberMe).apply()
                                navController.navigate(Screen.HomeScreen.route) {
                                    popUpTo(Screen.LoginScreen.route) { inclusive = true }
                                }
                            }
                        }
                    )
                }

                composable(Screen.ForgotPasswordScreen.route) {
                    var email by rememberSaveable { mutableStateOf("") }
                    ForgotPassword(
                        email = email,
                        onEmailChange = { email = it },
                        onBack = dropUnlessResumed { navController.popBackStack() }
                    )
                }

                composable(Screen.RegisterScreen.route) {
                    var nameSurname by rememberSaveable { mutableStateOf("") }
                    var email by rememberSaveable { mutableStateOf("") }
                    val passwordState = remember { TextFieldState() }
                    val passwordAgainState = remember { TextFieldState() }
                    val authViewModel: AuthViewModel = viewModel()
                    val context = LocalContext.current

                    RegisterScreen(
                        nameSurname = nameSurname,
                        email = email,
                        passwordState = passwordState,
                        passwordAgainState = passwordAgainState,
                        onNameSurnameChange = { nameSurname = it },
                        onEmailChange = { email = it },
                        onLoginClick = { navController.navigate(Screen.LoginScreen.route) },
                        serverMessage = authViewModel.message,
                        onRegisterClick = {
                            authViewModel.signUp(
                                nameSurname,
                                email,
                                passwordState.text.toString()
                            ) {
                                Toast.makeText(
                                    context,
                                    "Kayıt başarılı, giriş yapabilirsin.",
                                    Toast.LENGTH_SHORT
                                ).show()
                                navController.navigate(Screen.LoginScreen.route) {
                                    popUpTo(Screen.LoginScreen.route) { inclusive = true }
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}

private fun resolveActiveTabRoute(currentRoute: String?): String? {
    return when (currentRoute) {
        Screen.HomeScreen.route,
        Screen.NotificationScreen.route,
        Screen.MyNotesScreen.route -> Screen.HomeScreen.route

        Screen.MyPlantsScreen.route,
        Screen.PlantDetailScreen.route,
        Screen.PhotoAnalysisDetailScreen.route -> Screen.MyPlantsScreen.route

        Screen.CalendarScreen.route -> Screen.CalendarScreen.route

        Screen.ProfileScreen.route,
        Screen.SettingsScreen.route -> Screen.ProfileScreen.route

        else -> currentRoute
    }
}

private fun AnimatedContentTransitionScope<NavBackStackEntry>.direction(
    tabs: List<String>
): Int {
    val from = tabs.indexOf(initialState.destination.route)
    val to = tabs.indexOf(targetState.destination.route)
    return if (from >= 0 && to >= 0 && to < from) -1 else 1
}

private fun navigateToTab(navController: NavController, route: String) {
    val currentRoute = navController.currentDestination?.route
    if (currentRoute == route) return

    val popped = navController.popBackStack(route, inclusive = false)
    if (!popped) {
        navController.navigate(route) {
            popUpTo(navController.graph.startDestinationId) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    PlantGuideTheme {
        MainScreen()
    }
}