package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.arrel
import com.example.assistentparla.data.opcionsDePagina
import com.example.assistentparla.data.respostesRapides
import com.example.assistentparla.data.totalPagines
import com.example.assistentparla.ui.theme.GrisFosc
import com.example.assistentparla.ui.theme.VerdFosc
import com.example.assistentparla.ui.theme.VermellFosc

@Composable
fun HomeScreen(
    onOpcio: (Opcio) -> Unit,
    onResposta: (Opcio) -> Unit,
    onEntrenament: () -> Unit
) {
    // Pantalla en la que estem (0 és la primera)
    var pagina by rememberSaveable { mutableStateOf(0) }
    val total = totalPagines(arrel)

    PantallaBase {
        BarraSuperior(onEnrere = null, textDreta = "Entrenament", onDreta = onEntrenament)

        Text(
            text = "Què vols dir?",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        GraellaOpcions(
            opcions = opcionsDePagina(arrel, pagina),
            onOpcio = onOpcio,
            modifier = Modifier.weight(1f)
        )

        // Quan hi ha més opcions, "Cap d'aquestes" canvia a la pantalla següent
        if (total > 1) {
            Text(
                text = "Pantalla ${pagina + 1} de $total",
                fontSize = 16.sp,
                color = GrisFosc
            )
            BotoCap(onClick = { pagina = (pagina + 1) % total })
        }

        // Respostes ràpides: Sí, No i No ho sé
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val colors = listOf(VerdFosc, VermellFosc, GrisFosc)
            respostesRapides.forEachIndexed { i, resposta ->
                BotoGran(
                    text = resposta.text,
                    onClick = { onResposta(resposta) },
                    modifier = Modifier.weight(1f),
                    colorFons = colors[i],
                    midaText = 22.sp
                )
            }
        }
    }
}
