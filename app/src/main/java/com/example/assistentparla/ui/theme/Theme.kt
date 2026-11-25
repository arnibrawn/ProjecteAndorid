package com.example.assistentparla.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Només tema clar: fons blanc i text negre per tenir el màxim contrast
private val EsquemaClar = lightColorScheme(
    primary = BlauFosc,
    onPrimary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black
)

@Composable
fun AssistentParlaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaClar,
        typography = Typography,
        content = content
    )
}
