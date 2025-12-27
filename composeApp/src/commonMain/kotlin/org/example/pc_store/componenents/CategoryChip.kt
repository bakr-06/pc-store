package org.example.pc_store.componenents

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.example.pc_store.theme.PcStoreTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CategoryChip(
    label: String,
    modifier: Modifier = Modifier,
    selected: Boolean,
    leadingIcon: @Composable () -> Unit,
    onClick: (() -> Unit)
) {
    FilterChip(
        onClick = onClick,
        label = {
            Text(text = label)
        },
        selected = selected,
        leadingIcon = leadingIcon,
        shape = MaterialTheme.shapes.small,
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
private fun CategoryChipPreview() {
    PcStoreTheme {
        CategoryChip(
            label = "Gaming",
            selected = true,
            leadingIcon = {
                Icon(Icons.Filled.Gamepad, contentDescription = null)
            },
        ) {

        }
    }
}