package com.example.navigationdemo

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object Screen1 : NavKey

@Serializable
data object Screen2 : NavKey

@Serializable
data object Screen3 : NavKey

// Новый маршрут с аргументом
@Serializable
data class Screen3WithArgs(val message: String) : NavKey