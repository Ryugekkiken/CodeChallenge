package com.example.codechallenge.models

import org.bson.types.ObjectId

data class NewFollowerEvent(
    val userId: ObjectId,
    val followerUserId: ObjectId,
    val message: String
)
