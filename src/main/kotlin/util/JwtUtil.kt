package com.taskmanagement.util

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.*

object JwtUtil {

    fun generateToken(
        userId: Int,
        secret: String,
        issuer: String,
        audience: String
    ): String {
        return JWT.create()
            .withAudience(audience)
            .withIssuer(issuer)
            .withClaim("userId", userId)
            .withExpiresAt(Date(System.currentTimeMillis() + 60 * 60 * 1000)) // 1 hour
            .sign(Algorithm.HMAC256(secret))
    }
}
