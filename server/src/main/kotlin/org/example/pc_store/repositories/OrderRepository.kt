package org.example.pc_store.repositories

import org.example.pc_store.models.dto.OrderRequest
import org.example.pc_store.models.dto.OrderResponse

interface OrderRepository {

    fun getAllOrders(): List<OrderResponse>

    fun getOrdersByUserId(id: Int): List<OrderResponse>

    fun getOrderById(orderId: Int): OrderResponse?

    fun createOrder(orderRequest: OrderRequest)

    fun updateOrder(orderRequest: OrderRequest)

    fun updateStatus(id: Int, statusId: Int)

    fun deleteOrder(orderId: Int)
}