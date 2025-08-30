package org.example.pc_store.models.dto

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val id: Int,
    val username: String,
    val email: String,
    val phoneNumber: String,
    val password: String,
    val salt: String,
)

@Serializable
data class UserLoginRequest(val username: String, val password: String)

@Serializable
data class UserSignupRequest(
    val username: String,
    val email: String,
    val phoneNumber: String,
    val password: String,
    val salt: String = ""
)

@Serializable
data class LoginResponse(val token: String)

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

fun UserSignupRequest.validate() {
    if((this.username.contains("^[a-zA-Z0-9_]") &&
            this.password.length < 8 &&
            this.email.contains("@"))) {
        throw IllegalArgumentException("Invalid Signup Request")
    }
}
