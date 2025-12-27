package org.example.pc_store.componenents

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.pc_store.theme.PcStoreTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ProductGrid(modifier: Modifier = Modifier, contentPadding: PaddingValues, products: List<ProductUi>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = contentPadding,
        modifier = modifier,
    ) {
        items(products) {
            ProductListItem(it, modifier = Modifier.padding(4.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductGridPreview() {
    PcStoreTheme {
        ProductGrid(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            products = products
        )
    }
}