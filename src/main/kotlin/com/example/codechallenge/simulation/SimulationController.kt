package com.example.codechallenge.simulation

import com.example.codechallenge.game.EventEmitter
import org.bson.types.ObjectId
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class SimulationController(private val events: EventEmitter) {
    @PostMapping("/me/simulate/level-up")
    fun levelUp(@AuthenticationPrincipal userId: ObjectId) = events.playerLeveledUp(userId, 15)
}