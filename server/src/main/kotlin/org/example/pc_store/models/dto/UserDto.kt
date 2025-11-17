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
    val isAdmin: Boolean,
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

fun UserSignupRequest.validate() {
    if ((this.username.contains("^[a-zA-Z0-9_]") &&
                this.password.length < 8 &&
                this.email.contains("@"))
    ) {
        throw IllegalArgumentException("Invalid Signup Request")
    }
}

@Serializable
data class LoginResponse(val token: String)

@Serializable
data class UserPaymentMethodResponse(
    val id: Int,
    val userId: Int,
    val paymentType: PaymentTypeDto,
    val provider: String?,
    val accountNumber: String,
    val expiryDate: LocalDate,
    val isDefault: Boolean = false,
)

@Serializable
data class UserPaymentMethodRequest(
    val paymentTypeId: Int,
    val provider: String?,
    val accountNumber: String,
    val expiryDate: LocalDate,
    val isDefault: Boolean = false,
)

@Serializable
data class UserAddressResponse(
    val userId: Int,
    val address: AddressResponse,
    val isDefault: Boolean = false,
)

@Serializable
data class UserAddressRequest(
    val address: AddressRequest,
    val isDefault: Boolean = false,
)

@Serializable
data class PaymentTypeDto(
    val id: Int,
    val value: String
)
