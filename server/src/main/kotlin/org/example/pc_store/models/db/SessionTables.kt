package org.example.pc_store.models.db

import org.jetbrains.exposed.dao.id.IntIdTable

object ShoppingCartTable : IntIdTable("shopping_cart") {
    val userId = reference("user_id", UserTable.id)
}

object ShoppingCartItemTable : IntIdTable("shopping_cart_item") {
    val cartId = reference("cart_id", ShoppingCartTable.id)
    val productItemId = reference("product_item_id", ProductItemTable.id)
    val quantity = integer("quantity")
}

object UserReviewTable : IntIdTable("user_review") {
    val userId = reference("user_id", UserTable.id)
    val orderedProductId = reference("ordered_product_id", ProductTable.id)
    val ratingValue = decimal("rating_value", 2, 1).check { it.between(1.0, 5.0) }
}
