package com.example.codechallenge.social

import org.bson.types.ObjectId

data class FriendAcceptedEvent(
    val userId: ObjectId,
    val friendUsername: String,
)
