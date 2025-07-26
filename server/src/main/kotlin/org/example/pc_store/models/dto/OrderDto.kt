package org.example.pc_store.models.dto

import kotlinx.datetime.LocalDate

data class OrderResponse(
    val user: UserResponse,
    val orderDate: LocalDate,
    val paymentMethod: UserPaymentMethodDto,
    val shippingAddress: AddressResponse,
    val shippingMethod: ShippingMethodResponse,
    val orderTotal: Float,
    val orderStatus: OrderStatusDto
)

data class OrderRequest(
    val userId: Int,
    val orderDate: LocalDate,
    val paymentMethodId: Int,
    val shippingAddressId: Int,
    val shippingMethodId: Int,
    val orderTotal: Float,
    val orderStatusId: Int
)

data class ShippingMethodResponse(
    val id: Int,
    val name: String,
    val shippingPrice: Float,
)

data class OrderStatusDto(
    val id: Int,
    val status: String
)
