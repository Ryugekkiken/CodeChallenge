package com.example.codechallenge.game

import org.bson.types.ObjectId

data class LevelUpEvent(
    val userId: ObjectId,
    val level: Int
)
