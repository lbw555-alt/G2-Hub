package com.example.g2hub

import android.service.notification.NotificationListenerService

class NotifService : NotificationListenerService() {
    companion object { @Volatile var instance: NotifService? = null }
    override fun onListenerConnected() { instance = this }
    override fun onListenerDisconnected() { instance = null }
}
