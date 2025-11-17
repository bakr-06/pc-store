package org.example.pc_store.repositories.implementation

import org.example.pc_store.models.dto.AddressResponse
import org.example.pc_store.models.dto.CountryDto
import org.example.pc_store.models.dto.PaymentTypeDto
import org.example.pc_store.models.dto.UserAddressRequest
import org.example.pc_store.models.dto.UserAddressResponse
import org.example.pc_store.models.dto.UserPaymentMethodRequest
import org.example.pc_store.models.dto.UserPaymentMethodResponse
import org.example.pc_store.models.dto.UserResponse
import org.example.pc_store.models.dto.UserSignupRequest
import org.example.pc_store.models.db.*
import org.example.pc_store.repositories.UserRepository
import org.jetbrains.exposed.exceptions.ExposedSQLException
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq

class UserRepositoryImpl : UserRepository {
    override fun getAllUsers(): List<UserResponse> = TODO("Not yet implemented")

    override fun getUserById(id: Int): UserResponse {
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
                    isAdmin = it[UserTable.isAdmin],
                )
            }
            .first()
    }

    override fun getUserByUsername(username: String): UserResponse {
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
                    isAdmin = it[UserTable.isAdmin],
                )
            }
            .first()
    }

    override fun getUserByEmail(email: String): UserResponse {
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
                    isAdmin = it[UserTable.isAdmin],
                )
            }
            .first()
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

    override fun getUserAddresses(userId: Int): List<UserAddressResponse> {
        return UserAddressTable
            .join(UserTable, JoinType.LEFT, onColumn = UserAddressTable.userId, otherColumn = UserTable.id)
            .join(AddressTable, JoinType.LEFT, onColumn = UserAddressTable.addressId, otherColumn = AddressTable.id)
            .join(CountryTable, JoinType.LEFT, onColumn = AddressTable.countryId, otherColumn = CountryTable.id)
            .selectAll()
            .where { UserAddressTable.userId eq userId }
            .map {
                UserAddressResponse(
                    userId = it[UserAddressTable.userId].value,
                    address = AddressResponse(
                        id = it[AddressTable.id].value,
                        streetNumber = it[AddressTable.streetNumber],
                        addressLine1 = it[AddressTable.addressLine1],
                        addressLine2 = it[AddressTable.addressLine2],
                        city = it[AddressTable.city],
                        region = it[AddressTable.region],
                        postalCode = it[AddressTable.postalCode],
                        country = CountryDto(
                            id = it[CountryTable.id].value,
                            name = it[CountryTable.name]
                        ),
                        unitNumber = it[AddressTable.unitNumber]
                    ),
                    isDefault = it[UserAddressTable.isDefault]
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

    override fun createUserAddress(userAddressRequest: UserAddressRequest, userId: Int) {
        val addressId = AddressTable.insertAndGetId {
            it[unitNumber] = userAddressRequest.address.unitNumber
            it[streetNumber] = userAddressRequest.address.streetNumber
            it[addressLine1] = userAddressRequest.address.addressLine1
            it[addressLine2] = userAddressRequest.address.addressLine2
            it[city] = userAddressRequest.address.city
            it[region] = userAddressRequest.address.region
            it[postalCode] = userAddressRequest.address.postalCode
            it[countryId] = userAddressRequest.address.countryId
        }.value
        UserAddressTable.insert {
            it[this.userId] = userId
            it[this.addressId] = addressId
            it[isDefault] = userAddressRequest.isDefault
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

    override fun deleteUserAddresses(addressId: Int) {
        AddressTable.deleteWhere { AddressTable.id eq addressId }
    }
}