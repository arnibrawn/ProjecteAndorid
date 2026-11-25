package com.example.assistentparla.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.arrel
import com.example.assistentparla.data.opcionsDePagina
import com.example.assistentparla.data.situacions
import com.example.assistentparla.data.totalPagines
import com.example.assistentparla.data.trobaCami
import com.example.assistentparla.ui.theme.colorCategoria

// Pantalla que serveix per a totes les categories i subcategories.
// La ruta diu on som. Amb la ruta "inici" es mostren les opcions principals
// (s'utilitza a l'entrenament).
// onTornaPas rep quantes pantalles s'han de tirar enrere.
@Composable
fun OpcionsScreen(
    ruta: String,
    situacio: Int,
    onOpcio: (Opcio) -> Unit,
    onEnrere: () -> Unit,
    onNou: () -> Unit,
    onTornaPas: (Int) -> Unit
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
            textDreta = if (situacioActual != null) "Sortir" else "Inici",
            onDreta = onNou
        )

        if (situacioActual != null) {
            BannerSituacio(situacioActual)
        }

        // Tocant un pas del camí es torna a la pantalla on es va triar
        CamiSeleccionat(cami) { i -> onTornaPas(cami.size - i) }

        Titol(if (cami.isEmpty()) "Què vols dir?" else cami.last().text)

        // Dins d'una categoria tots els botons tenen el color de la categoria.
        // A les opcions principals cada botó té el seu.
        GraellaOpcions(
            opcions = opcionsDePagina(opcions, pagina),
            colorDe = { opcio ->
                if (cami.isEmpty()) colorCategoria(opcio.id) else colorCategoria(cami.first().id)
            },
            onOpcio = onOpcio,
            modifier = Modifier.weight(1f)
        )

        BotoCap(pagina, total) { pagina = (pagina + 1) % total }
    }
}
