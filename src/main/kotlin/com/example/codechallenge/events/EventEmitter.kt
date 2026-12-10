package com.example.codechallenge.events

import com.example.codechallenge.models.Item
import com.example.codechallenge.models.LevelUpEvent
import org.bson.types.ObjectId
import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Component

@Component
class EventEmitter(private val eventPublisher: ApplicationEventPublisher) {
    fun playerLeveledUp(userId: ObjectId, level: Int) {
        eventPublisher.publishEvent(LevelUpEvent(userId, level))
    }

    fun playerAcquiredItem(userId: ObjectId, item: Item) {
        eventPublisher.publishEvent()
    }
}