package org.example.pc_store.componenents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.example.pc_store.theme.PcStoreTheme
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import pc_store.composeapp.generated.resources.Res
import pc_store.composeapp.generated.resources.compose_multiplatform

@Composable
fun ProductListItem(productUi: ProductUi, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(8.dp)
        ) {
            AsyncImage(
                model = productUi.image,
                contentDescription = null,
                placeholder = painterResource(Res.drawable.compose_multiplatform),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(150.dp)
            )
            Text(text = productUi.name, style = MaterialTheme.typography.bodyLarge)
            Text(text = productUi.price, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductListItemPreview() {
    PcStoreTheme {
        ProductListItem(products[0])
    }
}