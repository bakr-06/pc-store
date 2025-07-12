package org.example.pc_store.routes

import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.orderRoutes() {
    routing {
        /**
         * Place a new order
         */
        post("/orders") {}
        // Admin only
        route("/admin/orders") {
            /**
             * Get orders for all users
             */
            get {}
            /**
             * Get order by id
             */
            get("/{id}") {}
            /**
             * Change order status
             */
            patch("/{id}/status") {}
        }
    }
}