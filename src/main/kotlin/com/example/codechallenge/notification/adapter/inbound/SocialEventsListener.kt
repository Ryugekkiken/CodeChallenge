package com.example.codechallenge.notification.adapter.inbound

import com.example.codechallenge.config.Topics
import com.example.codechallenge.notification.application.NotificationService
import com.example.codechallenge.social.FriendAcceptedEvent
import com.example.codechallenge.social.FriendRequestEvent
import com.example.codechallenge.social.NewFollowerEvent
import org.bson.types.ObjectId
import org.springframework.kafka.annotation.KafkaHandler
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
@KafkaListener(topics = [Topics.SOCIAL_TOPIC])
class SocialEventsListener(private val notificationService: NotificationService) {

    @KafkaHandler
    fun onFriendRequest(event: FriendRequestEvent) =
        notificationService.friendRequest(ObjectId(event.userId), event.friendUsername)

    @KafkaHandler
    fun onFriendAccepted(event: FriendAcceptedEvent) =
        notificationService.friendAccepted(ObjectId(event.userId), event.friendUsername)

    @KafkaHandler
    fun onNewFollower(event: NewFollowerEvent) =
        notificationService.newFollower(ObjectId(event.userId), event.followerUsername)
}
