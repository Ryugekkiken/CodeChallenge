package com.example.codechallenge.user.adapter.outbound

import com.example.codechallenge.game.Item
import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("users")
data class UserDocument(
    @Id val userId: ObjectId,
    val username: String,
    val hashedPassword: String,
    val level: Int,
    val friends: Set<ObjectId>,
    val followers: Set<ObjectId>,
    val items: List<Item>
)