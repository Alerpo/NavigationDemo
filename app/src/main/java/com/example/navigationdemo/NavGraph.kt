package com.example.navigationdemo

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.navigationdemo.ui.screens.Screen1Content
import com.example.navigationdemo.ui.screens.Screen2Content
import com.example.navigationdemo.ui.screens.Screen3Content
import com.example.navigationdemo.ui.screens.Screen3WithArgsContent

@Composable
fun AppNav() {
    val backStack = rememberNavBackStack(Screen1)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                Screen1 -> NavEntry(key) {
                    Screen1Content(onNavigate = { backStack.add(it) })
                }
                Screen2 -> NavEntry(key) {
                    Screen2Content(
                        onNavigate = { backStack.add(it) },
                        onBack = { backStack.removeLastOrNull() }
                    )
                }
                Screen3 -> NavEntry(key) {
                    Screen3Content(onBack = { backStack.removeLastOrNull() })
                }
                is Screen3WithArgs -> NavEntry(key) {
                    Screen3WithArgsContent(
                        message = key.message,
                        onBack = { backStack.removeLastOrNull() }
                    )
                }
                else -> NavEntry(key) { }  // ← Добавлена ветка else
            }
        }
    )
}