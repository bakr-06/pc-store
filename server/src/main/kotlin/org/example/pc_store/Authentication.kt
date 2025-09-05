package org.example.pc_store

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.auth.authentication
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.jwt.jwt
import io.ktor.server.response.respond

// TODO: Admin Auth

fun Application.configureAuth() {
    authentication {
        jwt {
            realm = this@configureAuth.environment.config.property("jwt.realm").getString()
            verifier(
                JWT
                    .require(
                        Algorithm.HMAC256(
                            this@configureAuth.environment.config.property("jwt.secret").getString()
                        )
                    )
                    .withAudience(this@configureAuth.environment.config.property("jwt.audience").getString())
                    .withIssuer(this@configureAuth.environment.config.property("jwt.issuer").getString())
                    .build()
            )
            validate { credential ->
                if (credential.payload.getClaim("userId").asInt() != null) {
                    JWTPrincipal(credential.payload)
                } else null
            }
            challenge { defaultScheme, realm ->
                call.respond(status = HttpStatusCode.Unauthorized, message = "Invalid JWT token")
            }
        }
    }
}