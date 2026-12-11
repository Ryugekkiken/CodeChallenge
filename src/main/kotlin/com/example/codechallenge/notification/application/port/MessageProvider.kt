package com.example.codechallenge.notification.application.port

interface MessageProvider {
    fun get(key: String, vararg args: Any): String
}