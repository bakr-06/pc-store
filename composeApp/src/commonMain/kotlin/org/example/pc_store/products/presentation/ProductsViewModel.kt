package org.example.pc_store.products.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.example.pc_store.core.onFailure
import org.example.pc_store.core.onSuccess
import org.example.pc_store.products.data.repository.ProductsRepository

class ProductsViewModel(private val repository: ProductsRepository) : ViewModel() {

    private val _state = MutableStateFlow(ProductsUiState())
    val state: StateFlow<ProductsUiState> = _state
        .onStart { loadProducts() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ProductsUiState()
        )

    fun loadProducts() {
        _state.update {
            it.copy(isLoading = true)
        }
        viewModelScope.launch {
            repository.getAllProducts()
                .onSuccess { products ->
                    _state.update { state ->
                        state.copy(products = products, isLoading = false)
                    }
                }
                .onFailure { error ->
                    _state.update { it.copy(isLoading = false) }
                    Napier.e("Error while fetching products from API: $error")
                }
        }
    }
}