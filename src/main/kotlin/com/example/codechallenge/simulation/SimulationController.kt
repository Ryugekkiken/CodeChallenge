package com.example.codechallenge.simulation

import com.example.codechallenge.game.Challenge
import com.example.codechallenge.game.EventEmitter
import com.example.codechallenge.game.Item
import com.example.codechallenge.social.Follower
import com.example.codechallenge.social.Friend
import org.bson.types.ObjectId
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

/**
 * Stand-ins for the game and social systems: each endpoint fires an event
 * for the logged-in user, so you can watch the notification arrive on the stream.
 */
@RestController
class SimulationController(private val events: EventEmitter) {

    @PostMapping("/me/simulate/level-up")
    fun levelUp(
        @AuthenticationPrincipal userId: ObjectId,
        @RequestParam(defaultValue = "15") level: Int
    ) = events.playerLeveledUp(userId, level)

    @PostMapping("/me/simulate/item")
    fun item(
        @AuthenticationPrincipal userId: ObjectId,
        @RequestParam(defaultValue = "Sword of Azeroth") name: String
    ) = events.playerAcquiredItem(userId, Item(name))

    @PostMapping("/me/simulate/challenge")
    fun challenge(
        @AuthenticationPrincipal userId: ObjectId,
        @RequestParam(defaultValue = "Dragon Slayer") name: String
    ) = events.challengeCompleted(userId, Challenge(name))

    // You receive a request FROM the named player
    @PostMapping("/me/simulate/friend-request")
    fun friendRequest(
        @AuthenticationPrincipal userId: ObjectId,
        @RequestParam(defaultValue = "carol") from: String
    ) = events.friendRequestSent(userId, Friend(ObjectId(), from, isOnline = true))

    // The named player accepted a request YOU sent
    @PostMapping("/me/simulate/friend-accepted")
    fun friendAccepted(
        @AuthenticationPrincipal userId: ObjectId,
        @RequestParam(defaultValue = "carol") by: String
    ) = events.friendRequestAccepted(userId, Friend(ObjectId(), by, isOnline = true))

    @PostMapping("/me/simulate/follower")
    fun follower(
        @AuthenticationPrincipal userId: ObjectId,
        @RequestParam(defaultValue = "carol") name: String
    ) = events.newFollower(userId, Follower(ObjectId(), name))
}
