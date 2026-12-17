package com.example.pr52_yanitzki.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightStoreColors = lightColorScheme(
    primary = Color(0xFF2E7D32),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFC8E6C9),
    secondary = Color(0xFFEF6C00),
    background = Color(0xFFF9FBF9),
    surface = Color.White
)

private val DarkStoreColors = darkColorScheme(
    primary = Color(0xFF81C784),
    onPrimary = Color(0xFF00390A),
    primaryContainer = Color(0xFF1B5E20),
    secondary = Color(0xFFFFB74D),
    background = Color(0xFF121612),
    surface = Color(0xFF1E241E)
)

@Composable
fun GroceryStoreTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkStoreColors else LightStoreColors
    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}