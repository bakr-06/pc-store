package org.example.pc_store.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

private val Brand = Color(0xFF1E3A8A) // deep blue

val LightColorScheme = lightColorScheme(
    primary = Brand,
    onPrimary = Color.White,

    primaryContainer = Color(0xFFDDE3FF),
    onPrimaryContainer = Color(0xFF0A1B4D),

    secondary = Brand,
    onSecondary = Color.White,

    background = Color(0xFFF8F9FF),
    onBackground = Color(0xFF0F172A),

    surface = Color.White,
    onSurface = Color(0xFF0F172A),

    surfaceVariant = Color(0xFFE5E7EB),
    onSurfaceVariant = Color(0xFF374151),

    outline = Color(0xFF9CA3AF),
    error = Color(0xFFB3261E)
)

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF9DB4FF),
    onPrimary = Color(0xFF0A1B4D),

    primaryContainer = Brand,
    onPrimaryContainer = Color(0xFFDDE3FF),

    secondary = Color(0xFF9DB4FF),
    onSecondary = Color(0xFF0A1B4D),

    background = Color(0xFF0B1220),
    onBackground = Color(0xFFE5E7EB),

    surface = Color(0xFF111827),
    onSurface = Color(0xFFE5E7EB),

    surfaceVariant = Color(0xFF1F2937),
    onSurfaceVariant = Color(0xFFCBD5E1),

    outline = Color(0xFF6B7280),
    error = Color(0xFFF2B8B5)
)
