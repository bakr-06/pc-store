package org.example.pc_store

import androidx.compose.runtime.*
import org.example.pc_store.screens.ProductListScreen
import org.example.pc_store.theme.PcStoreTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview(showBackground = true)
fun App() {
    PcStoreTheme {
        ProductListScreen()
    }
}
