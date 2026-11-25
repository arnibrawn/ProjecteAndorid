package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.assistentparla.ui.theme.Blanc
import com.example.assistentparla.ui.theme.Principal
import com.example.assistentparla.ui.theme.TextFosc

// Pestanyes de la barra de baix: ruta i nom que es veu
val pestanyes = listOf(
    "home" to "Inici",
    "favorits" to "Favorits",
    "historial" to "Historial",
    "entrenament" to "Entrenar"
)

// Barra de baix amb text (sense icones). La pestanya actual surt de color.
@Composable
fun BarraInferior(rutaActual: String, onPestanya: (String) -> Unit) {
    Surface(color = Blanc, shadowElevation = 8.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            for ((ruta, nom) in pestanyes) {
                val triada = ruta == rutaActual
                Button(
                    onClick = { onPestanya(ruta) },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 56.dp),
                    shape = RoundedCornerShape(16.dp),
                    contentPadding = ButtonDefaults.TextButtonContentPadding,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (triada) Principal else Blanc,
                        contentColor = if (triada) Blanc else TextFosc
                    )
                ) {
                    Text(
                        text = nom,
                        fontSize = mida(15),
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
