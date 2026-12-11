package com.example.codechallenge.social

import org.bson.types.ObjectId

data class NewFollowerEvent(
    val userId: ObjectId,
    val followerUsername: String
)
