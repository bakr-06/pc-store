package org.example.pc_store.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable

val shapes: @Composable () -> Shapes = @Composable {
    MaterialTheme.shapes.copy(
        small = RoundedCornerShape(percent = 100),
    )
}
