
package com.lyricsfloat

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class LyricsWidgetProvider : AppWidgetProvider() {

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)

        if (intent.action == "com.lyricsfloat.NOW_PLAYING") {
            val title = intent.getStringExtra("title") ?: "Unknown track"
            val artist = intent.getStringExtra("artist") ?: "Unknown artist"

            val manager = AppWidgetManager.getInstance(context)
            val component = android.content.ComponentName(
                context,
                LyricsWidgetProvider::class.java
            )

            val ids = manager.getAppWidgetIds(component)

            for (id in ids) {
                val views = RemoteViews(
                    context.packageName,
                    R.layout.lyrics_widget
                )

                views.setTextViewText(
                    R.id.current_lyric,
                    title
                )

                views.setTextViewText(
                    R.id.next_lyric,
                    artist
                )

                manager.updateAppWidget(id, views)
            }
        }
    }

    override fun onUpdate(
        context: Context,
        manager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (id in appWidgetIds) {
            val views = RemoteViews(
                context.packageName,
                R.layout.lyrics_widget
            )

            views.setTextViewText(R.id.current_lyric, "LyricsFloat")
            views.setTextViewText(R.id.next_lyric, "Waiting for music...")

            manager.updateAppWidget(id, views)
        }
    }
}
