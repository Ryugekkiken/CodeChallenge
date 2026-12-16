package com.example.codechallenge.notification.adapter.inbound

import com.example.codechallenge.config.Topics
import com.example.codechallenge.game.ChallengeCompletedEvent
import com.example.codechallenge.game.ItemPickupEvent
import com.example.codechallenge.game.LevelUpEvent
import com.example.codechallenge.notification.application.NotificationService
import org.bson.types.ObjectId
import org.springframework.kafka.annotation.KafkaHandler
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
@KafkaListener(topics = [Topics.GAME_TOPIC])
class GameEventsListener(private val notificationService: NotificationService) {

    @KafkaHandler
    fun onLevelUp(event: LevelUpEvent) = notificationService.levelUp(ObjectId(event.userId), event.level)

    @KafkaHandler
    fun onItemPickup(event: ItemPickupEvent) =
        notificationService.itemAcquired(ObjectId(event.userId), event.itemName)

    @KafkaHandler
    fun onChallengeCompleted(event: ChallengeCompletedEvent) =
        notificationService.challengeCompleted(ObjectId(event.userId), event.challengeName)
}
