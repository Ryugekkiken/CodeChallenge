package com.example.codechallenge.models

import org.bson.types.ObjectId

data class Notification(
    val userId: ObjectId,
    val message: String,
)