package com.example.codechallenge.user.adapter.outbound

import com.example.codechallenge.user.application.port.TokenService
import io.jsonwebtoken.JwtException
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.bson.types.ObjectId
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import java.time.Instant
import java.time.temporal.ChronoUnit
import java.util.Date

@Component
class JwtTokenService(@Value("\${jwt.secret}") val secret: String) : TokenService {
    private val key = Keys.hmacShaKeyFor(secret.toByteArray())

    override fun createToken(userId: ObjectId): String =
        Jwts.builder()
            .subject(userId.toHexString())
            .issuedAt(Date())
            .expiration(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)))
            .signWith(key)
            .compact()


    override fun readUser(token: String): ObjectId? =
        try {
            ObjectId(Jwts.parser().verifyWith(key).build().parseSignedClaims(token).payload.subject)
        } catch (e: JwtException) {
            null
        }

}