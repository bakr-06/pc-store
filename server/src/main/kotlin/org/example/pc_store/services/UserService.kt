package org.example.pc_store.services

import org.example.pc_store.AuthError
import org.example.pc_store.JwtConfig
import org.example.pc_store.Result
import org.example.pc_store.models.dto.UserLoginRequest
import org.example.pc_store.models.dto.UserResponse
import org.example.pc_store.models.dto.UserSignupRequest
import org.example.pc_store.repositories.UserRepository
import org.jetbrains.exposed.exceptions.ExposedSQLException
import org.jetbrains.exposed.sql.transactions.transaction

class UserService(private val repository: UserRepository) {
    fun signup(request: UserSignupRequest): Result<Unit, AuthError> {
        return try {
            transaction {
                Result.Success(repository.createUser(request))
            }
        } catch (e: ExposedSQLException) {
            Result.Failure(AuthError.USER_ALREADY_EXISTS)
        }
    }

    fun login(request: UserLoginRequest, tokenConfig: JwtConfig): Result<String, AuthError> {
        val user: UserResponse = try {
            transaction {
                repository.getUserByUsername(request.username)
            }
        } catch (e: NoSuchElementException) {
            return Result.Failure(AuthError.USER_NOT_FOUND)
        }
        if (user.password != request.password) {
            return Result.Failure(AuthError.WRONG_CREDENTIALS)
        }
        return Result.Success(tokenConfig.makeToken(Pair("userId", user.id)))
    }

    fun getUserById(id: Int): Result<UserResponse, AuthError> {
        return try {
            transaction {
                Result.Success(repository.getUserById(id))
            }
        } catch (e: NoSuchElementException) {
            Result.Failure(AuthError.USER_NOT_FOUND)
        }
    }
}