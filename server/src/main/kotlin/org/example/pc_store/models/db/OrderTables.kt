package org.example.pc_store.models.db

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.kotlin.datetime.date

object ShopOrder : IntIdTable("shop_order") {
    val userId = reference("user_id", User.id)
    val orderDate = date("order_date")
    val paymentMethodId = reference("payment_method_id", UserPaymentMethod.id)
}

object OrderLine : IntIdTable("order_line") {
    val productItemId = reference("product_item_id", ProductItem.id)
    val orderId = reference("order_id", ShopOrder.id)
    val quantity = integer("quantity")
    val price = float("price")
}

object OrderStatus : IntIdTable("order_status") {
    val status = varchar("status", 255)
}

object ShippingMethod : IntIdTable("shipping_method") {
    val name = varchar("name", 255)
    val price = float("price")
}

