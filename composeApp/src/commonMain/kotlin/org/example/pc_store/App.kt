package org.example.pc_store

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import org.example.pc_store.products.presentation.ProductsViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App(viewModel: ProductsViewModel = koinViewModel()) {
    val uiState = viewModel.state.collectAsState().value
    MaterialTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Text(uiState.products)
        }
    }
}