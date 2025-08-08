package org.example.pc_store.repositories

import org.example.pc_store.models.dto.UserLoginRequest
import org.example.pc_store.models.dto.UserResponse
import org.example.pc_store.models.dto.UserSignupRequest

interface UserRepository {

    fun getAllUsers(): List<UserResponse>

    fun getUserById(id: Int): UserResponse?

    fun getUserByUsername(username: String): UserResponse?

    fun getUserByEmail(email: String): UserResponse?

    fun createUser(userRequest: UserSignupRequest)

    fun updateUser(userRequest: UserSignupRequest)

    fun deleteUser(userRequest: UserLoginRequest)
}