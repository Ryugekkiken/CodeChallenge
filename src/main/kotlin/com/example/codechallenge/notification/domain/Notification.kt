package com.example.codechallenge.notification.domain

import org.bson.types.ObjectId

data class Notification(
    val userId: ObjectId,
    val message: String,
)