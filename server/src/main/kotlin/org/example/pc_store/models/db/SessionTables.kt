package org.example.pc_store.models.db

import org.jetbrains.exposed.dao.id.IntIdTable

object ShoppingCart : IntIdTable("shopping_cart") {
    val userId = reference("user_id", User.id)
    val productItemId = reference("product_item_id", ProductCategory.id)
    val quantity = integer("quantity")
}

object UserReview : IntIdTable("user_review") {
    val userId = reference("user_id", User.id)
    val orderedProductId = reference("ordered_product_id", Product.id)
    val ratingValue = short("rating_value")
}
