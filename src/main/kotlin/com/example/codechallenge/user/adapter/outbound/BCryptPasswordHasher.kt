package com.example.codechallenge.user.adapter.outbound

import com.example.codechallenge.user.application.port.PasswordHasher
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Component

@Component
class BCryptPasswordHasher: PasswordHasher {
    private val encoder = BCryptPasswordEncoder()

    override fun hash(password: String): String =
        requireNotNull(encoder.encode(password))


    override fun matches(password: String, hashedPassword: String): Boolean =
        encoder.matches(password, hashedPassword)

}