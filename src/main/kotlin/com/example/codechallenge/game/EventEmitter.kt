package com.example.codechallenge.game

import com.example.codechallenge.config.Topics
import com.example.codechallenge.social.*
import org.bson.types.ObjectId
import org.springframework.context.ApplicationEventPublisher
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class EventEmitter(
    private val kafka: KafkaTemplate<String, Any>
) {
    fun playerLeveledUp(userId: ObjectId, level: Int) {
        kafka.send(Topics.GAME_TOPIC, userId.toHexString(), LevelUpEvent(userId.toHexString(), level))
    }

    fun playerAcquiredItem(userId: ObjectId, item: Item) {
        kafka.send(Topics.GAME_TOPIC, userId.toHexString(), ItemPickupEvent(userId.toHexString(), item.name))
    }

    fun challengeCompleted(userId: ObjectId, challenge: Challenge) {
        kafka.send(
            Topics.GAME_TOPIC,
            userId.toHexString(),
            ChallengeCompletedEvent(userId.toHexString(), challenge.challengeName)
        )
    }

    fun friendRequestSent(userId: ObjectId, friend: Friend) {
        kafka.send(Topics.SOCIAL_TOPIC, userId.toHexString(), FriendRequestEvent(userId.toHexString(), friend.name))
    }

    fun friendRequestAccepted(userId: ObjectId, friend: Friend) {
        kafka.send(Topics.SOCIAL_TOPIC, userId.toHexString(), FriendAcceptedEvent(userId.toHexString(), friend.name))
    }

    fun newFollower(userId: ObjectId, follower: Follower) {
        kafka.send(Topics.SOCIAL_TOPIC, userId.toHexString(), NewFollowerEvent(userId.toHexString(), follower.name))
    }
}