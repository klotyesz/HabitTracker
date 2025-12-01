package com.example.habittracker.ui.screens

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.habittracker.data.HabitRepository
import com.example.habittracker.data.UserRepository

@Composable
fun LoginScreen(navController: NavController) {
    val context = LocalContext.current
    var rememberMe by remember { mutableStateOf(false) }
    var email by remember { mutableStateOf("admin@admin.com") }
    //var email = "admin@admin.com"
    //var password = "admin123"
    var password by remember { mutableStateOf("admin123") }
    var passwordVisible by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    Column(
        modifier= Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Bejelentkezés",style= MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))
        TextField(
            value = email,
            onValueChange = {email = it},
            label = {Text("Email")},
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )

        val emailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()
        Text(text = when {
            email.isEmpty() -> ""
            emailValid -> "Érvényes email"
            else -> "Hibás email formátum"
        }, color = if(emailValid) Color(0XFF00C853) else Color(0XFFD50000)
        )
        TextField(
            value = password,
            onValueChange = {password = it},
            label = {Text("Jelszó")},
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = if (passwordVisible)
                VisualTransformation.None
            else
                PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Default.Favorite
                else
                    Icons.Default.FavoriteBorder
                IconButton(onClick = {passwordVisible = !passwordVisible}){
                    Icon(imageVector = image, contentDescription = "")
                }
            }
        )
        Spacer(Modifier.height(12.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = rememberMe, onCheckedChange = {
                rememberMe = it
            })
            Text("Maradjak bejelentkezve")
        }

        Spacer(Modifier.height(20.dp))

        Button(onClick ={
            if(email == "admin@admin.com" &&
                password == "admin123" ){
                UserRepository.setRememberMe(context,rememberMe)
                navController.navigate(
                    "home"
                )

            }
            else{
                error = "Hibás email vagy jelszó"
            }
        },
            modifier = Modifier.fillMaxWidth()
        ){
            Text("Belépés")
        }
    }
}