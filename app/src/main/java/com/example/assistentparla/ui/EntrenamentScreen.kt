package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.assistentparla.data.DadesLocals
import com.example.assistentparla.data.situacions
import com.example.assistentparla.ui.theme.Blanc
import com.example.assistentparla.ui.theme.Principal
import com.example.assistentparla.ui.theme.TextFosc
import com.example.assistentparla.ui.theme.TextSuau
import com.example.assistentparla.ui.theme.Verd
import com.example.assistentparla.ui.theme.Vora

// Noms dels nivells
private val nomsNivells = listOf("Nivell 1 · Fàcil", "Nivell 2 · Mitjà", "Nivell 3 · Difícil")

// Llista de situacions per practicar, agrupades per nivell.
// Les que ja s'han fet bé surten marcades.
@Composable
fun EntrenamentScreen(onSituacio: (Int) -> Unit) {
    val fetes = DadesLocals.situacionsFetes.size
    val total = situacions.size

    PantallaBase {
        Titol("Entrenament")
        Subtitol("Llegeix la situació i busca el missatge")

        // Progrés
        Text(
            text = "Has fet $fetes de $total",
            fontSize = mida(18),
            fontWeight = FontWeight.Bold,
            color = TextFosc
        )
        LinearProgressIndicator(
            progress = { fetes.toFloat() / total },
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(RoundedCornerShape(6.dp)),
            color = Verd,
            trackColor = Vora
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            for (nivell in 1..3) {
                item {
                    Text(
                        text = nomsNivells[nivell - 1],
                        modifier = Modifier.padding(top = 8.dp),
                        fontSize = mida(20),
                        fontWeight = FontWeight.Bold,
                        color = Principal
                    )
                }
                // Guardem la posició de cada situació a la llista general
                situacions.forEachIndexed { numero, situacio ->
                    if (situacio.nivell == nivell) {
                        item {
                            TargetaSituacio(
                                text = situacio.text,
                                feta = DadesLocals.situacionsFetes.contains(numero),
                                onClick = { onSituacio(numero) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TargetaSituacio(text: String, feta: Boolean, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Blanc)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = text,
                modifier = Modifier.weight(1f),
                fontSize = mida(20),
                fontWeight = FontWeight.Bold,
                color = TextFosc
            )
            Text(
                text = if (feta) "Fet" else "Pendent",
                fontSize = mida(16),
                fontWeight = FontWeight.Bold,
                color = if (feta) Verd else TextSuau
            )
        }
    }
}
