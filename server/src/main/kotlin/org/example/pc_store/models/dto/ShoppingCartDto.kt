package org.example.pc_store.models.dto

import kotlinx.serialization.Serializable

@Serializable
data class ShoppingCartRequest(
    val cartId: Int,
    val productItemId: Int,
    val quantity: Int,
)

@Serializable
data class ShoppingCartResponse(
    val id: Int,
    val userId: Int,
    val items: List<ShoppingCartItemResponse>
)

@Serializable
data class ShoppingCartItemResponse(
    val id: Int,
    val cartId: Int,
    val productId: Int,
    val quantity: Int,
)
