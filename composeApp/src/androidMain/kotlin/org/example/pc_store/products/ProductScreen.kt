package org.example.pc_store.products

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.example.pc_store.products.components.ProductList

@Composable
fun ProductScreen(modifier: Modifier = Modifier) {
    MaterialTheme {
        ProductList(modifier = modifier.fillMaxSize())
    }
}