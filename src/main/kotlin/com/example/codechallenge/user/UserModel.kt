package com.example.codechallenge.user

import com.example.codechallenge.game.Item
import com.example.codechallenge.social.Follower
import com.example.codechallenge.social.Friend
import org.bson.types.ObjectId
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("users")
data class UserModel(
    @Id val userId: ObjectId = ObjectId(),
    val username: String,
    val hashedPassword: String,
    val level: Int,
    val friends: List<Friend>,
    val followers: List<Follower>,
    val items: List<Item>
)
