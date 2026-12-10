package com.example.codechallenge.social

import org.bson.types.ObjectId

data class Follower(
    val id: ObjectId,
    val name: String,
)
