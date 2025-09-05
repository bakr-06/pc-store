package org.example.pc_store.repositories

import org.example.pc_store.models.dto.UserAddressRequest
import org.example.pc_store.models.dto.UserAddressResponse
import org.example.pc_store.models.dto.UserPaymentMethodRequest
import org.example.pc_store.models.dto.UserPaymentMethodResponse
import org.example.pc_store.models.dto.UserResponse
import org.example.pc_store.models.dto.UserSignupRequest

interface UserRepository {

    fun getAllUsers(): List<UserResponse>

    fun getUserById(id: Int): UserResponse?

    fun getUserByUsername(username: String): UserResponse?

    fun getUserByEmail(email: String): UserResponse?

    fun getUserPaymentMethods(userId: Int): List<UserPaymentMethodResponse>

    fun getUserAddresses(userId: Int): List<UserAddressResponse>

    fun createUser(userRequest: UserSignupRequest)

    fun createUserPaymentMethods(userPaymentMethodRequest: UserPaymentMethodRequest, userId: Int)

    fun createUserAddress(userAddressRequest: UserAddressRequest, userId: Int)

    fun updateUser(userRequest: UserSignupRequest)

    fun deleteUser(userId: Int)

    fun deleteUserPaymentMethod(paymentMethodId: Int)

    fun deleteUserAddresses(adressId: Int)
}