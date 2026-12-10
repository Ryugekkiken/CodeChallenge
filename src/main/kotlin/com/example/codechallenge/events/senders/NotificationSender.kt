package com.example.codechallenge.events.senders

import com.example.codechallenge.models.Notification

interface NotificationSender {
    fun send(notification: Notification)
}