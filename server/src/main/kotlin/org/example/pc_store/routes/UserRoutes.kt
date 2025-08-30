package org.example.pc_store.routes

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.util.date.*
import org.example.pc_store.models.dto.UserLoginRequest
import org.example.pc_store.models.dto.UserResponse
import org.example.pc_store.models.dto.UserSignupRequest
import org.example.pc_store.models.dto.validate
import org.example.pc_store.repositories.UserRepository
import org.example.pc_store.services.AuthService
import java.util.*

fun Application.userRoutes(
    authService: AuthService,
) {
    routing {
        post("/signup") {
            val request = call.receive<UserSignupRequest>()
            try {
                request.validate()
                authService.signup(request)
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, e.message ?: "Invalid Signup Request")
            }
            call.respond(HttpStatusCode.Created)
        }
//
//        post("/login") {
//            val request = call.receive<UserLoginRequest>()
//            // TODO: user variable should call a getUserByUsername method from service that
//            val user: UserResponse = repository.getUserByUsername(request.username) ?: run {
//                call.respond(HttpStatusCode.NotFound)
//                return@post
//            }
//
//            if (user.password != request.password) {
//                call.respond(HttpStatusCode.Unauthorized, "Passwords do not match")
//            }
//
//            val token = JWT.create()
//                .withAudience(environment.config.property("jwt.audience").getString())
//                .withIssuer(environment.config.property("jwt.issuer").getString())
//                .withClaim("userId", user.id)
//                .withExpiresAt(Date(getTimeMillis() + 365 * 24 * 60 * 60 * 1000))
//                .sign(Algorithm.HMAC256(environment.config.property("jwt.secret").getString()))
//            call.respond(HttpStatusCode.OK, token)
//        }
//        route("/user/me") {
//            /**
//             * Get user information
//             */
//            get {}
//            /**
//             * Change user information
//             */
//            patch {}
//            /**
//             * Get user payment methods
//             */
//            get("/payment-methods") {}
//            /**
//             * Add a new payment method
//             */
//            post("/payment-methods/{id}") {}
//            /**
//             * Get user's addresses
//             */
//            get("/addresses") { }
//            /**
//             * Add a new address
//             */
//            post("/addresses") { }
//            /**
//             * delete an address
//             */
//            delete("/addresses/{id}") { }
//            /**
//             * Get order history
//             */
//            get("/orders") {}
//            /**
//             * get order by id
//             */
//            get("/orders/{id}") {}
//            /**
//             * Cancel order by id
//             */
//            patch("/orders/{id}/cancel") {}
//        }
    }
}