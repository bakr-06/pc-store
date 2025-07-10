package org.example.pc_store.models.db

import org.jetbrains.exposed.dao.id.IntIdTable

object ShoppingCartTable : IntIdTable("shopping_cart") {
    val userId = reference("user_id", UserTable.id)
    val productItemId = reference("product_item_id", ProductCategoryTable.id)
    val quantity = integer("quantity")
}

object UserReviewTable : IntIdTable("user_review") {
    val userId = reference("user_id", UserTable.id)
    val orderedProductId = reference("ordered_product_id", ProductTable.id)
    val ratingValue = short("rating_value")
}
