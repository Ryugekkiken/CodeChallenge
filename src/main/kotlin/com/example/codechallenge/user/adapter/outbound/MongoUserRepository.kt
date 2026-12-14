package com.example.codechallenge.user.adapter.outbound

import com.example.codechallenge.user.application.port.UserRepository
import com.example.codechallenge.user.domain.User
import org.springframework.stereotype.Repository

@Repository
class MongoUserRepository(private val springDataUserRepository: SpringDataUserRepository) : UserRepository {
    override fun save(user: User): User =
        springDataUserRepository.save(user.toDocument()).toDomain()


    override fun findByUsername(username: String): User? =
        springDataUserRepository.findByUsername(username)?.toDomain()


    private fun User.toDocument() = UserDocument(userId, username, hashedPassword, level, friends, followers, items)
    private fun UserDocument.toDomain() = User(userId, username, hashedPassword, level, friends, followers, items)
}