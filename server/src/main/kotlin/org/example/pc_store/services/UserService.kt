package org.example.pc_store.services

import org.example.pc_store.models.dto.UserAddressDto
import org.example.pc_store.models.dto.UserPaymentMethodRequest
import org.example.pc_store.models.dto.UserPaymentMethodResponse
import org.example.pc_store.repositories.UserRepository
import org.jetbrains.exposed.sql.transactions.transaction

class UserService(private val userRepository: UserRepository) {
    fun getUserPaymentMethods(userId: Int): List<UserPaymentMethodResponse> = transaction {
        userRepository.getUserPaymentMethods(userId)
    }

    fun getUserAddresses(userId: Int): List<UserAddressDto> = transaction {
        userRepository.getUserAddresses(userId)
    }

    fun createUserPaymentMethod(userPaymentMethodRequest: UserPaymentMethodRequest, userId: Int) = transaction {
        userRepository.createUserPaymentMethods(userPaymentMethodRequest, userId)
    }

    fun deleteUserPaymentMethod(id: Int) = transaction {
        userRepository.deleteUserPaymentMethod(id)
    }
}