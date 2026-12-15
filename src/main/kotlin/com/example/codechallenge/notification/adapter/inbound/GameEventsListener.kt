package com.example.codechallenge.notification.adapter.inbound

import com.example.codechallenge.game.LevelUpEvent
import com.example.codechallenge.notification.application.NotificationService
import org.bson.types.ObjectId
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class GameEventsListener(private val notificationService: NotificationService) {

    @KafkaListener(topics = ["game.level-up"])
    fun onLevelUp(event: LevelUpEvent) = notificationService.levelUp(ObjectId(event.userId), event.level)
}