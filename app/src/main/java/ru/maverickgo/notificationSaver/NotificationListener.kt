package ru.maverickgo.notificationSaver

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.ComponentName
import android.os.Build
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import androidx.core.app.NotificationCompat
import android.content.Context
import android.os.PowerManager

class NotificationListener : NotificationListenerService() {
    private val repostChannelId = "reposted_notif_channel"
    private var notificationIdCounter = 1

    override fun onListenerConnected() {
        super.onListenerConnected()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                repostChannelId,
                "Перехваченные уведомления",
                NotificationManager.IMPORTANCE_HIGH
            )
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        if (sbn.packageName == packageName) return
        if (!sbn.isClearable) return

        val extras = sbn.notification.extras
        val title = extras.getString(Notification.EXTRA_TITLE) ?: sbn.packageName
        val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()
            ?: extras.getCharSequenceArray(Notification.EXTRA_TEXT_LINES)?.lastOrNull()?.toString()
            ?: return

        // 1. Будим CPU на 2 секунды, чтобы система не отложила отправку
        val powerManager = getSystemService(Context.POWER_SERVICE) as PowerManager
        val wakeLock = powerManager.newWakeLock(
            PowerManager.PARTIAL_WAKE_LOCK,
            "NotificationSaver::RepostWakeLock"
        )
        wakeLock.acquire(2000L)

        try {
            // 2. Смахиваем исходное уведомление
            cancelNotification(sbn.key)

            // 3. Отправляем от своего приложения с высоким приоритетом
            val notification = NotificationCompat.Builder(this, repostChannelId)
                .setContentTitle(title)
                .setContentText(text)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setPriority(NotificationCompat.PRIORITY_HIGH) // Важно для мгновенного показа
                .setCategory(NotificationCompat.CATEGORY_MESSAGE)
                .setAutoCancel(true)
                .build()

            getSystemService(NotificationManager::class.java).notify(notificationIdCounter++, notification)
        } finally {
            if (wakeLock.isHeld) {
                wakeLock.release()
            }
        }
    }

    override fun onListenerDisconnected() {
        super.onListenerDisconnected()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            requestRebind(ComponentName(this, NotificationListener::class.java))
        }
    }
}
