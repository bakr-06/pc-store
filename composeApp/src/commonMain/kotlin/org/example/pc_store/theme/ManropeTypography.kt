package org.example.pc_store.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import pc_store.composeapp.generated.resources.Manrope_Bold
import pc_store.composeapp.generated.resources.Manrope_ExtraBold
import pc_store.composeapp.generated.resources.Manrope_ExtraLight
import pc_store.composeapp.generated.resources.Manrope_Light
import pc_store.composeapp.generated.resources.Manrope_Medium
import pc_store.composeapp.generated.resources.Manrope_Regular
import pc_store.composeapp.generated.resources.Manrope_SemiBold
import pc_store.composeapp.generated.resources.Res

@Composable
fun manropeTypography(): Typography {
    val manropeFamily = FontFamily(
        Font(resource = Res.font.Manrope_ExtraLight, weight = FontWeight.ExtraLight),
        Font(resource = Res.font.Manrope_Light, weight = FontWeight.Light),
        Font(resource = Res.font.Manrope_Regular, weight = FontWeight.Normal),
        Font(resource = Res.font.Manrope_Medium, weight = FontWeight.Medium),
        Font(resource = Res.font.Manrope_SemiBold, weight = FontWeight.SemiBold),
        Font(resource = Res.font.Manrope_Bold, weight = FontWeight.Bold),
        Font(resource = Res.font.Manrope_ExtraBold, weight = FontWeight.ExtraBold),
    )
    return with(MaterialTheme.typography) {
        copy(
            displayLarge = displayLarge.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Bold),
            displayMedium = displayMedium.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Bold),
            displaySmall = displaySmall.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Bold),
            headlineLarge = headlineLarge.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Bold),
            headlineMedium = headlineMedium.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Bold),
            headlineSmall = headlineSmall.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Bold),
            titleLarge = titleLarge.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Bold),
            titleMedium = titleMedium.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Bold),
            titleSmall = titleSmall.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Bold),
            labelLarge = labelLarge.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Normal),
            labelMedium = labelMedium.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Normal),
            labelSmall = labelSmall.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Normal),
            bodyLarge = bodyLarge.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Normal),
            bodyMedium = bodyMedium.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Normal),
            bodySmall = bodySmall.copy(fontFamily = manropeFamily, fontWeight = FontWeight.Normal),
        )
    }
}