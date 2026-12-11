package com.example.codechallenge.game

import com.example.codechallenge.social.*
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

    fun challengeCompleted(userId: ObjectId, challenge: Challenge) {
        eventPublisher.publishEvent(ChallengeCompletedEvent(userId, challenge.challengeName))
    }

    fun friendRequestSent(userId: ObjectId, friend: Friend) {
        eventPublisher.publishEvent(FriendRequestEvent(userId, friendUsername = friend.name))
    }

    fun friendRequestAccepted(userId: ObjectId, friend: Friend) {
        eventPublisher.publishEvent(FriendAcceptedEvent(userId, friendUsername = friend.name))
    }

    fun friendRequestRejected(userId: ObjectId, friend: Friend) {
        eventPublisher.publishEvent(FriendRequestEvent(userId, friendUsername = friend.name))
    }

    fun newFollower(userId: ObjectId, follower: Follower) {
        eventPublisher.publishEvent(NewFollowerEvent(userId = userId, followerUsername = follower.name))
    }
}