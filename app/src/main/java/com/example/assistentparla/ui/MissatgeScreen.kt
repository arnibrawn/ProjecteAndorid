package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.construeixFrase
import com.example.assistentparla.data.situacions
import com.example.assistentparla.data.trobaCami
import com.example.assistentparla.data.trobaOpcio
import com.example.assistentparla.ui.theme.BlauFosc
import com.example.assistentparla.ui.theme.GrisClar
import com.example.assistentparla.ui.theme.GrisFosc
import com.example.assistentparla.ui.theme.VerdFosc
import com.example.assistentparla.ui.theme.VermellFosc

// Pantalla final: mostra la frase, deixa triar afirmació o pregunta i la pot llegir en veu alta.
// Si situacio és més gran o igual que 0, estem a l'entrenament i es diu si ha anat bé.
@Composable
fun MissatgeScreen(
    ruta: String,
    quantitat: String,
    situacio: Int,
    onEnrere: () -> Unit,
    onNou: () -> Unit,
    onReintentar: () -> Unit,
    onSeguent: (() -> Unit)?
) {
    val opcio = trobaOpcio(ruta)
    val cami = trobaCami(ruta)
    val situacioActual = situacions.getOrNull(situacio)
    val veu = rememberVeu()

    // Si venim de "Preguntar" ja comencem amb la pregunta
    var esPregunta by rememberSaveable { mutableStateOf(ruta.startsWith("preguntar")) }

    val frase = if (opcio == null) "" else construeixFrase(opcio, esPregunta, quantitat)

    PantallaBase {
        BarraSuperior(
            onEnrere = onEnrere,
            textDreta = if (situacioActual != null) "Sortir" else "Nou missatge",
            onDreta = onNou
        )

        // Resultat de l'entrenament
        if (situacioActual != null) {
            val correcte = situacioActual.ruta == ruta
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (correcte) VerdFosc else VermellFosc
                )
            ) {
                Text(
                    text = if (correcte) "Molt bé! Aquest és el missatge." else "Aquest no és el missatge. Torna-ho a provar.",
                    modifier = Modifier.padding(16.dp),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        // Camí que s'ha seguit
        Text(
            text = cami.joinToString(" › ") { it.text },
            fontSize = 18.sp,
            color = GrisFosc
        )

        // Triar si és afirmació o pregunta
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BotoGran(
                text = "Afirmació",
                onClick = { esPregunta = false },
                modifier = Modifier.weight(1f),
                colorFons = if (!esPregunta) BlauFosc else GrisClar,
                colorText = if (!esPregunta) Color.White else Color.Black,
                midaText = 22.sp
            )
            BotoGran(
                text = "Pregunta",
                onClick = { esPregunta = true },
                modifier = Modifier.weight(1f),
                colorFons = if (esPregunta) BlauFosc else GrisClar,
                colorText = if (esPregunta) Color.White else Color.Black,
                midaText = 22.sp
            )
        }

        // La frase en gran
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
                    text = frase,
                    fontSize = 34.sp,
                    lineHeight = 42.sp,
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
            onClick = { veu.parla(frase) },
            modifier = Modifier.fillMaxWidth(),
            colorFons = VerdFosc,
            enabled = veu.preparada
        )

        // Botons de l'entrenament
        if (situacioActual != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BotoGran(
                    text = "Tornar a provar",
                    onClick = onReintentar,
                    modifier = Modifier.weight(1f),
                    colorFons = GrisFosc,
                    midaText = 20.sp
                )
                if (situacioActual.ruta == ruta) {
                    BotoGran(
                        text = if (onSeguent != null) "Següent situació" else "Acabar",
                        onClick = onSeguent ?: onNou,
                        modifier = Modifier.weight(1f),
                        colorFons = BlauFosc,
                        midaText = 20.sp
                    )
                }
            }
        }
    }
}
