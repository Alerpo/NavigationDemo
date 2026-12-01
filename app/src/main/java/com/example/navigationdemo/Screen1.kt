package com.example.navigationdemo.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.example.navigationdemo.Screen2
import com.example.navigationdemo.Screen3WithArgs

@Composable
fun Screen1Content(onNavigate: (NavKey) -> Unit) {
    var name by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("🏠 Экран 1", fontSize = 32.sp, modifier = Modifier.padding(bottom = 24.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Введите имя") },
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Button(
            onClick = { onNavigate(Screen3WithArgs("Привет, $name!")) },
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Перейти на Экран 3 с именем", fontSize = 16.sp)
        }

        Button(onClick = { onNavigate(Screen2) }) {
            Text("Перейти на Экран 2", fontSize = 16.sp)
        }
    }
}