
package com.lyricsfloat

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class LyricsNotificationListener : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val extras = sbn.notification.extras

        val title = extras.getCharSequence("android.title")
        val artist = extras.getCharSequence("android.text")

        if (title != null && artist != null) {
            android.util.Log.d(
                "LyricsFloat",
                "Now playing: $title - $artist"
            )
        }
    }
}
