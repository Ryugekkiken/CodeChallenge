package com.example.codechallenge.simulation

import com.example.codechallenge.game.Challenge
import com.example.codechallenge.game.EventEmitter
import com.example.codechallenge.game.Item
import com.example.codechallenge.notification.application.port.PreferenceRepository
import com.example.codechallenge.notification.domain.PreferenceType
import com.example.codechallenge.social.Follower
import com.example.codechallenge.social.Friend
import org.bson.types.ObjectId
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Component
@Profile("demo")
class DemoRunner(private val game: EventEmitter, private val preferences: PreferenceRepository) : CommandLineRunner {
    override fun run(vararg args: String) {
        val alice = Friend(ObjectId(), "alice", isOnline = true)
        val bob = Friend(ObjectId(), "bob", isOnline = false)
        val carol = Friend(ObjectId(), "carol", isOnline = true)

        println("--- Bob turns off social notifications ---")
        preferences.updatePreferenceState(bob.id, PreferenceType.SOCIAL, false)

        println("--- Game events ---")
        game.playerLeveledUp(alice.id, 15)
        game.playerAcquiredItem(bob.id, Item("Sword of Azeroth"))
        game.challengeCompleted(carol.id, Challenge("Class connoisseur"))

        println("--- Social events ---")
        game.friendRequestSent(alice.id, carol)
        game.friendRequestSent(carol.id, bob)
        game.friendRequestAccepted(carol.id, alice)
        game.newFollower(bob.id, Follower(carol.id, "carol"))
    }
}