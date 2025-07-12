package org.example.pc_store.routes

import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.routeCart() {
    routing {
        route("/cart") {
            /**
             * Get items in user's cart
             */
            get {}
            /**
             * Add item to cart
             */
            post("/items") {  }
            /**
             * Remove item from user's cart
             */
            delete("/items/{id}") {  }
            /**
             * Checkout items in cart
             */
            post("/checkout") {}
        }
    }
}