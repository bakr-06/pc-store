package org.example.pc_store.models.dto

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val id: Int,
    val name: String,
    val email: String,
)

@Serializable
data class UserPaymentMethodDto(
    val id: Int,
    val user: UserResponse,
    val paymentType: PaymentTypeDto,
    val provider: String?,
    val accountNumber: String,
    val expiryDate: LocalDate,
    val isDefault: Boolean = false,
)

@Serializable
data class PaymentTypeDto(
    val id: Int,
    val value: String
)