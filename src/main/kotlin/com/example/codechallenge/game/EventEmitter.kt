package com.example.codechallenge.game

import com.example.codechallenge.game.Item
import com.example.codechallenge.game.LevelUpEvent
import org.bson.types.ObjectId
import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Component

@Component
class EventEmitter(private val eventPublisher: ApplicationEventPublisher) {
    fun playerLeveledUp(userId: ObjectId, level: Int) {
        eventPublisher.publishEvent(LevelUpEvent(userId, level))
    }

    fun playerAcquiredItem(userId: ObjectId, item: Item) {
        eventPublisher.publishEvent(ItemPickupEvent(userId = userId, itemName = item.name))
    }
}