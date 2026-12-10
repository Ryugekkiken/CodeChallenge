package com.example.codechallenge.game

import org.bson.types.ObjectId

data class ItemPickupEvent(
    val userId: ObjectId,
    val itemName: String
)
