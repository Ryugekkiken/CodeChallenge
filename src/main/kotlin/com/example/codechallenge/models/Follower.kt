package com.example.codechallenge.models

import org.bson.types.ObjectId

data class Follower(
    val id: ObjectId,
    val name: String,
)
