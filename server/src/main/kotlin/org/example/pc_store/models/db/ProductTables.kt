package org.example.pc_store.models.db

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.ReferenceOption
import org.jetbrains.exposed.sql.Table


// TODO: Add image attribute
object ProductItemTable: IntIdTable("product_item") {
    val productId = reference("product_id", ProductTable.id, onDelete = ReferenceOption.CASCADE)
    val sku = varchar("sku", 16)
    val quantity = integer("quantity")
    val price = float("price")
}

object ProductTable : IntIdTable("product") {
    val categoryId = reference("category_id", ProductCategoryTable.id)
    val name = varchar("name", 255)
    val description = varchar("description", 255)
}

object ProductCategoryTable: IntIdTable("product_category") {
    val parentCategoryId = optReference("parent_category_id", id)
    val categoryName = varchar("category_name", 255)
}

object VariationTable: IntIdTable("variation") {
    val categoryId = reference("category_id", ProductCategoryTable.id)
    val value = varchar("value", 255)
}

object VariationOptionTable: IntIdTable("variation_option") {
    val variationId = reference("variation_id", VariationTable.id)
    val value = varchar("value", 255)
}

object ProductConfigurationTable: Table("product_configuration") {
    val productItemId = reference("product_item_id", ProductItemTable.id)
    val variationOptionId = reference("variation_option_id", VariationOptionTable.id)
}