package com.example.codechallenge.models

import org.bson.types.ObjectId

data class FriendRequestEvent(
    val userId: ObjectId,
    val friendUserId: ObjectId,
    val message: String
)
