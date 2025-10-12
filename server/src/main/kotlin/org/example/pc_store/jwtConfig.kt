package org.example.pc_store

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.Date

class JwtConfig(
    private val secret: String,
    private val issuer: String,
    private val audience: String,
    private val expiryDays: Int = 30
) {
    fun makeToken(userId: Int, isAdmin: Boolean): String = JWT.create()
        .withAudience(audience)
        .withIssuer(issuer)
        .withClaim("isAdmin", isAdmin)
        .withClaim("userId", userId)
        .withExpiresAt(Date(System.currentTimeMillis() + expiryDays * 86_400_000))
        .sign(Algorithm.HMAC256(secret))
}