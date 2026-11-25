package com.example.assistentparla.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.assistentparla.ui.theme.Blanc
import com.example.assistentparla.ui.theme.TextFosc
import com.example.assistentparla.ui.theme.Verd

// Pantalla per ensenyar la frase a l'altra persona: fons fosc i lletra molt gran.
// Si parlaSola és true, la frase es llegeix en veu alta en obrir-se (respostes ràpides).
@Composable
fun GranScreen(
    text: String,
    parlaSola: Boolean,
    onTancar: () -> Unit
) {
    val veu = rememberVeu()

    // Quan la veu està preparada, si cal, llegim la frase
    LaunchedEffect(veu.preparada) {
        if (veu.preparada && parlaSola) {
            veu.parla(text)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TextFosc)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            // Si la frase és molt llarga es pot desplaçar
            Text(
                text = text,
                modifier = Modifier.verticalScroll(rememberScrollState()),
                fontSize = mida(56),
                lineHeight = mida(66),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Blanc
            )
        }

        ErrorVeu(veu)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BotoGran(
                text = "Escoltar",
                onClick = { veu.parla(text) },
                modifier = Modifier.weight(1f),
                colorFons = Verd,
                enabled = veu.preparada
            )
            BotoGran(
                text = "Tancar",
                onClick = onTancar,
                modifier = Modifier.weight(1f),
                colorFons = Blanc,
                colorText = TextFosc
            )
        }
    }
}
