package org.example.pc_store.routes

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.AuthError
import org.example.pc_store.JwtConfig
import org.example.pc_store.Result
import org.example.pc_store.models.dto.UserLoginRequest
import org.example.pc_store.models.dto.UserResponse
import org.example.pc_store.models.dto.UserSignupRequest
import org.example.pc_store.models.dto.validate
import org.example.pc_store.services.UserService

fun Application.userRoutes(
    service: UserService,
) {
    routing {

        post("/signup") {
            val request = call.receive<UserSignupRequest>().apply {
                try {
                    validate(username, password)
                } catch (e: IllegalArgumentException) {
                    call.respond(HttpStatusCode.BadRequest, e.message!!)
                    return@post
                }
            }

            when (val result = service.signup(request)) {
                is Result.Success -> call.respond(HttpStatusCode.Created)
                is Result.Failure -> call.respond(HttpStatusCode.BadRequest, result.error)
            }
        }

        post("/login") {
            val request = call.receive<UserLoginRequest>()

            val tokenConfig = JwtConfig(
                secret = environment.config.property("jwt.secret").getString(),
                issuer = environment.config.property("jwt.issuer").getString(),
                audience = environment.config.property("jwt.audience").getString(),
            )

            when (val token = service.login(request, tokenConfig)) {
                is Result.Success -> call.respond(HttpStatusCode.OK, token.data)
                is Result.Failure -> call.respond(HttpStatusCode.BadRequest, token.error)
            }
        }

        authenticate {
            route("/user/me") {
                /**
                 * Get user information
                 */
                get {
                    val id: Int = call.principal<JWTPrincipal>()!!.payload.getClaim("userId").asString().toInt()
                    val userResult: Result<UserResponse, AuthError> = service.getUserById(id)
                    when (userResult) {
                        is Result.Success -> call.respond(HttpStatusCode.OK, userResult.data)
                        is Result.Failure -> call.respond(HttpStatusCode.BadRequest, userResult.error)
                    }
                }
                /**
                 * Change user information
                 */
                patch {}
                /**
                 * Get user payment methods
                 */
                get("/payment-methods") {}
                /**
                 * Add a new payment method
                 */
                post("/payment-methods/{id}") {}
                /**
                 * Get user's addresses
                 */
                get("/addresses") { }
                /**
                 * Add a new address
                 */
                post("/addresses") { }
                /**
                 * delete an address
                 */
                delete("/addresses/{id}") { }
                /**
                 * Get order history
                 */
                get("/orders") {}
                /**
                 * get order by id
                 */
                get("/orders/{id}") {}
                /**
                 * Cancel order by id
                 */
                patch("/orders/{id}/cancel") {}
            }
        }
    }
}