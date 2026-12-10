package com.example.codechallenge.events

import com.example.codechallenge.events.senders.NotificationSender
import com.example.codechallenge.models.LevelUpEvent
import org.springframework.stereotype.Service

@Service
class NotificationService(sender: NotificationSender) {
    fun onLevelUpEvent(event: LevelUpEvent) {

    }
}