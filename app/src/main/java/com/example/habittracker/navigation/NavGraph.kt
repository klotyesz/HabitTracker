package com.example.habittracker.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habittracker.data.HabitRepository
import com.example.habittracker.data.UserRepository
import com.example.habittracker.ui.screens.HomeScreen
import com.example.habittracker.ui.screens.LoginScreen
import com.example.habittracker.ui.screens.SettingsScreen


@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val user = UserRepository.loadUser(context)
    val remembered = UserRepository.isRemembered(context)
    val startDestination = if(user != null && remembered)"home" else "login"

    NavHost(navController, startDestination = startDestination){
        composable ("login"){
            LoginScreen(navController)
        }
        composable ("home") {
                backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            HomeScreen(navController,email)
        }
        composable ("settings"){
            SettingsScreen(navController)
        }


    }
}