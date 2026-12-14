package com.example.codechallenge.user.application

import com.example.codechallenge.user.domain.User
import com.example.codechallenge.user.application.port.PasswordHasher
import com.example.codechallenge.user.application.port.UserRepository
import org.bson.types.ObjectId
import org.springframework.stereotype.Service

@Service
class UserService(private val repository: UserRepository, private val hasher: PasswordHasher) {

    fun register(username: String, password: String): User {
        require(repository.findByUsername(username) == null) { "Username already exists" }
        val user = User(
            userId = ObjectId(),
            username = username,
            hashedPassword = hasher.hash(password),
            level = 1,
            friends = emptySet(),
            followers = emptySet(),
            items = emptyList()
        )
        return repository.save(user)
    }

    fun authenticate(username: String, password: String): User? {
        val user = repository.findByUsername(username) ?: return null
        return user.takeIf { hasher.matches(password, it.hashedPassword) }
    }
}