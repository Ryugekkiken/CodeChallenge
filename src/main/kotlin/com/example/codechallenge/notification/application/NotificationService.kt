package com.example.codechallenge.notification.application

import com.example.codechallenge.game.ChallengeCompletedEvent
import com.example.codechallenge.game.ItemPickupEvent
import com.example.codechallenge.notification.application.port.NotificationSender
import com.example.codechallenge.game.LevelUpEvent
import com.example.codechallenge.notification.application.port.MessageProvider
import com.example.codechallenge.notification.application.port.PreferenceRepository
import com.example.codechallenge.notification.domain.Notification
import com.example.codechallenge.notification.domain.PreferenceType
import com.example.codechallenge.social.FriendAcceptedEvent
import com.example.codechallenge.social.FriendRequestEvent
import com.example.codechallenge.social.NewFollowerEvent
import org.bson.types.ObjectId
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Service

@Service
class NotificationService(
    private val sender: NotificationSender,
    private val messages: MessageProvider,
    private val preferences: PreferenceRepository
) {
    private fun notify(userId: ObjectId, type: PreferenceType, text: String) {
        if (!preferences.isEnabled(userId, type))
            return
        else sender.send(Notification(userId, text))
    }

    fun setPreference(userId: ObjectId, type: PreferenceType, enabled: Boolean) =
        preferences.updatePreferenceState(userId, type, enabled)

    @EventListener
    fun onLevelUpEvent(event: LevelUpEvent) {
        notify(
            userId = event.userId,
            type = PreferenceType.GAME,
            text = messages.get("notification.level-up", event.level)
        )
    }

    @EventListener
    fun onItemAcquiredEvent(event: ItemPickupEvent) {
        notify(
            userId = event.userId,
            type = PreferenceType.GAME,
            text = messages.get("notification.item-acquired", event.itemName)
        )
    }

    @EventListener
    fun onChallengeCompletedEvent(event: ChallengeCompletedEvent) {
        notify(
            userId = event.userId,
            type = PreferenceType.GAME,
            text = messages.get("notification.challenge-complete", event.challengeName)
        )
    }

    @EventListener
    fun onFriendRequestEvent(event: FriendRequestEvent) {
        notify(
            userId = event.userId,
            type = PreferenceType.SOCIAL,
            text = messages.get("notification.friend-request", event.friendUsername)
        )
    }

    @EventListener
    fun onFriendAcceptedEvent(event: FriendAcceptedEvent) {
        notify(
            userId = event.userId,
            type = PreferenceType.SOCIAL,
            text = messages.get("notification.friend-accepted", event.friendUsername)
        )
    }

    @EventListener
    fun onNewFollower(event: NewFollowerEvent) {
        notify(
            userId = event.userId,
            type = PreferenceType.SOCIAL,
            text = messages.get("notification.new-follower", event.followerUsername)
        )
    }
}