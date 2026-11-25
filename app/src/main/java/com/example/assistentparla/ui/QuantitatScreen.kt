package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.situacions
import com.example.assistentparla.ui.theme.GrisClar
import com.example.assistentparla.ui.theme.VerdFosc
import com.example.assistentparla.ui.theme.VermellFosc

// Màxim de xifres que es poden escriure
const val MAX_XIFRES = 6

// Pantalla per escriure un número (per exemple el preu d'un lloguer)
@Composable
fun QuantitatScreen(
    situacio: Int,
    onFet: (String) -> Unit,
    onEnrere: () -> Unit,
    onNou: () -> Unit
) {
    var quantitat by rememberSaveable { mutableStateOf("") }
    val situacioActual = situacions.getOrNull(situacio)

    PantallaBase {
        BarraSuperior(
            onEnrere = onEnrere,
            textDreta = if (situacioActual != null) "Sortir" else "Nou missatge",
            onDreta = onNou
        )

        if (situacioActual != null) {
            BannerSituacio(situacioActual.text)
        }

        Text(
            text = "Quants euros?",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        // Número que s'ha escrit fins ara
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = GrisClar)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (quantitat == "") "0" else quantitat,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
        }

        // Teclat amb els números del 1 al 9
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            for (fila in 0 until 3) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    for (columna in 0 until 3) {
                        val xifra = (fila * 3 + columna + 1).toString()
                        BotoGran(
                            text = xifra,
                            onClick = {
                                if (quantitat.length < MAX_XIFRES) {
                                    quantitat += xifra
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            midaText = 32.sp
                        )
                    }
                }
            }

            // Última fila: esborrar, el 0 i acabar
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BotoGran(
                    text = "Esborra",
                    onClick = { quantitat = quantitat.dropLast(1) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    colorFons = VermellFosc,
                    midaText = 20.sp
                )
                BotoGran(
                    text = "0",
                    onClick = {
                        // No deixem començar amb un 0
                        if (quantitat != "" && quantitat.length < MAX_XIFRES) {
                            quantitat += "0"
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    midaText = 32.sp
                )
                BotoGran(
                    text = "Fet",
                    onClick = { onFet(quantitat) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    colorFons = VerdFosc,
                    midaText = 24.sp,
                    enabled = quantitat != ""
                )
            }
        }
    }
}
