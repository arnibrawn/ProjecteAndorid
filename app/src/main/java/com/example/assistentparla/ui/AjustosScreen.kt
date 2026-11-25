package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.assistentparla.data.DadesLocals
import com.example.assistentparla.ui.theme.Blanc
import com.example.assistentparla.ui.theme.Principal
import com.example.assistentparla.ui.theme.TextFosc
import com.example.assistentparla.ui.theme.Vermell

// Ajustos per adaptar l'aplicació a l'usuària (els pot canviar el logopeda o la família)
@Composable
fun AjustosScreen(onEnrere: () -> Unit) {
    val veu = rememberVeu()
    // Quina acció s'ha de confirmar: "" (cap), "historial" o "progres"
    var confirmar by remember { mutableStateOf("") }

    PantallaBase {
        BarraSuperior(onEnrere = onEnrere)
        Titol("Ajustos")

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Mida del text
            TitolApartat("Mida del text")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val noms = listOf("Normal", "Gran", "Molt gran")
                noms.forEachIndexed { i, nom ->
                    BotoTria(
                        text = nom,
                        triat = DadesLocals.midaText == i,
                        onClick = { DadesLocals.canviaMidaText(i) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Velocitat de la veu
            TitolApartat("Velocitat de la veu")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BotoTria(
                    text = "Normal",
                    triat = !DadesLocals.veuLenta,
                    onClick = { DadesLocals.canviaVeuLenta(false) },
                    modifier = Modifier.weight(1f)
                )
                BotoTria(
                    text = "Lenta",
                    triat = DadesLocals.veuLenta,
                    onClick = { DadesLocals.canviaVeuLenta(true) },
                    modifier = Modifier.weight(1f)
                )
            }
            BotoSecundari(
                text = "Provar la veu",
                onClick = { veu.parla("Hola, aquesta és la meva veu.") },
                modifier = Modifier.fillMaxWidth()
            )
            ErrorVeu(veu)

            // Esborrar dades
            TitolApartat("Dades")
            BotoGran(
                text = "Esborrar l'historial",
                onClick = { confirmar = "historial" },
                modifier = Modifier.fillMaxWidth(),
                colorFons = Vermell,
                midaText = 18
            )
            BotoGran(
                text = "Esborrar el progrés de l'entrenament",
                onClick = { confirmar = "progres" },
                modifier = Modifier.fillMaxWidth(),
                colorFons = Vermell,
                midaText = 18
            )
        }
    }

    // Preguntem abans d'esborrar perquè no es pot desfer
    if (confirmar != "") {
        AlertDialog(
            onDismissRequest = { confirmar = "" },
            title = {
                Text(if (confirmar == "historial") "Esborrar l'historial?" else "Esborrar el progrés?")
            },
            text = { Text("Això no es pot desfer.") },
            confirmButton = {
                TextButton(onClick = {
                    if (confirmar == "historial") {
                        DadesLocals.esborraHistorial()
                    } else {
                        DadesLocals.esborraProgres()
                    }
                    confirmar = ""
                }) {
                    Text("Esborrar")
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmar = "" }) {
                    Text("Cancel·lar")
                }
            }
        )
    }
}

@Composable
fun TitolApartat(text: String) {
    Text(text = text, fontSize = mida(20), fontWeight = FontWeight.Bold, color = TextFosc)
}

// Botó per triar una opció d'un grup: el triat surt de color
@Composable
fun BotoTria(text: String, triat: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    BotoGran(
        text = text,
        onClick = onClick,
        modifier = modifier,
        colorFons = if (triat) Principal else Blanc,
        colorText = if (triat) Blanc else TextFosc,
        midaText = 18
    )
}
