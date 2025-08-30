package org.example.pc_store.services

import org.example.pc_store.models.dto.UserSignupRequest
import org.example.pc_store.repositories.UserRepository
import org.jetbrains.exposed.sql.transactions.transaction

class AuthService(private val repository: UserRepository) {
    fun signup(request: UserSignupRequest) = transaction {
        repository.createUser(request)
    }
}