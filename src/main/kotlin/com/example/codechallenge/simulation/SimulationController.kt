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

    @PostMapping("/me/simulate/friend-request")
    fun friendRequest(
        @AuthenticationPrincipal userId: ObjectId,
        @RequestParam(defaultValue = "carol") from: String
    ) = events.friendRequestSent(userId, Friend(ObjectId(), from, isOnline = true))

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
