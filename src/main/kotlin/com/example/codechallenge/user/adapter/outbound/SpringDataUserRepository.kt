package com.example.codechallenge.user.adapter.outbound

import org.bson.types.ObjectId
import org.springframework.data.mongodb.repository.MongoRepository

interface SpringDataUserRepository : MongoRepository<UserDocument, ObjectId> {
    fun findByUsername(username: String): UserDocument?
}