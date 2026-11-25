package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.ui.theme.GrisClar
import com.example.assistentparla.ui.theme.VerdFosc
import com.example.assistentparla.ui.theme.VermellFosc

// Pantalla de les respostes ràpides (Sí, No, No ho sé)
@Composable
fun RespostaScreen(
    text: String,
    onEnrere: () -> Unit
) {
    val veu = rememberVeu()

    PantallaBase {
        BarraSuperior(onEnrere = onEnrere)

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = CardDefaults.cardColors(containerColor = GrisClar)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = text,
                    fontSize = 64.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = Color.Black
                )
            }
        }

        if (veu.error != "") {
            Text(text = veu.error, fontSize = 16.sp, color = VermellFosc)
        }

        BotoGran(
            text = "Escoltar",
            onClick = { veu.parla(text) },
            modifier = Modifier.fillMaxWidth(),
            colorFons = VerdFosc,
            enabled = veu.preparada
        )
    }
}
