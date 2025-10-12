package org.example.pc_store.models.db

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.ReferenceOption
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.kotlin.datetime.date

object UserTable : IntIdTable("site_user") {
    val username = varchar("username", 255).uniqueIndex()
    val email = varchar("email", 255).uniqueIndex()
    val phoneNumber = varchar("phone_number", 255)
    val password = varchar("password", 255)
    val salt = varchar("salt", 32)
    val isAdmin = bool("is_admin").default(false)
}

object UserPaymentMethodTable : IntIdTable("user_payment_method") {
    val userId = reference("user_id", UserTable.id)
    val paymentTypeId = reference("payment_type_id", PaymentTypeTable.id)
    val provider = varchar("provider", 255).nullable()
    val accountNumber = varchar("account_number", 255)
    val expiryDate = date("expiry_date")
    val isDefault = bool("is_default").default(false)
}

object UserAddressTable : Table("user_address") {
    val userId = reference("user_id", UserTable.id)
    val addressId = reference("address_id", AddressTable.id, onDelete = ReferenceOption.CASCADE)
    val isDefault = bool("is_default").default(false)
}

object PaymentTypeTable : IntIdTable("payment_type") {
    val value = varchar("value", 255)
}