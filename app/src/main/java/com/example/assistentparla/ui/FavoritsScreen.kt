package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.assistentparla.data.DadesLocals

// Frases que l'usuària ha guardat per fer-les servir ràpidament
@Composable
fun FavoritsScreen(onMostrar: (String) -> Unit) {
    val veu = rememberVeu()

    PantallaBase {
        Titol("Favorits")
        Subtitol("Les frases que fas servir més")
        ErrorVeu(veu)

        if (DadesLocals.favorits.isEmpty()) {
            MissatgeBuit(
                text = "Encara no has guardat cap frase.\nQuan tinguis un missatge, prem «Guardar a favorits».",
                modifier = Modifier.weight(1f)
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Fem una còpia perquè la llista pot canviar mentre es dibuixa
                items(DadesLocals.favorits.toList()) { frase ->
                    TargetaFrase(
                        frase = frase,
                        textBoto = "Treure",
                        onMostrar = { onMostrar(frase) },
                        onEscoltar = { veu.parla(frase) },
                        onBoto = { DadesLocals.canviaFavorit(frase) },
                        veuPreparada = veu.preparada
                    )
                }
            }
        }
    }
}
