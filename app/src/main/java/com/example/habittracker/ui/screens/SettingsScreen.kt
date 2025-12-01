package com.example.habittracker.ui.screens

import android.app.Application
import android.text.style.BackgroundColorSpan
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.habittracker.data.UserRepository

@Composable
fun SettingsScreen(navController: NavController) {

    val context = LocalContext.current

    val user = remember { UserRepository.loadUser(context) }
    var switchDarkMode by remember { mutableStateOf(user?.darkMode ?: false) }

    // Háttérszín a témából:
    val backgroundColor = MaterialTheme.colorScheme.background

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)   // <<< Itt színezzük át a hátteret!
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text("Beállítások", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        Row {

            Text("Sötét mód", modifier = Modifier.weight(1f))

            Switch(
                checked = switchDarkMode,
                onCheckedChange = { isChecked ->
                    switchDarkMode = isChecked

                    Modifier.background(Color(0,0,0))
                    // Mentés
                    //user?.darkMode = isChecked
                    //UserRepository.saveUser(context, user!!)
                }
            )
        }
    }
}