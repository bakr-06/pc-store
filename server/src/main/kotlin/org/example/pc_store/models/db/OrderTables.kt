package org.example.pc_store.models.db

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.kotlin.datetime.date

object OrderTable : IntIdTable("shop_order") {
    val userId = reference("user_id", UserTable.id)
    val orderDate = date("order_date")
    val paymentMethodId = reference("payment_method_id", UserPaymentMethodTable.id)
    val shippingAddressId = reference("shipping_address", AddressTable.id)
    val shippingMethodId = reference("shipping_method", ShippingMethod.id)
    val orderTotal = float("total")
    val orderStatus = reference("order_status", OrderStatusTable.id)
}

object OrderLineTable : IntIdTable("order_line") {
    val productItemId = reference("product_item_id", ProductItemTable.id)
    val orderId = reference("order_id", OrderTable.id)
    val quantity = integer("quantity")
    val price = float("price")
}

object OrderStatusTable : IntIdTable("order_status") {
    val status = varchar("status", 255)
}

object ShippingMethod : IntIdTable("shipping_method") {
    val name = varchar("name", 255)
    val shippingPrice = float("price")
}

