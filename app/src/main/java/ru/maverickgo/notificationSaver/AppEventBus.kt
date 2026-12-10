package ru.maverickgo.notificationSaver

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.filterIsInstance

sealed interface AppEvent {
    data object OpenFilters : AppEvent
    data object OpenSettings : AppEvent
}

object AppEventBus {
    private val _events = MutableSharedFlow<AppEvent>(extraBufferCapacity = 64)

    val events = _events.asSharedFlow()

    fun post(event: AppEvent) {
        _events.tryEmit(event)
    }

    inline fun <reified T : AppEvent> subscribe() = events.filterIsInstance<T>()
}
