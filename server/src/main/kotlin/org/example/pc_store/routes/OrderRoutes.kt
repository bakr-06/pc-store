package org.example.pc_store.routes

import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.respond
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
            val order = service.getOrder(id.toInt()) ?: return@get call.respond(HttpStatusCode.NotFound)
            call.respond(HttpStatusCode.OK, order)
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
        delete("/{id}") {
            val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
            service.deleteOrder(id.toInt())
            return@delete call.respond(HttpStatusCode.OK)
        }
    }
}