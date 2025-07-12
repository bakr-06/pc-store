package org.example.pc_store.routes

import io.ktor.server.application.Application
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.patch
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.routing.routing

fun Application.productRoutes() {
    routing {
        route("/products") {
            /**
             * Get all products
             */
            get {  }
            /**
             * Get a product by id
             */
            get("/{id}") {}
            /**
             * Get products categories
             */
            get("/categories") {}
            // Admin endpoints
            /**
             *  Add a new product
             */
            post {}
            /**
             * Edit product
             */
            patch("/{id}") {}
            /**
             * Add a review to a product
             */
            post("/{id}/reviews") {}
            /**
             * Get reviews for a product
             */
            get("/{id}/reviews") {}
            /**
             * Delete a review on a product
             * Admin only
             */
            delete("/{id}/reviews/{reviewId}") {  }

        }
    }
}