package org.example.pc_store.componenents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.pc_store.theme.PcStoreTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CategoryChipRow(
    categories: List<String>,
    selectedIndex: Int,
    paddingValues: PaddingValues = PaddingValues(0.dp),
    modifier: Modifier = Modifier,
    onClick: (Int) -> Unit,
) {
    Row(
        modifier = modifier,
    ) {
        LazyRow(
            contentPadding = paddingValues,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(categories.size) { index ->
                CategoryChip(
                    label = categories[index],
                    selected = selectedIndex == index,
                    leadingIcon = { Icon(Icons.Default.Computer, null) },
                    onClick = { onClick(index) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CategoryChipRowPreview() {
    PcStoreTheme {
        CategoryChipRow(categories = listOf("CPU", "GPU", "RAM"), selectedIndex = 1) {}
    }
}