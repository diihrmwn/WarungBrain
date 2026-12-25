package com.diihrmwn.warungbrain

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.IBinder

class CaptureService : Service() {

    companion object {
        var instance: CaptureService? = null
    }

    override fun onCreate() {
        super.onCreate()
        instance = this

        val channel = NotificationChannel(
            "warungbrain",
            "WarungBrain",
            NotificationManager.IMPORTANCE_LOW
        )
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)

        val notif = Notification.Builder(this, "warungbrain")
            .setContentTitle("WarungBrain aktif")
            .setContentText("Lagi ngeliatin layar warung")
            .setSmallIcon(android.R.drawable.ic_menu_view)
            .build()

        startForeground(1, notif)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_STICKY
    }

    override fun onDestroy() {
        instance = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}
