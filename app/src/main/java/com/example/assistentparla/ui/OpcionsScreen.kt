package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.opcionsInici
import com.example.assistentparla.ui.theme.Ambre
import com.example.assistentparla.ui.theme.GrisFosc
import com.example.assistentparla.ui.theme.VerdFosc
import com.example.assistentparla.ui.theme.VermellFosc

// Pantalla d'opcions (si cami és buit és l'inici)
@Composable
fun OpcionsScreen(
    cami: List<Opcio>,
    onOpcio: (Opcio) -> Unit,
    onEnrere: () -> Unit,
    onNou: () -> Unit,
    onResposta: (String) -> Unit
) {
    val esInici = cami.isEmpty()
    val opcions = if (esInici) opcionsInici else cami.last().fills

    // Separem les opcions de 6 en 6
    val pagines = opcions.chunked(6)
    // Pàgina actual de Cap d'aquestes
    var pagina by remember(cami) { mutableStateOf(0) }

    Pantalla {
        if (esInici) {
            Titol("Què vols dir?")
        } else {
            BarraSuperior(onEnrere, onNou)
            Titol(cami.joinToString(" › ") { it.text })
        }

        Graella(pagines[pagina], onOpcio, Modifier.weight(1f))

        // Només si hi ha més de 6 opcions
        if (pagines.size > 1) {
            Text("Pantalla ${pagina + 1} de ${pagines.size}", fontSize = 16.sp, color = GrisFosc)
            BotoGran(
                text = "Cap d'aquestes",
                onClick = { pagina = (pagina + 1) % pagines.size },
                modifier = Modifier.fillMaxWidth(),
                colorFons = Ambre,
                colorText = Color.Black
            )
        }

        // Respostes ràpides a l'inici
        if (esInici) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                BotoGran("Sí", { onResposta("Sí") }, Modifier.weight(1f), VerdFosc)
                BotoGran("No", { onResposta("No") }, Modifier.weight(1f), VermellFosc)
                BotoGran("No ho sé", { onResposta("No ho sé") }, Modifier.weight(1f), GrisFosc, midaText = 18.sp)
            }
        }
    }
}
