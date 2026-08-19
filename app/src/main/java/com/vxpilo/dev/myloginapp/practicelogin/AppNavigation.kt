package com.vxpilo.dev.myloginapp.practicelogin

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "sign up"
    ) {
        composable(route = "sign up") {
            //SignupScreen(navController)
        }
        composable(route = "log in") {
            LoginScreen(navController)
        }
        composable(route = "home") {
            HomeScreen(navController)
        }
    }

}