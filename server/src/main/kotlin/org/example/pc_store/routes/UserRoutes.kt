package org.example.pc_store.routes

import io.ktor.server.application.Application
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.patch
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.routing.routing

fun Application.userRoutes() {
    routing {
        post("/login") {}
        post("/register") {}
        route("/user/me") {
            /**
             * Get user information
             */
            get {}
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
            get("/addresses") {  }
            /**
             * Add a new address
             */
            post("/addresses") {  }
            /**
             * delete an address
             */
            delete("/addresses/{id}") {  }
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