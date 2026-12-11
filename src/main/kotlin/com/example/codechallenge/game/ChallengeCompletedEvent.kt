package com.example.codechallenge.game

import org.bson.types.ObjectId

data class ChallengeCompletedEvent(
    val userId: ObjectId,
    val challengeName: String
)
