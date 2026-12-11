package com.example.codechallenge.social

import org.bson.types.ObjectId

data class FriendRequestEvent(
    val userId: ObjectId,
    val friendUsername: String,
    val message: String
)
