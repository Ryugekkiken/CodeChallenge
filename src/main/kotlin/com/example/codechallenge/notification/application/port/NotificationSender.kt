package com.example.codechallenge.notification.application.port

import com.example.codechallenge.notification.domain.Notification

interface NotificationSender {
    fun send(notification: Notification)
}