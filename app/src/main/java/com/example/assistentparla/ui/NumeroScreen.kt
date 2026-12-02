package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.ui.theme.VerdFosc
import com.example.assistentparla.ui.theme.VermellFosc

// Teclat per escriure un preu
@Composable
fun NumeroScreen(onFet: (String) -> Unit, onEnrere: () -> Unit, onNou: () -> Unit) {
    var numero by remember { mutableStateOf("") }

    // Tecles del teclat
    val files = listOf(
        listOf("1", "2", "3"),
        listOf("4", "5", "6"),
        listOf("7", "8", "9"),
        listOf("Esborra", "0", "Fet")
    )

    Pantalla {
        BarraSuperior(onEnrere, onNou)
        Titol("Quants euros?")
        Targeta(if (numero == "") "0" else numero, 48.sp, Modifier.height(96.dp))

        for (fila in files) {
            Row(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (tecla in fila) {
                    val mida = Modifier.weight(1f).fillMaxHeight()
                    when (tecla) {
                        "Esborra" -> BotoGran(tecla, { numero = numero.dropLast(1) }, mida, VermellFosc, midaText = 18.sp)
                        "Fet" -> BotoGran(tecla, { if (numero != "") onFet(numero) }, mida, VerdFosc)
                        // Màxim 6 xifres
                        else -> BotoGran(tecla, { if (numero.length < 6) numero += tecla }, mida, midaText = 30.sp)
                    }
                }
            }
        }
    }
}
