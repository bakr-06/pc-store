package org.example.pc_store.routes

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.models.dto.OrderRequest
import org.example.pc_store.services.OrderService

fun Application.orderRoutes(service: OrderService) = routing {
    /**
     * Place a new order
     */
    post("/orders") {
        val order = call.receive<OrderRequest>()
        service.placeOrder(order)
        call.respond(HttpStatusCode.Created)
    }

    /**
     * Cancel order
     */
    delete("/orders/{id}/cancel") {
        val orderId = call.parameters["id"]!!.toInt()
        service.deleteOrder(orderId)
        call.respond(HttpStatusCode.NoContent)
    }

    // Admin only
    route("/admin/orders") {
        /**
         * Get orders for all users
         */
        get {
            call.respond(HttpStatusCode.OK, service.getAllOrders())
        }
        /**
         * Get order by id
         */
        get("/{id}") {
            val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            try {
                val order = service.getOrder(id.toInt())
                call.respond(HttpStatusCode.OK, order)
            } catch (e: NoSuchElementException) {
                return@get call.respond(HttpStatusCode.NotFound)
            }
        }
        /**
         * Change order status
         */
        patch("/{id}/status") {
            val id = call.parameters["id"] ?: return@patch call.respond(HttpStatusCode.BadRequest)
            val newStatus = call.receive<String>().toInt()
            service.updateStatus(id.toInt(), newStatus)
            call.respond(HttpStatusCode.OK, newStatus)
        }
    }
}