package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.arrel
import com.example.assistentparla.data.opcionsDePagina
import com.example.assistentparla.data.respostesRapides
import com.example.assistentparla.data.totalPagines
import com.example.assistentparla.ui.theme.TextSuau
import com.example.assistentparla.ui.theme.Verd
import com.example.assistentparla.ui.theme.Vermell
import com.example.assistentparla.ui.theme.colorCategoria

@Composable
fun HomeScreen(
    onOpcio: (Opcio) -> Unit,
    onResposta: (String) -> Unit,
    onAjustos: () -> Unit
) {
    // Pantalla de "Cap d'aquestes" en la que estem (0 és la primera)
    var pagina by rememberSaveable { mutableStateOf(0) }
    val total = totalPagines(arrel)

    PantallaBase {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Titol("Què vols dir?")
                Subtitol("Tria una opció")
            }
            BotoSecundari("Ajustos", onAjustos)
        }

        // Cada categoria té el seu color, i es manté a les pantalles de dins
        GraellaOpcions(
            opcions = opcionsDePagina(arrel, pagina),
            colorDe = { opcio -> colorCategoria(opcio.id) },
            onOpcio = onOpcio,
            modifier = Modifier.weight(1f)
        )

        BotoCap(pagina, total) { pagina = (pagina + 1) % total }

        // Respostes ràpides: Sí, No i No ho sé
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val colors = listOf(Verd, Vermell, TextSuau)
            respostesRapides.forEachIndexed { i, resposta ->
                BotoGran(
                    text = resposta.text,
                    onClick = { onResposta(resposta.text) },
                    modifier = Modifier.weight(1f),
                    colorFons = colors[i]
                )
            }
        }
    }
}
