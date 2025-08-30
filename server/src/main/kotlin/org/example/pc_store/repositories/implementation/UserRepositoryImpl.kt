package org.example.pc_store.repositories.implementation

import org.example.pc_store.models.db.UserTable
import org.example.pc_store.models.dto.UserLoginRequest
import org.example.pc_store.models.dto.UserResponse
import org.example.pc_store.models.dto.UserSignupRequest
import org.example.pc_store.repositories.UserRepository
import org.jetbrains.exposed.exceptions.ExposedSQLException
import org.jetbrains.exposed.sql.exposedLogger
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction

class UserRepositoryImpl : UserRepository {
    override fun getAllUsers(): List<UserResponse> = TODO("Not yet implemented")

    override fun getUserById(id: Int): UserResponse? = transaction {
        UserTable
            .selectAll()
            .where { UserTable.id eq id }
            .map {
                UserResponse(
                    id = it[UserTable.id].value,
                    username = it[UserTable.username],
                    email = it[UserTable.email],
                    phoneNumber = it[UserTable.phoneNumber],
                    password = it[UserTable.password],
                    salt = it[UserTable.salt],
                )
            }
            .firstOrNull()
    }

    override fun getUserByUsername(username: String): UserResponse? = transaction {
        UserTable
            .selectAll()
            .where { UserTable.username eq username }
            .map {
                UserResponse(
                    id = it[UserTable.id].value,
                    username = it[UserTable.username],
                    email = it[UserTable.email],
                    phoneNumber = it[UserTable.phoneNumber],
                    password = it[UserTable.password],
                    salt = it[UserTable.salt],
                )
            }
            .firstOrNull()
    }

    override fun getUserByEmail(email: String): UserResponse? = transaction {
        UserTable
            .selectAll()
            .where { UserTable.email eq email }
            .map {
                UserResponse(
                    id = it[UserTable.id].value,
                    username = it[UserTable.username],
                    email = it[UserTable.email],
                    phoneNumber = it[UserTable.phoneNumber],
                    password = it[UserTable.password],
                    salt = it[UserTable.salt],
                )
            }
            .firstOrNull()
    }

    override fun createUser(userRequest: UserSignupRequest) {
        try {
            UserTable.insert {
                it[username] = userRequest.username
                it[email] = userRequest.email
                it[phoneNumber] = userRequest.phoneNumber
                it[password] = userRequest.password
                it[salt] = userRequest.salt
            }
        } catch (e: ExposedSQLException) {
            exposedLogger.error("${e.message}")
            throw IllegalArgumentException("User already exists")
        }
    }

    override fun updateUser(userRequest: UserSignupRequest) {
        TODO("Not yet implemented")
    }

    override fun deleteUser(userRequest: UserLoginRequest) {
        TODO("Not yet implemented")
    }
}