package com.example.codechallenge.game

import org.bson.types.ObjectId

data class ItemPickupEvent(
    val userId: String,
    val itemName: String
)
