package com.example.codechallenge.events.senders

import com.example.codechallenge.models.Notification
import org.springframework.stereotype.Component

@Component
class ConsoleSender: NotificationSender {
    override fun send(notification: Notification) = println(notification.message)
}