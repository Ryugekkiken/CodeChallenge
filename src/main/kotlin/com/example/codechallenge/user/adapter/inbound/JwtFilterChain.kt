package com.example.codechallenge.user.adapter.inbound

import com.example.codechallenge.user.application.port.TokenService
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter

class JwtFilterChain(private val tokenService: TokenService) : OncePerRequestFilter() {
    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val header = request.getHeader("Authorization")
        if (header != null && header.startsWith("Bearer ")) {
            tokenService.readUser(header.removePrefix("Bearer "))?.let {
                SecurityContextHolder.getContext().authentication =
                    UsernamePasswordAuthenticationToken(it, null, emptyList())
            }
        }
        filterChain.doFilter(request, response)
    }
}