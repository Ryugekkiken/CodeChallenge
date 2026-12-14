package com.example.codechallenge.user.application.port

import org.bson.types.ObjectId

interface TokenService {
    fun createToken(userId: ObjectId): String
    fun readUser(token: String): ObjectId?
}