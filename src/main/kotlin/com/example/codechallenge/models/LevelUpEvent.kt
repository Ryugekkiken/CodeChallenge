package com.example.codechallenge.models

import org.bson.types.ObjectId

data class LevelUpEvent(
    val userId: ObjectId,
    val level: Int
)
