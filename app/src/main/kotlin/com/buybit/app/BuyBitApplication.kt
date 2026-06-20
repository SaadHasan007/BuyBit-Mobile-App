package com.buybit.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class BuyBitApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Init Timber for logging
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }

        // Create notification channels
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channels = listOf(
                NotificationChannel(
                    "buybit_channel",
                    "BuyBit Notifications",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "General BuyBit notifications"
                    enableVibration(true)
                },
                NotificationChannel(
                    "order_channel",
                    "Order Updates",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "Order status updates"
                    enableVibration(true)
                },
                NotificationChannel(
                    "chat_channel",
                    "Chat Messages",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = "Chat message notifications"
                }
            )

            val manager = getSystemService(NotificationManager::class.java)
            channels.forEach { manager.createNotificationChannel(it) }
        }
    }
}
