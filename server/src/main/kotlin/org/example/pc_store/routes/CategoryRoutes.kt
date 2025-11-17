package org.example.pc_store.routes

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.models.dto.CategoryDto
import org.example.pc_store.services.CategoryService

fun Application.categoryRoutes(categoryService: CategoryService) {
    routing {
        route("/categories") {
            /**
             * Get products categories
             */
            get {
                call.respond(categoryService.getAllCategories())
            }
            get("/{id}") {
                val categoryId = call.parameters["id"]?.toIntOrNull() ?: return@get call.respond(HttpStatusCode.BadRequest)
                try {
                    call.respond(HttpStatusCode.OK, categoryService.getCategoryById(categoryId))
                } catch (e: NoSuchElementException) {
                    call.respond(HttpStatusCode.BadRequest, "no category with id $categoryId")
                }
            }
            get("/{id}/subcategories") {
                val categoryId = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
                call.respond(call.respond(categoryService.getSubcategories(categoryId.toInt())))
            }
            post {
                val category = call.receive<CategoryDto>()
                categoryService.createCategory(category)
            }
            delete("/{id}") {
                val categoryId = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
                categoryService.deleteCategory(categoryId.toInt())
            }
            patch("/{id}") {
                val categoryId = call.parameters["id"] ?: return@patch call.respond(HttpStatusCode.BadRequest)
                val category = call.receive<CategoryDto>()
                categoryService.updateCategory(categoryId.toInt(), category)
            }
        }
    }
}