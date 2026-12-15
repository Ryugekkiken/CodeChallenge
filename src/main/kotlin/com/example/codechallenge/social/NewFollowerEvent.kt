package com.example.codechallenge.social

import org.bson.types.ObjectId

data class NewFollowerEvent(
    val userId: String,
    val followerUsername: String
)
