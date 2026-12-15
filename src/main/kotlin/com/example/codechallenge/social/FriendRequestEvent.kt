package com.example.codechallenge.social

import org.bson.types.ObjectId

data class FriendRequestEvent(
    val userId: String,
    val friendUsername: String
)
