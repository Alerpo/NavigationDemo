package com.example.navigationdemo.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.example.navigationdemo.Screen1
import com.example.navigationdemo.Screen3

@Composable
fun Screen2Content(onNavigate: (NavKey) -> Unit, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("⚙️ Экран 2", fontSize = 32.sp, modifier = Modifier.padding(bottom = 24.dp))
        Button(onClick = { onNavigate(Screen3) }, modifier = Modifier.padding(bottom = 16.dp)) {
            Text("Перейти на Экран 3", fontSize = 18.sp)
        }
        Button(onClick = onBack) {
            Text("Назад", fontSize = 18.sp)
        }
    }
}