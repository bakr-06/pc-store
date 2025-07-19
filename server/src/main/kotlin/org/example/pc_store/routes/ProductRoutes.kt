package org.example.pc_store.routes

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.models.dto.ProductRequest
import org.example.pc_store.models.dto.ReviewDto
import org.example.pc_store.services.ProductService

fun Application.productRoutes(productService: ProductService) {
    routing {
        get("/categories/{id}/products") {
            val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            call.respond(productService.getProductsByCategoryId(id.toInt()))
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
                val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
                val product = productService.getProductById(id.toInt()) ?: return@get call.respond(HttpStatusCode.NotFound)
                call.respond(product)
            }
            // Admin endpoints
            /**
             *  Add a new product
             */
            post {
                val product = call.receive<ProductRequest>()
                productService.createProduct(product)
                call.respond(HttpStatusCode.Created)
            }
            /**
             * Edit product
             */
            put("/{id}") {
                val id = call.parameters["id"] ?: return@put call.respond(HttpStatusCode.BadRequest)
                val product = call.receive<ProductRequest>()
                // Repository function not implemented yet
                productService.updateProduct(id.toInt(), product)
                call.respond(HttpStatusCode.OK)
            }

            /**
             * Delete product
             */
            delete("/{id}") {
                val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
                productService.deleteProduct(id.toInt())
                call.respond(HttpStatusCode.OK)
            }

            // TODO: Reviews
            /**
             * Add a review to a product
             */
            post("/{id}/reviews") {
                val review = call.receive<ReviewDto>()
                productService.addReview(review)
            }
            /**
             * Get reviews for a product
             */
            get("/{id}/reviews") {
                val productId = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
                productService.getProductReviews(productId.toInt())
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