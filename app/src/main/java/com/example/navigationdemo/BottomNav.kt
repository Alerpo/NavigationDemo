package com.example.navigationdemo

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey

// Данные для вкладок нижней навигации
data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val route: NavKey
)

// Список вкладок
val bottomNavItems = listOf(
    BottomNavItem("Главная", Icons.Filled.Home, Screen1),
    BottomNavItem("Настройки", Icons.Filled.Settings, Screen2),
    BottomNavItem("Инфо", Icons.Filled.Info, Screen3)
)

@Composable
fun BottomNavigationBar(
    currentRoute: NavKey?,
    onNavigate: (NavKey) -> Unit
) {
    NavigationBar {
        bottomNavItems.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = currentRoute == item.route,
                onClick = { onNavigate(item.route) }
            )
        }
    }
}