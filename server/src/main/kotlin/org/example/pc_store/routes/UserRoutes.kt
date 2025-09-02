package org.example.pc_store.routes

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.models.dto.UserLoginRequest
import org.example.pc_store.models.dto.UserSignupRequest
import org.example.pc_store.models.dto.validate
import org.example.pc_store.services.AuthService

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

        post("/login") {
            val request = call.receive<UserLoginRequest>()
            try {
                call.respond(HttpStatusCode.OK, authService.login(request))
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, e.message ?: "Invalid Login")
            }

        }
        route("/user/me") {
            /**
             * Get user information
             */
            authenticate {
                get {
                    val principal = call.principal<JWTPrincipal>()!!
                    val userId = principal.payload.getClaim("userId").asInt()
                    call.respondText("Hello, $userId!")
                }
            }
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
        }
    }
}