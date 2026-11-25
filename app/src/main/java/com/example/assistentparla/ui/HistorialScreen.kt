package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.assistentparla.data.DadesLocals

// Últimes frases que s'han dit o mostrat, de la més nova a la més antiga
@Composable
fun HistorialScreen(onMostrar: (String) -> Unit) {
    val veu = rememberVeu()
    var confirmar by remember { mutableStateOf(false) }

    PantallaBase {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Titol("Historial")
                Subtitol("Les últimes frases")
            }
            if (DadesLocals.historial.isNotEmpty()) {
                BotoSecundari("Esborrar", { confirmar = true })
            }
        }
        ErrorVeu(veu)

        if (DadesLocals.historial.isEmpty()) {
            MissatgeBuit(
                text = "Aquí sortiran les frases que escoltis o mostris.",
                modifier = Modifier.weight(1f)
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(DadesLocals.historial.toList()) { frase ->
                    TargetaFrase(
                        frase = frase,
                        textBoto = if (DadesLocals.esFavorit(frase)) "Treure" else "Guardar",
                        onMostrar = { onMostrar(frase) },
                        onEscoltar = { veu.parla(frase) },
                        onBoto = { DadesLocals.canviaFavorit(frase) },
                        veuPreparada = veu.preparada
                    )
                }
            }
        }
    }

    // Preguntem abans d'esborrar perquè no es pot desfer
    if (confirmar) {
        AlertDialog(
            onDismissRequest = { confirmar = false },
            title = { Text("Esborrar l'historial?") },
            text = { Text("Les frases guardades a favorits no s'esborren.") },
            confirmButton = {
                TextButton(onClick = {
                    DadesLocals.esborraHistorial()
                    confirmar = false
                }) {
                    Text("Esborrar")
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmar = false }) {
                    Text("Cancel·lar")
                }
            }
        )
    }
}
