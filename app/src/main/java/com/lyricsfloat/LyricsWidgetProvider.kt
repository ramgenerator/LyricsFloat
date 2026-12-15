
package com.lyricsfloat

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews

class LyricsWidgetProvider : AppWidgetProvider() {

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

            views.setTextViewText(
                R.id.current_lyric,
                "LyricsFloat"
            )

            views.setTextViewText(
                R.id.next_lyric,
                "Waiting for music..."
            )

            manager.updateAppWidget(id, views)
        }
    }
}
