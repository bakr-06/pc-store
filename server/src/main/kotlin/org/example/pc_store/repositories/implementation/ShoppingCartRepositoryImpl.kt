package org.example.pc_store.repositories.implementation

import org.example.pc_store.models.db.ShoppingCartTable
import org.example.pc_store.models.db.ShoppingCartItemTable
import org.example.pc_store.models.dto.ShoppingCartItemResponse
import org.example.pc_store.models.dto.ShoppingCartRequest
import org.example.pc_store.models.dto.ShoppingCartResponse
import org.example.pc_store.repositories.ShoppingCartRepository
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll

class ShoppingCartRepositoryImpl : ShoppingCartRepository {
    override fun getAllCarts(): List<ShoppingCartResponse> =
        ShoppingCartTable
            .selectAll()
            .map {
                ShoppingCartResponse(
                    id = it[ShoppingCartTable.id].value,
                    userId = it[ShoppingCartTable.userId].value,
                    items = getCartItems(it[ShoppingCartTable.id].value)
                )
            }


    override fun getCartById(id: Int): ShoppingCartResponse =
        ShoppingCartTable
            .selectAll()
            .where { ShoppingCartTable.id eq id }
            .map {
                ShoppingCartResponse(
                    id = it[ShoppingCartTable.id].value,
                    userId = it[ShoppingCartTable.userId].value,
                    items = getCartItems(it[ShoppingCartTable.id].value)
                )
            }.first()

    override fun getCartByUserId(userId: Int): ShoppingCartResponse =
        ShoppingCartTable
            .selectAll()
            .where { ShoppingCartTable.userId eq userId }
            .map {
                ShoppingCartResponse(
                    id = it[ShoppingCartTable.id].value,
                    userId = it[ShoppingCartTable.userId].value,
                    items = getCartItems(it[ShoppingCartTable.id].value)
                )
            }.first()


    private fun getCartItems(id: Int): List<ShoppingCartItemResponse> {
        return ShoppingCartItemTable.selectAll().where { ShoppingCartItemTable.cartId eq id }.map {
            ShoppingCartItemResponse(
                id = it[ShoppingCartItemTable.id].value,
                cartId = it[ShoppingCartItemTable.cartId].value,
                productId = it[ShoppingCartItemTable.productItemId].value,
                quantity = it[ShoppingCartItemTable.quantity],
            )
        }
    }

    override fun createCart(userId: Int) {
        ShoppingCartTable.insert {
            it[this.userId] = userId
        }
    }

    override fun addItemToCart(cartItemRequest: ShoppingCartRequest) {
        ShoppingCartItemTable.insert {
            it[cartId] = cartItemRequest.cartId
            it[productItemId] = cartItemRequest.productItemId
            it[quantity] = cartItemRequest.quantity
        }
    }

    override fun updateQuantity(itemId: Int, newQuantity: Int) {
        TODO("Not yet implemented")
    }

    override fun deleteItemFromCart(cartItemId: Int) {
        ShoppingCartItemTable.deleteWhere { id eq cartItemId }
    }

    override fun deleteCart(cartId: Int) {
        ShoppingCartTable.deleteWhere { id eq cartId }
    }
}