package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.assistentparla.data.DadesLocals
import com.example.assistentparla.data.construeixFrase
import com.example.assistentparla.data.situacions
import com.example.assistentparla.data.trobaCami
import com.example.assistentparla.data.trobaOpcio
import com.example.assistentparla.ui.theme.Blanc
import com.example.assistentparla.ui.theme.Principal
import com.example.assistentparla.ui.theme.TextFosc
import com.example.assistentparla.ui.theme.Verd
import com.example.assistentparla.ui.theme.Vermell
import com.example.assistentparla.ui.theme.colorCategoria

// Pantalla final: mostra la frase, deixa triar afirmació o pregunta,
// la pot llegir en veu alta, mostrar en gran o guardar a favorits.
// Si situacio és més gran o igual que 0, estem a l'entrenament.
@Composable
fun MissatgeScreen(
    ruta: String,
    quantitat: String,
    situacio: Int,
    onEnrere: () -> Unit,
    onNou: () -> Unit,
    onTornaPas: (Int) -> Unit,
    onMostrarGran: (String) -> Unit,
    onReintentar: () -> Unit,
    onSeguent: (() -> Unit)?
) {
    val opcio = trobaOpcio(ruta)
    val cami = trobaCami(ruta)
    val situacioActual = situacions.getOrNull(situacio)
    val correcte = situacioActual != null && situacioActual.ruta == ruta
    val veu = rememberVeu()

    // Si venim de "Preguntar" ja comencem amb la pregunta
    var esPregunta by rememberSaveable { mutableStateOf(ruta.startsWith("preguntar")) }

    val frase = if (opcio == null) "" else construeixFrase(opcio, esPregunta, quantitat)
    val color = if (cami.isEmpty()) Blanc else colorCategoria(cami.first().id)

    // Si ha encertat la situació, la guardem com a feta
    LaunchedEffect(correcte) {
        if (correcte) {
            DadesLocals.marcaFeta(situacio)
        }
    }

    PantallaBase {
        BarraSuperior(
            onEnrere = onEnrere,
            textDreta = if (situacioActual != null) "Sortir" else "Inici",
            onDreta = onNou
        )

        // Resultat de l'entrenament
        if (situacioActual != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = if (correcte) Verd else Vermell)
            ) {
                Text(
                    text = if (correcte) "Molt bé! Aquest és el missatge." else "Aquest no és el missatge. Torna-ho a provar.",
                    modifier = Modifier.padding(16.dp),
                    fontSize = mida(20),
                    fontWeight = FontWeight.Bold,
                    color = Blanc
                )
            }
        }

        // Si hem passat per la pantalla del número, cal tirar una pantalla més enrere
        val extra = if (quantitat != "") 1 else 0
        CamiSeleccionat(cami) { i -> onTornaPas(cami.size - i + extra) }

        // Triar si és afirmació o pregunta
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BotoGran(
                text = "Afirmació",
                onClick = { esPregunta = false },
                modifier = Modifier.weight(1f),
                colorFons = if (!esPregunta) Principal else Blanc,
                colorText = if (!esPregunta) Blanc else TextFosc,
                midaText = 20
            )
            BotoGran(
                text = "Pregunta",
                onClick = { esPregunta = true },
                modifier = Modifier.weight(1f),
                colorFons = if (esPregunta) Principal else Blanc,
                colorText = if (esPregunta) Blanc else TextFosc,
                midaText = 20
            )
        }

        // La frase en gran, amb el color de la categoria
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = color)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = frase,
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    fontSize = mida(32),
                    lineHeight = mida(40),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = TextFosc
                )
            }
        }

        ErrorVeu(veu)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BotoGran(
                text = "Escoltar",
                onClick = {
                    veu.parla(frase)
                    if (situacioActual == null) {
                        DadesLocals.afegeixHistorial(frase)
                    }
                },
                modifier = Modifier.weight(1f),
                colorFons = Verd,
                enabled = veu.preparada
            )
            BotoGran(
                text = "Mostrar",
                onClick = {
                    if (situacioActual == null) {
                        DadesLocals.afegeixHistorial(frase)
                    }
                    onMostrarGran(frase)
                },
                modifier = Modifier.weight(1f)
            )
        }

        if (situacioActual == null) {
            // Guardar o treure dels favorits
            val esFavorit = DadesLocals.esFavorit(frase)
            BotoSecundari(
                text = if (esFavorit) "Treure de favorits" else "Guardar a favorits",
                onClick = { DadesLocals.canviaFavorit(frase) },
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            // Botons de l'entrenament
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BotoSecundari(
                    text = "Tornar a provar",
                    onClick = onReintentar,
                    modifier = Modifier.weight(1f)
                )
                if (correcte) {
                    BotoGran(
                        text = if (onSeguent != null) "Següent" else "Acabar",
                        onClick = onSeguent ?: onNou,
                        modifier = Modifier.weight(1f),
                        midaText = 20
                    )
                }
            }
        }
    }
}
