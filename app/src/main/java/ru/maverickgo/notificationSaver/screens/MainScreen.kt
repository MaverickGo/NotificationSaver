package ru.maverickgo.notificationSaver.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import ru.maverickgo.notificationSaver.AppEvent
import ru.maverickgo.notificationSaver.AppEventBus
import ru.maverickgo.notificationSaver.R

@Composable
fun MainScreen(paddingValues: PaddingValues) {
    TopBar()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    TopAppBar(
        title = {
            Text(
                text = "NotifiSaver",
                fontWeight = FontWeight.Bold
            )
        },
        actions = {
            // Кнопка "Фильтры"
            IconButton(
                onClick = {
                    AppEventBus.post(AppEvent.OpenFilters)
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.filter_128),
                    contentDescription = "Фильтры"
                )
            }
            // Кнопка "Настройки"
            IconButton(
                onClick = {
                    AppEventBus.post(AppEvent.OpenSettings)
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.settings_128),
                    contentDescription = "Настройки"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    )
}