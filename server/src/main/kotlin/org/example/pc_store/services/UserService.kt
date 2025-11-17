package org.example.pc_store.services

import org.example.pc_store.models.dto.UserAddressRequest
import org.example.pc_store.models.dto.UserAddressResponse
import org.example.pc_store.models.dto.UserPaymentMethodRequest
import org.example.pc_store.models.dto.UserPaymentMethodResponse
import org.example.pc_store.repositories.UserRepository
import org.jetbrains.exposed.sql.transactions.transaction

class UserService(private val userRepository: UserRepository) {

    fun getUserById(userId: Int) = transaction {
        userRepository.getUserById(userId)
    }
    fun getUserByUsername(username: String) = transaction {
        userRepository.getUserByUsername(username)
    }
    fun getUserPaymentMethods(userId: Int): List<UserPaymentMethodResponse> = transaction {
        userRepository.getUserPaymentMethods(userId)
    }

    fun getUserAddresses(userId: Int): List<UserAddressResponse> = transaction {
        userRepository.getUserAddresses(userId)
    }

    fun createUserPaymentMethod(userPaymentMethodRequest: UserPaymentMethodRequest, userId: Int) = transaction {
        userRepository.createUserPaymentMethods(userPaymentMethodRequest, userId)
    }

    fun createUserAddress(addressRequest: UserAddressRequest, userId: Int) = transaction {
        userRepository.createUserAddress(addressRequest, userId)
    }

    fun deleteUserPaymentMethod(id: Int) = transaction {
        userRepository.deleteUserPaymentMethod(id)
    }

    fun deleteUserAddress(addressId: Int) = transaction {
        userRepository.deleteUserAddresses(addressId)
    }
}