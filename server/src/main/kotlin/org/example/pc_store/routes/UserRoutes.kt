package org.example.pc_store.routes

import io.ktor.client.call.*
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.models.dto.ShoppingCartRequest
import org.example.pc_store.models.dto.UserAddressRequest
import org.example.pc_store.models.dto.UserLoginRequest
import org.example.pc_store.models.dto.UserPaymentMethodRequest
import org.example.pc_store.models.dto.UserSignupRequest
import org.example.pc_store.models.dto.validate
import org.example.pc_store.services.AuthService
import org.example.pc_store.services.OrderService
import org.example.pc_store.services.ShoppingCartService
import org.example.pc_store.services.UserService

fun Application.userRoutes(
    authService: AuthService,
    userService: UserService,
    orderService: OrderService,
    shoppingCartService: ShoppingCartService
) {
    routing {
        post("/signup") {
            val request = call.receive<UserSignupRequest>()
            try {
                request.validate()
                authService.signup(request)
            } catch (e: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest, "Invalid Signup Request")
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
                    val user = userService.getUserById(userId)
                    call.respond(HttpStatusCode.OK, user.toString())
                }
//            /**
//             * Change user information
//             */
//            patch {}
                /**
                 * Get user payment methods
                 */

                get("/shopping_cart") {
                    val principal = call.principal<JWTPrincipal>()!!
                    val userId = principal.payload.getClaim("userId").asInt()
                    try {
                        call.respond(HttpStatusCode.OK, shoppingCartService.getCartByUserId(userId))
                    } catch (e: NoSuchElementException) {
                        call.respond(HttpStatusCode.BadRequest, "There is no shopping cart for user $userId")
                    }
                }

                post("/shopping_cart") {
                    val principal = call.principal<JWTPrincipal>()!!
                    val userId = principal.payload.getClaim("userId").asInt()
                    val request = call.receive<ShoppingCartRequest>()
                    try {
                        shoppingCartService.addItemToShoppingCart(request, userId)
                        call.respond(HttpStatusCode.OK)
                    } catch (e: BadRequestException) {
                        return@post call.respond(HttpStatusCode.BadRequest, e.message ?: "Invalid item id")
                    }
                }

                delete("/shopping_cart/{id}") {
                    val id = call.parameters["id"]?.toInt() ?: return@delete call.respond(HttpStatusCode.BadRequest)
                    try {
                        call.respond(HttpStatusCode.NoContent, shoppingCartService.deleteItemFromCart(id))
                    } catch (e: BadRequestException) {
                        return@delete call.respond(HttpStatusCode.BadRequest, e.message ?: "Bad Request")
                    }
                }

                get("/payment-methods") {
                    val principal = call.principal<JWTPrincipal>()!!
                    val userId = principal.payload.getClaim("userId").asInt()
                    call.respond(HttpStatusCode.OK, userService.getUserPaymentMethods(userId))
                }
                /**
                 * Add a new payment method
                 */
                post("/payment-methods") {
                    val principal = call.principal<JWTPrincipal>()!!
                    val userId = principal.payload.getClaim("userId").asInt()
                    val request = call.receive<UserPaymentMethodRequest>()
                    userService.createUserPaymentMethod(request, userId)
                    call.respond(HttpStatusCode.Created)
                }

                delete("/payment-methods/{id}") {
                    val id = call.parameters["id"]?.toInt() ?: run {
                        call.respond(HttpStatusCode.BadRequest)
                        return@delete
                    }
                    userService.deleteUserPaymentMethod(id)
                    call.respond(HttpStatusCode.NoContent)
                }
                /**
                 * Get user's addresses
                 */
                get("/addresses") {
                    val principal = call.principal<JWTPrincipal>()!!
                    val userId = principal.payload.getClaim("userId").asInt()
                    call.respond(HttpStatusCode.OK, userService.getUserAddresses(userId))
                    /**
                     * Add a new address
                     */
                    post("/addresses") {
                        try {
                            val principal = call.principal<JWTPrincipal>()!!
                            val userId = principal.payload.getClaim("userId").asInt()
                            val request = call.receive<UserAddressRequest>()
                            userService.createUserAddress(request, userId)
                            call.respond(HttpStatusCode.Created)
                        } catch (e: NullPointerException) {
                            call.respond(HttpStatusCode.Unauthorized, "Invalid JWT Token")
                        } catch (e: NoTransformationFoundException) {
                            call.respond(HttpStatusCode.BadRequest)
                        }
                    }
                }
                /**
                 * delete an address
                 */
                delete("/addresses/{id}") {
                    val id = call.parameters["id"]?.toInt() ?: run {
                        call.respond(HttpStatusCode.BadRequest)
                        return@delete
                    }
                    userService.deleteUserAddress(id)
                    call.respond(HttpStatusCode.NoContent)

                }
                /**
                 * Get order history
                 */
                get("/orders") {
                    val principal = call.principal<JWTPrincipal>()!!
                    val userId = principal.payload.getClaim("userId").asInt()
                    call.respond(HttpStatusCode.OK, orderService.getOrdersByUserId(userId))
                }
            }
        }
    }
}