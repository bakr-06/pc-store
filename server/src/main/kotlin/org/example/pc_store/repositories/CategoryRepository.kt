package org.example.pc_store.repositories

import org.example.pc_store.models.dto.CategoryDto

interface CategoryRepository {

    fun getAllCategories(): List<CategoryDto>

    fun getSubcategories(categoryId: Int): List<CategoryDto>

    fun getCategoryById(categoryId: Int): CategoryDto?

    fun createCategory(category: CategoryDto)

    fun updateCategory(categoryId: Int, category: CategoryDto)

    fun deleteCategory(id: Int): Int
}