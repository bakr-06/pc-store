package org.example.pc_store.repositories.implementation

import org.example.pc_store.models.db.PaymentTypeTable
import org.example.pc_store.models.db.UserPaymentMethodTable
import org.example.pc_store.models.db.UserTable
import org.example.pc_store.models.dto.*
import org.example.pc_store.repositories.UserRepository
import org.jetbrains.exposed.exceptions.ExposedSQLException
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq

class UserRepositoryImpl : UserRepository {
    override fun getAllUsers(): List<UserResponse> = TODO("Not yet implemented")

    override fun getUserById(id: Int): UserResponse? {
        return UserTable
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

    override fun getUserByUsername(username: String): UserResponse? {
        return UserTable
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

    override fun getUserByEmail(email: String): UserResponse? {
        return UserTable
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

    override fun getUserPaymentMethods(userId: Int): List<UserPaymentMethodResponse> {
        return UserPaymentMethodTable
            .join(PaymentTypeTable, JoinType.LEFT)
            .selectAll()
            .where { UserPaymentMethodTable.userId eq userId }
            .map {
                UserPaymentMethodResponse(
                    id = it[UserPaymentMethodTable.id].value,
                    userId = it[UserPaymentMethodTable.userId].value,
                    paymentType = PaymentTypeDto(
                        id = it[PaymentTypeTable.id].value,
                        value = it[PaymentTypeTable.value]
                    ),
                    provider = it[UserPaymentMethodTable.provider],
                    accountNumber = it[UserPaymentMethodTable.accountNumber],
                    expiryDate = it[UserPaymentMethodTable.expiryDate],
                    isDefault = it[UserPaymentMethodTable.isDefault],
                )
            }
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

    override fun createUserPaymentMethods(userPaymentMethodRequest: UserPaymentMethodRequest, userId: Int) {
        UserPaymentMethodTable.insert {
            it[UserPaymentMethodTable.userId] = userId
            it[paymentTypeId] = userPaymentMethodRequest.paymentTypeId
            it[provider] = userPaymentMethodRequest.provider
            it[accountNumber] = userPaymentMethodRequest.accountNumber
            it[expiryDate] = userPaymentMethodRequest.expiryDate
            it[isDefault] = userPaymentMethodRequest.isDefault
        }
    }

    override fun updateUser(userRequest: UserSignupRequest) {
        TODO("Not yet implemented")
    }

    override fun deleteUser(userId: Int) {
        TODO("Not yet implemented")
    }

    override fun deleteUserPaymentMethod(paymentMethodId: Int) {
        UserPaymentMethodTable.deleteWhere { UserPaymentMethodTable.id eq paymentMethodId }
    }
}