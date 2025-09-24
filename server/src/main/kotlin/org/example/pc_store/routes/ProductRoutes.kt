package org.example.pc_store.routes

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.models.dto.ProductRequest
import org.example.pc_store.models.dto.ReviewRequest
import org.example.pc_store.services.ProductService

fun Application.productRoutes(productService: ProductService) {
    routing {
        get("/categories/{id}/products") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest)
            call.respond(productService.getProductsByCategoryId(id))
        }
        route("/products") {
            /**
             * Get all products
             */
            get {
                call.respond(productService.getAllProducts())
            }
            /**
             * Get a product by id
             */
            get("/{id}") {
                val id = call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest)
                try {
                    call.respond(HttpStatusCode.OK, productService.getProductById(id))
                } catch (e: NoSuchElementException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }
            get("/{id}/details") {
                val id = call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest)
                try {
                    call.respond(HttpStatusCode.OK, productService.getProductDetailsById(id))
                } catch (e: NoSuchElementException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }
            // Admin endpoints
            /**
             *  Add a new product
             */
            post {
                try {
                    val product = call.receive<ProductRequest>()
                    productService.createProduct(product)
                } catch (e: BadRequestException) {
                    return@post call.respond(HttpStatusCode.BadRequest, "Missing required fields")
                }
                call.respond(HttpStatusCode.Created)
            }
            /**
             * Edit product
             */
            put("/{id}") {

                val id = call.parameters["id"]?.toIntOrNull() ?: return@put call.respond(HttpStatusCode.BadRequest)
                try {
                    val product = call.receive<ProductRequest>()
                    // TODO: Repository function not implemented yet
                    productService.updateProduct(id, product)
                } catch (e: BadRequestException) {
                    return@put call.respond(HttpStatusCode.BadRequest, "Missing required fields")
                }

                call.respond(HttpStatusCode.OK)
            }

            /**
             * Delete product
             */
            delete("/{id}") {
                val id = call.parameters["id"]?.toIntOrNull() ?: return@delete call.respond(HttpStatusCode.BadRequest)

                if (productService.deleteProduct(id) == 0) {
                    return@delete call.respond(HttpStatusCode.BadRequest, "Product not found")
                }
                call.respond(HttpStatusCode.OK)
            }

            /**
             * Get reviews for a product
             */
            get("/{id}/reviews") {
                val productId = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
                productService.getProductReviews(productId.toInt())
            }

            authenticate {
                /*
                 * Add a review to a product
                 */
                post("/{id}/reviews") {
                    val principal = call.principal<JWTPrincipal>()!!
                    val userId = principal.payload.getClaim("userId").asInt()
                    val review = call.receive<ReviewRequest>()
                    productService.addReview(review, userId)
                }
                /**
                 * Delete a review on a product
                 * Admin only
                 */
                delete("/{id}/reviews/{reviewId}") {
                    val reviewId = call.parameters["reviewId"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
                    productService.deleteReview(reviewId.toInt())
                }
            }
        }
    }
}