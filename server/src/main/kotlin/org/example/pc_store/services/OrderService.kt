package org.example.pc_store.services

import org.example.pc_store.models.dto.OrderRequest
import org.example.pc_store.models.dto.OrderResponse
import org.example.pc_store.repositories.OrderRepository
import org.jetbrains.exposed.sql.transactions.transaction

class OrderService(private val repository: OrderRepository) {

    fun getAllOrders(): List<OrderResponse> = transaction { repository.getAllOrders() }

    fun getOrdersByUserId(userId: Int): List<OrderResponse> =
        transaction { repository.getOrdersByUserId(userId) }

    fun getOrder(id: Int): OrderResponse? =
        transaction { repository.getOrderById(id) }

    fun placeOrder(dto: OrderRequest) = transaction {
        repository.createOrder(dto)
    }

    fun updateOrder(dto: OrderRequest) = transaction {
        repository.updateOrder(dto)
    }

    fun updateStatus(id: Int, statusId: Int) = transaction {
        repository.updateStatus(id, statusId)
    }

    fun deleteOrder(id: Int) = transaction { repository.deleteOrder(id) }

}