package org.example.pc_store.models.dto

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class OrderResponse(
    val id: Int,
    val user: UserResponse,
    val orderDate: LocalDate,
    val paymentMethod: UserPaymentMethodResponse,
    val shippingAddress: AddressResponse,
    val shippingMethod: ShippingMethodResponse,
    val orderTotal: Float,
    val orderStatus: OrderStatusDto
)

@Serializable
data class OrderRequest(
    val userId: Int,
    val orderDate: LocalDate,
    val paymentMethodId: Int,
    val shippingAddressId: Int,
    val shippingMethodId: Int,
    val orderTotal: Float,
    val orderStatusId: Int
)

@Serializable
data class ShippingMethodResponse(
    val id: Int,
    val name: String,
    val shippingPrice: Float,
)

@Serializable
data class OrderStatusDto(
    val id: Int,
    val status: String
)
