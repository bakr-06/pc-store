package org.example.pc_store.models.db

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.kotlin.datetime.date

object User: IntIdTable("site_user") {
    val name = varchar("name", 255)
    val email = varchar("email", 255)
    val phoneNumber = varchar("phone_number", 255)
    val password = varchar("password", 255)
}

object UserPaymentMethod: IntIdTable("user_payment_method") {
    val userId = reference("user_id", User)
    val paymentTypeId = reference("payment_type_id", PaymentType.id)
    val provider = varchar("provider", 255)
    val accountNumber = varchar("account_number", 255)
    val expiryDate = date("expiry_date")
    val isDefault = bool("is_default").default(false)
}

object PaymentType: IntIdTable("payment_type") {
    val value = varchar("value", 255)
}