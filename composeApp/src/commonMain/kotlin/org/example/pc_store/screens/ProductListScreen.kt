package org.example.pc_store.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.pc_store.componenents.BottomBar
import org.example.pc_store.componenents.CategoryChipRow
import org.example.pc_store.componenents.ProductGrid
import org.example.pc_store.componenents.TopBar
import org.example.pc_store.componenents.products

@Composable
fun ProductListScreen() {
    var selectedIndex by remember { mutableStateOf(0) }
    Scaffold(
        modifier = Modifier.fillMaxSize().safeDrawingPadding(),
        topBar = { TopBar(modifier = Modifier.padding(horizontal = 16.dp)) },
        bottomBar = { BottomBar(modifier = Modifier.padding(horizontal = 16.dp)) },
    ) { contentPadding ->
        Column(
            modifier = Modifier.padding(contentPadding),
        ) {
            CategoryChipRow(
                listOf("CPU", "GPU", "Memory", "Storage"),
                selectedIndex = selectedIndex,
                paddingValues = PaddingValues(horizontal = 16.dp)
            ) {
                selectedIndex = it
            }
            ProductGrid(
                modifier = Modifier,
                contentPadding = PaddingValues(horizontal = 16.dp),
                products = products
            )
        }
    }
}
