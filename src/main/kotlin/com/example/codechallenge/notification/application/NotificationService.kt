package com.example.codechallenge.notification.application

import com.example.codechallenge.notification.application.port.NotificationSender
import com.example.codechallenge.notification.application.port.MessageProvider
import com.example.codechallenge.notification.application.port.PreferenceRepository
import com.example.codechallenge.notification.domain.Notification
import com.example.codechallenge.notification.domain.PreferenceType
import org.bson.types.ObjectId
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

    fun levelUp(userId: ObjectId, level: Int) =
        notify(userId, PreferenceType.GAME, messages.get("notification.level-up", level))

    fun itemAcquired(userId: ObjectId, itemName: String) =
        notify(userId, PreferenceType.GAME, messages.get("notification.item-acquired", itemName))

    fun challengeCompleted(userId: ObjectId, challengeName: String) =
        notify(userId, PreferenceType.GAME, messages.get("notification.challenge-complete", challengeName))

    fun friendRequest(userId: ObjectId, friendUsername: String) =
        notify(userId, PreferenceType.SOCIAL, messages.get("notification.friend-request", friendUsername))

    fun friendAccepted(userId: ObjectId, friendUsername: String) =
        notify(userId, PreferenceType.SOCIAL, messages.get("notification.friend-accepted", friendUsername))

    fun newFollower(userId: ObjectId, followerUsername: String) =
        notify(userId, PreferenceType.SOCIAL, messages.get("notification.new-follower", followerUsername))
}