package org.example.pc_store

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import io.ktor.util.date.getTimeMillis
import java.util.Date

class JwtConfig(
    val secret: String,
    val issuer: String,
    val audience: String,
    val expiryDays: Int = 365,
) {
    fun makeToken(claim: Pair<String, Int>) = JWT.create()
        .withAudience(audience)
        .withIssuer(issuer)
        .withExpiresAt(Date(getTimeMillis() + expiryDays * 24 * 60 * 60 * 1000))
        .withClaim(claim.first, claim.second)
        .sign(Algorithm.HMAC256(secret))
}