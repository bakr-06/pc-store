package org.example.pc_store.services

import org.example.pc_store.JwtConfig
import org.example.pc_store.models.dto.UserLoginRequest
import org.example.pc_store.models.dto.UserResponse
import org.example.pc_store.models.dto.UserSignupRequest
import org.example.pc_store.repositories.UserRepository
import org.jetbrains.exposed.sql.transactions.transaction

class AuthService(private val repository: UserRepository, private val jwtConfig: JwtConfig) {
    fun signup(request: UserSignupRequest) = transaction {
        repository.createUser(request)
    }
    fun login(request: UserLoginRequest): String = transaction {
        val user: UserResponse = repository.getUserByUsername(request.username) ?: run {
            throw IllegalArgumentException("Username not found")
        }
        if (user.password != request.password) throw IllegalArgumentException("User password not matched")

        jwtConfig.makeToken(user.id)
    }
}