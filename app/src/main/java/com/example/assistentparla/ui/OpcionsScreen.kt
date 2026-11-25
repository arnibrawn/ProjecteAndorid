package com.example.assistentparla.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.arrel
import com.example.assistentparla.data.opcionsDePagina
import com.example.assistentparla.data.situacions
import com.example.assistentparla.data.totalPagines
import com.example.assistentparla.data.trobaCami
import com.example.assistentparla.ui.theme.GrisFosc

// Pantalla que serveix per a totes les categories i subcategories.
// La ruta diu on som. Amb la ruta "inici" es mostren les opcions principals
// (s'utilitza a l'entrenament).
@Composable
fun OpcionsScreen(
    ruta: String,
    situacio: Int,
    onOpcio: (Opcio) -> Unit,
    onEnrere: () -> Unit,
    onNou: () -> Unit
) {
    val cami = trobaCami(ruta)
    val opcions = if (cami.isEmpty()) arrel else cami.last().fills
    val situacioActual = situacions.getOrNull(situacio)

    // Cada ruta té la seva pròpia pantalla de "Cap d'aquestes"
    var pagina by rememberSaveable(ruta) { mutableStateOf(0) }
    val total = totalPagines(opcions)

    PantallaBase {
        BarraSuperior(
            onEnrere = onEnrere,
            textDreta = if (situacioActual != null) "Sortir" else "Nou missatge",
            onDreta = onNou
        )

        if (situacioActual != null) {
            BannerSituacio(situacioActual.text)
        }

        // Camí que ha triat fins ara, per saber on és
        Text(
            text = if (cami.isEmpty()) "Què vols dir?" else cami.joinToString(" › ") { it.text },
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        GraellaOpcions(
            opcions = opcionsDePagina(opcions, pagina),
            onOpcio = onOpcio,
            modifier = Modifier.weight(1f)
        )

        if (total > 1) {
            Text(
                text = "Pantalla ${pagina + 1} de $total",
                fontSize = 16.sp,
                color = GrisFosc
            )
            BotoCap(onClick = { pagina = (pagina + 1) % total })
        }
    }
}
