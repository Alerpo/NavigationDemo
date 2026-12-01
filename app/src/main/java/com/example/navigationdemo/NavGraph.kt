package com.example.navigationdemo

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.navigationdemo.ui.screens.Screen1Content
import com.example.navigationdemo.ui.screens.Screen2Content
import com.example.navigationdemo.ui.screens.Screen3Content
import com.example.navigationdemo.ui.screens.Screen3WithArgsContent

@Composable
fun AppNav() {
    val backStack = rememberNavBackStack(Screen1)
    val currentRoute = backStack.lastOrNull()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    if (currentRoute != route) backStack.add(route)
                }
            )
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            modifier = Modifier.padding(innerPadding),
            entryProvider = entryProvider {
                entry<Screen1> {
                    Screen1Content(onNavigate = { backStack.add(it) })
                }
                entry<Screen2> {
                    Screen2Content(
                        onNavigate = { backStack.add(it) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }
                entry<Screen3> {
                    Screen3Content(onBack = { backStack.removeLastOrNull() })
                }
                entry<Screen3WithArgs> { key ->
                    Screen3WithArgsContent(
                        message = key.message,
                        onBack = { backStack.removeLastOrNull() }
                    )
                }
            }
        )
    }
}