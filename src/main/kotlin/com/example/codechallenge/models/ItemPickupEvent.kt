package com.example.codechallenge.models

import org.bson.types.ObjectId

data class ItemPickupEvent(
    val userId: ObjectId,
    val itemName: String
)
