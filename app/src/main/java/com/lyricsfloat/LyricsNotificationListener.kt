
package com.lyricsfloat

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Intent

class LyricsNotificationListener : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val extras = sbn.notification.extras

        val title = extras.getCharSequence("android.title")?.toString()
        val artist = extras.getCharSequence("android.text")?.toString()

        if (title != null && artist != null) {
            val intent = Intent(this, LyricsWidgetProvider::class.java).apply {
                action = "com.lyricsfloat.NOW_PLAYING"
                putExtra("title", title)
                putExtra("artist", artist)
            }

            sendBroadcast(intent)
        }
    }
}
