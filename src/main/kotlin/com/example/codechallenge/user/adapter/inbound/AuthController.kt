package com.example.codechallenge.user.adapter.inbound

import com.example.codechallenge.user.application.UserService
import com.example.codechallenge.user.application.port.TokenService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/auth")
class AuthController(private val userService: UserService, private val tokenService: TokenService) {

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    fun register(@RequestBody request: CredentialsRequest): UserResponse {
        val user = try {
            userService.register(request.username, request.password)
        } catch (e: IllegalArgumentException) {
            throw ResponseStatusException(HttpStatus.CONFLICT, e.message)
        }
        return UserResponse(user.userId.toHexString(), user.username)
    }

    @PostMapping("/login")
    fun login(@RequestBody request: CredentialsRequest): TokenResponse {
        val user = userService.authenticate(request.username, request.password) ?: throw ResponseStatusException(
            HttpStatus.UNAUTHORIZED
        )
        return TokenResponse(tokenService.createToken(user.userId))
    }
}