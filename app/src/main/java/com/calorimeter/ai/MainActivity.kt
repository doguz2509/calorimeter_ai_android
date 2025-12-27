package com.calorimeter.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.calorimeter.ai.ui.theme.CalorimeterAITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalorimeterAITheme {
                CalorimeterApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalorimeterApp() {
    val navController = rememberNavController()
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStack?.destination?.route
    
    Scaffold(
        bottomBar = {
            if (currentRoute != Screen.Onboarding.route) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == Screen.MealInput.route,
                        onClick = { navController.navigate(Screen.MealInput.route) },
                        icon = { Icon(painterResource(android.R.drawable.ic_input_add), "Add Meal") },
                        label = { Text("Add Meal") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == Screen.Today.route,
                        onClick = { navController.navigate(Screen.Today.route) },
                        icon = { Icon(painterResource(android.R.drawable.ic_menu_day), "Today") },
                        label = { Text("Today") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == Screen.History.route,
                        onClick = { navController.navigate(Screen.History.route) },
                        icon = { Icon(painterResource(android.R.drawable.ic_menu_recent_history), "History") },
                        label = { Text("History") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == Screen.Profile.route,
                        onClick = { navController.navigate(Screen.Profile.route) },
                        icon = { Icon(painterResource(android.R.drawable.ic_menu_myplaces), "Profile") },
                        label = { Text("Profile") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Onboarding.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Onboarding.route) {
                OnboardingScreen(onComplete = {
                    navController.navigate(Screen.MealInput.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                })
            }
            composable(Screen.MealInput.route) {
                MealInputScreen()
            }
            composable(Screen.Today.route) {
                TodayScreen()
            }
            composable(Screen.History.route) {
                HistoryScreen()
            }
            composable(Screen.Profile.route) {
                ProfileScreen()
            }
        }
    }
}

// Navigation routes
sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object MealInput : Screen("meal_input")
    object Today : Screen("today")
    object History : Screen("history")
    object Profile : Screen("profile")
}

// Placeholder screens (to be implemented)
@Composable
fun OnboardingScreen(onComplete: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Welcome to Calorimeter AI", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onComplete) {
            Text("Get Started")
        }
    }
}

@Composable
fun MealInputScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Meal Input Screen", style = MaterialTheme.typography.headlineMedium)
        Text("Add text/voice/photo input here", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun TodayScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Today's Meals", style = MaterialTheme.typography.headlineMedium)
        Text("Daily report view", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun HistoryScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("History", style = MaterialTheme.typography.headlineMedium)
        Text("Browse past meals", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Profile", style = MaterialTheme.typography.headlineMedium)
        Text("User settings and info", style = MaterialTheme.typography.bodyLarge)
    }
}
