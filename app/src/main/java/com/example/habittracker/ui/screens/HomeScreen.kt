package com.example.habittracker.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.habittracker.data.UserRepository

@Composable
fun HomeScreen (navController: NavController, email: String) {
    val context = LocalContext.current
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    Box(
    modifier = Modifier.fillMaxSize().padding(50.dp),
    contentAlignment = Alignment.TopStart

    ){
        Column(verticalArrangement = Arrangement.Center, horizontalAlignment = AbsoluteAlignment.Left)
        {
            AnimatedVisibility(visible = visible) {
                Text("Habit tracker", style = MaterialTheme.typography.headlineSmall)

            }
            Spacer(Modifier.height(16.dp))
            Text("Szokások: ")

            Button( onClick = {
                navController.navigate("settings")
            }) { Text("Beállítások") }

            Button(onClick = {
                UserRepository.setRememberMe(context,false)
                navController.navigate("login") {
                    popUpTo("home"){
                        inclusive = true
                    }
                }
            }) { Text("Kijelentkezés") }
        }

    }
}