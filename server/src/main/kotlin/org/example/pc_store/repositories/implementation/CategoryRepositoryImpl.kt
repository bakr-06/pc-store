package org.example.pc_store.repositories.implementation

import org.example.pc_store.models.db.ProductCategoryTable
import org.example.pc_store.models.db.ProductCategoryTable.categoryName
import org.example.pc_store.models.db.ProductCategoryTable.parentCategoryId
import org.example.pc_store.models.db.ProductTable
import org.example.pc_store.models.dto.CategoryDto
import org.example.pc_store.repositories.CategoryRepository
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.update

class CategoryRepositoryImpl : CategoryRepository {
    override fun getAllCategories(): List<CategoryDto> =
        ProductCategoryTable
            .selectAll()
            .map {
                CategoryDto(
                    id = it[ProductCategoryTable.id].value,
                    parentCategoryId = it[parentCategoryId]?.value,
                    categoryName = it[categoryName],
                )
            }


    override fun getSubcategories(categoryId: Int): List<CategoryDto> =
        ProductCategoryTable
            .selectAll()
            .where { parentCategoryId eq null }
            .map {
                CategoryDto(
                    id = it[ProductCategoryTable.id].value,
                    parentCategoryId = it[parentCategoryId]?.value,
                    categoryName = it[categoryName],
                )
            }


    override fun getCategoryById(categoryId: Int): CategoryDto? =
        ProductCategoryTable
            .selectAll()
            .where { ProductTable.id eq categoryId }
            .map {
                CategoryDto(
                    id = it[ProductCategoryTable.id].value,
                    parentCategoryId = it[parentCategoryId]?.value,
                    categoryName = it[categoryName],
                )
            }.firstOrNull()


    override fun createCategory(category: CategoryDto) {
        ProductCategoryTable
            .insert {
                it[parentCategoryId] = category.parentCategoryId
                it[categoryName] = category.categoryName
            }
    }

    override fun updateCategory(category: CategoryDto) {
        ProductTable.update({ ProductTable.id eq category.id }) {
            it[parentCategoryId] = category.parentCategoryId
            it[categoryName] = category.categoryName
        }
    }

    override fun deleteCategory(category: CategoryDto) = ProductTable.deleteWhere { ProductTable.id eq category.id }
}