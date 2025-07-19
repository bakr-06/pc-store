package org.example.pc_store.services

import org.example.pc_store.models.dto.CategoryDto
import org.example.pc_store.repositories.CategoryRepository
import org.jetbrains.exposed.sql.transactions.transaction

class CategoryService(private val repository: CategoryRepository) {
    fun getAllCategories(): List<CategoryDto> =
        transaction {
            repository.getAllCategories()
        }

    fun getSubcategories(parentCategoryId: Int): List<CategoryDto> =
        transaction {
            repository.getSubcategories(parentCategoryId)
        }

    fun getCategoryById(categoryId: Int): CategoryDto? =
        transaction {
            repository.getCategoryById(categoryId)
        }

    fun createCategory(categoryDto: CategoryDto) =
        transaction {
            repository.createCategory(categoryDto)
        }

    fun updateCategory(categoryId: Int, categoryDto: CategoryDto) =
        transaction {
            repository.updateCategory(categoryId, categoryDto)
        }

    fun deleteCategory(categoryId: Int) = transaction { repository.deleteCategory(categoryId) }
}