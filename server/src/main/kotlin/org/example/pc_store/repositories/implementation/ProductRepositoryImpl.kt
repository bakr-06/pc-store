package org.example.pc_store.repositories.implementation

import org.example.pc_store.models.db.ProductItemTable
import org.example.pc_store.models.db.ProductTable
import org.example.pc_store.models.dto.ProductRequest
import org.example.pc_store.models.dto.ProductResponse
import org.example.pc_store.repositories.ProductRepository
import org.jetbrains.exposed.sql.JoinType
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll

class ProductRepositoryImpl : ProductRepository {
    override fun getAllProducts(): List<ProductResponse> {
        return ProductTable.join(
            ProductItemTable,
            JoinType.INNER,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .map {
                ProductResponse(
                    id = it[ProductTable.id].value,
                    name = it[ProductTable.name],
                    description = it[ProductTable.description],
                    categoryId = it[ProductTable.categoryId].value,
                    price = it[ProductItemTable.price]
                )
            }
    }

    override fun getProductsByCategoryId(categoryId: Int): List<ProductResponse> {
        return ProductTable.join(
            ProductItemTable,
            JoinType.INNER,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .where { ProductTable.categoryId eq categoryId }
            .map {
                ProductResponse(
                    id = it[ProductTable.id].value,
                    name = it[ProductTable.name],
                    description = it[ProductTable.description],
                    categoryId = it[ProductTable.categoryId].value,
                    price = it[ProductItemTable.price]
                )
            }
    }

    override fun getProductById(id: Int): ProductResponse? {
        return ProductTable.join(
            ProductItemTable,
            JoinType.INNER,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .where { ProductTable.id eq id }
            .map {
                ProductResponse(
                    id = it[ProductTable.id].value,
                    name = it[ProductTable.name],
                    description = it[ProductTable.description],
                    categoryId = it[ProductTable.categoryId].value,
                    price = it[ProductItemTable.price]
                )
            }.firstOrNull()
    }

    override fun createProduct(productRequest: ProductRequest) {
        val id = ProductTable.insert {
            it[name] = productRequest.name
            it[description] = productRequest.description
            it[categoryId] = productRequest.categoryId
        } get ProductTable.id

        ProductItemTable.insert {
            it[productId] = id
            it[sku] = productRequest.sku
            it[quantity] = productRequest.quantity
            it[price] = productRequest.price
        }
    }

    override fun updateProduct(id: Int, productRequest: ProductRequest) { /* TODO: Implement later */
    }

    override fun deleteProduct(id: Int) {
        ProductTable.deleteWhere { ProductTable.id eq id }
    }
}