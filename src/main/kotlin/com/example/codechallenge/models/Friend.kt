package com.example.codechallenge.models

import org.bson.types.ObjectId

data class Friend(
    val id: ObjectId,
    val name: String,
    val isOnline: Boolean
)
