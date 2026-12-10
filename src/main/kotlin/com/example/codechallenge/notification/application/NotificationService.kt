package com.example.codechallenge.notification.application

import com.example.codechallenge.notification.application.port.NotificationSender
import com.example.codechallenge.game.LevelUpEvent
import org.springframework.stereotype.Service

@Service
class NotificationService(sender: NotificationSender) {
    fun onLevelUpEvent(event: LevelUpEvent) {

    }
}