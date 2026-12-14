package com.example.codechallenge.user.application.port


interface PasswordHasher {
    fun hash(password: String): String
    fun matches(password: String, hashedPassword: String): Boolean
}