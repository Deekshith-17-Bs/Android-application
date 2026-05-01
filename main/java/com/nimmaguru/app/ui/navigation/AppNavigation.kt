package com.nimmaguru.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.nimmaguru.app.R
import com.nimmaguru.app.ui.screens.*
import com.nimmaguru.app.viewmodel.NimmaGuruViewModel
import com.nimmaguru.app.data.model.UserRole

sealed class Screen(val route: String, val resourceId: Int, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Login : Screen("login", R.string.app_name, Icons.Filled.Person)
    object Register : Screen("register", R.string.app_name, Icons.Filled.Person)
    
    object Search : Screen("search", R.string.search_mentor, Icons.Filled.Search)
    object Profile : Screen("profile", R.string.guru_profile, Icons.Filled.Person)
    object Calendar : Screen("calendar", R.string.class_calendar, Icons.Filled.DateRange)
    object WallOfFame : Screen("wall_of_fame", R.string.wall_of_fame, Icons.Filled.Star)
}

@Composable
fun AppNavigation(viewModel: NimmaGuruViewModel = viewModel()) {
    val navController = rememberNavController()
    val currentRole by viewModel.userRole.collectAsState()

    val guruItems = listOf(Screen.Profile, Screen.Calendar)
    val studentItems = listOf(Screen.Search, Screen.Calendar, Screen.WallOfFame)
    
    val currentItems = when (currentRole) {
        UserRole.GURU -> guruItems
        UserRole.STUDENT -> studentItems
        else -> emptyList()
    }

    Scaffold(
        bottomBar = {
            if (currentRole != null) {
                NavigationBar {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentDestination = navBackStackEntry?.destination
                    currentItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = null) },
                            label = { Text(stringResource(id = screen.resourceId)) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Login.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Login.route) { LoginScreen(navController, viewModel) }
            composable(Screen.Register.route) { RegisterScreen(navController, viewModel) }
            
            composable(Screen.Search.route) { SearchScreen(navController, viewModel) }
            composable(Screen.Profile.route) { GuruProfileScreen(navController, viewModel) }
            composable(Screen.Calendar.route) { CalendarScreen(navController, viewModel) }
            composable(Screen.WallOfFame.route) { WallOfFameScreen(navController, viewModel) }
        }
    }
}
