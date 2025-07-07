package org.example.pc_store.db.tables

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.Table


object ProductItem: IntIdTable("product_item") {
    val productId = reference("product_id", Product.id)
    val sku = varchar("sku", 16)
    val quantity = integer("quantity")
    val price = float("price")
}

object Product : IntIdTable("product") {
    val categoryId = reference("category_id", ProductCategory.id)
    val name = varchar("name", 255)
    val description = varchar("description", 255)
}

object ProductCategory: IntIdTable("product_category") {
    val parentCategoryId = reference("parent_category_id", id)
    val orderId = reference("order_id", ShopOrder.id)
    val categoryName = varchar("category_name", 255)
}

object Variation: IntIdTable("variation") {
    val categoryId = reference("category_id", ProductCategory.id)
    val value = varchar("value", 255)
}

object VariationOption: IntIdTable("variation_option") {
    val variationId = reference("variation_id", Variation.id)
    val value = varchar("value", 255)
}

object ProductConfiguration: Table("product_configuration") {
    val productItemId = reference("product_item_id", ProductItem.id)
    val variationOptionId = reference("variation_option_id", VariationOption.id)
}