package ru.maverickgo.notificationSaver

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import ru.maverickgo.notificationSaver.screens.AddFilterScreen
import ru.maverickgo.notificationSaver.screens.MainScreen
import ru.maverickgo.notificationSaver.screens.SettingsScreen

enum class Screen {
    Main, AddFilter, Settings
}

@Composable
fun ScreensContainer() {
    val currentScreen by remember { mutableStateOf(Screen.Main) }
    Scaffold() { paddingValues ->
        when (currentScreen) {
            Screen.Main -> MainScreen(paddingValues)
            Screen.AddFilter -> AddFilterScreen(paddingValues)
            Screen.Settings -> SettingsScreen(paddingValues)
        }
    }
}