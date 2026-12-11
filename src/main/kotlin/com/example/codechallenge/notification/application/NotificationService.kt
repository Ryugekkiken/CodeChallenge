package com.example.codechallenge.notification.application

import com.example.codechallenge.game.ChallengeCompletedEvent
import com.example.codechallenge.game.ItemPickupEvent
import com.example.codechallenge.notification.application.port.NotificationSender
import com.example.codechallenge.game.LevelUpEvent
import com.example.codechallenge.notification.application.port.MessageProvider
import com.example.codechallenge.notification.domain.Notification
import com.example.codechallenge.social.FriendAcceptedEvent
import com.example.codechallenge.social.FriendRequestEvent
import com.example.codechallenge.social.NewFollowerEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Service

@Service
class NotificationService(private val sender: NotificationSender, private val messages: MessageProvider) {

    @EventListener
    fun onLevelUpEvent(event: LevelUpEvent) {
        sender.send(Notification(event.userId, messages.get("notification.level-up", event.level)))
    }

    @EventListener
    fun onItemAcquiredEvent(event: ItemPickupEvent) {
        sender.send(Notification(event.userId, messages.get("notification.item-acquired", event.itemName)))
    }

    @EventListener
    fun onChallengeCompletedEvent(event: ChallengeCompletedEvent) {
        sender.send(Notification(event.userId, messages.get("notification.challenge-complete", event.challengeName)))
    }

    @EventListener
    fun onFriendRequestEvent(event: FriendRequestEvent) {
        //TODO: add preference config
        sender.send(Notification(event.userId, messages.get("notification.friend-request", event.friendUsername)))
    }

    @EventListener
    fun onFriendAcceptedEvent(event: FriendAcceptedEvent) {
        //TODO: add preference config
        sender.send(Notification(event.userId, messages.get("notification.friend-accepted", event.friendUsername)))
    }

    @EventListener
    fun onNewFollower(event: NewFollowerEvent) {
        //TODO: add preference config
        sender.send(Notification(event.userId, messages.get("notification.new-follower", event.followerUsername)))
    }
}