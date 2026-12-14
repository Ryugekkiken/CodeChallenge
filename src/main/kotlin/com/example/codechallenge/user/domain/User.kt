package com.example.codechallenge.user.domain

import com.example.codechallenge.game.Item
import org.bson.types.ObjectId

data class User(
    val userId: ObjectId,
    val username: String,
    val hashedPassword: String,
    val level: Int,
    val friends: Set<ObjectId>,
    val followers: Set<ObjectId>,
    val items: List<Item>
)
