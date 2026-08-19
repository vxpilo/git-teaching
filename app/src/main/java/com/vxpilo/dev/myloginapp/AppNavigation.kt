package com.vxpilo.dev.myloginapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vxpilo.dev.myloginapp.practicelogin.SignupScreen
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "signup"
    ) {
        composable("signup") {
            com.vxpilo.dev.myloginapp.practicelogin.SignupScreen(navController)
        }
        composable("login") {
            LoginScreen(navController)
        }
        composable("home") {
            HomeScreen(navController)
        }
    }
}