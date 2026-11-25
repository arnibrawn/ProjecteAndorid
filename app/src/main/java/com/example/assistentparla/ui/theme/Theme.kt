package com.example.assistentparla.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Només tema clar: fons clar i text fosc per tenir bon contrast
private val EsquemaClar = lightColorScheme(
    primary = Principal,
    onPrimary = Blanc,
    background = Fons,
    onBackground = TextFosc,
    surface = Blanc,
    onSurface = TextFosc
)

@Composable
fun AssistentParlaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaClar,
        typography = Typography,
        content = content
    )
}
