package com.example.codechallenge.notification.adapter.outbound

import com.example.codechallenge.notification.application.port.NotificationSender
import com.example.codechallenge.notification.domain.Notification
import org.springframework.stereotype.Component

@Component
class ConsoleSender: NotificationSender {
    override fun send(notification: Notification) = println(notification.message)
}