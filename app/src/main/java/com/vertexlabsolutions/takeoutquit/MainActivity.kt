package com.vertexlabsolutions.takeoutquit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.vertexlabsolutions.takeoutquit.ui.navigation.bottomNavItems
import com.vertexlabsolutions.takeoutquit.ui.screens.calendar.CalendarScreen
import com.vertexlabsolutions.takeoutquit.ui.screens.dashboard.DashboardScreen
import com.vertexlabsolutions.takeoutquit.ui.screens.settings.SettingsScreen
import com.vertexlabsolutions.takeoutquit.ui.screens.stats.StatsScreen
import com.vertexlabsolutions.takeoutquit.ui.theme.TakeoutQuitTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TakeoutQuitTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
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
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = bottomNavItems.first().route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(bottomNavItems[0].route) {
                DashboardScreen()
            }
            composable(bottomNavItems[1].route) {
                CalendarScreen()
            }
            composable(bottomNavItems[2].route) {
                StatsScreen()
            }
            composable(bottomNavItems[3].route) {
                SettingsScreen()
            }
        }
    }
}
