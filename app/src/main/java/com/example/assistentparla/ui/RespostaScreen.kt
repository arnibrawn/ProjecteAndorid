package com.example.assistentparla.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.example.assistentparla.ui.theme.GrisFosc
import com.example.assistentparla.ui.theme.VerdFosc

// Mostra Sí, No o No ho sé en gran
@Composable
fun RespostaScreen(text: String, onParla: (String) -> Unit, onEnrere: () -> Unit) {
    Pantalla {
        BotoGran("Enrere", onEnrere, Modifier.fillMaxWidth(), GrisFosc, midaText = 20.sp)
        Targeta(text, 64.sp, Modifier.weight(1f))
        BotoGran("Escoltar", { onParla(text) }, Modifier.fillMaxWidth(), VerdFosc)
    }
}
