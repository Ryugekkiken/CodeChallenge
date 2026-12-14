package com.example.codechallenge.user.application.port

import com.example.codechallenge.user.domain.User

interface UserRepository {
    fun save(user: User): User
    fun findByUsername(username: String): User?
}