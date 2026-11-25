package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.assistentparla.data.situacions
import com.example.assistentparla.data.trobaCami
import com.example.assistentparla.ui.theme.Blanc
import com.example.assistentparla.ui.theme.TextFosc
import com.example.assistentparla.ui.theme.TextSuau
import com.example.assistentparla.ui.theme.Verd
import com.example.assistentparla.ui.theme.Vermell
import com.example.assistentparla.ui.theme.colorCategoria

// Màxim de xifres que es poden escriure
const val MAX_XIFRES = 6

// Pantalla per escriure un número (preu, habitacions, metres, hora...)
@Composable
fun QuantitatScreen(
    ruta: String,
    situacio: Int,
    onFet: (String) -> Unit,
    onEnrere: () -> Unit,
    onNou: () -> Unit,
    onTornaPas: (Int) -> Unit
) {
    var quantitat by rememberSaveable { mutableStateOf("") }
    val cami = trobaCami(ruta)
    val unitat = if (cami.isEmpty()) "" else cami.last().unitat
    val color = if (cami.isEmpty()) Blanc else colorCategoria(cami.first().id)
    val situacioActual = situacions.getOrNull(situacio)

    PantallaBase {
        BarraSuperior(
            onEnrere = onEnrere,
            textDreta = if (situacioActual != null) "Sortir" else "Inici",
            onDreta = onNou
        )

        if (situacioActual != null) {
            BannerSituacio(situacioActual)
        }

        CamiSeleccionat(cami) { i -> onTornaPas(cami.size - i) }

        Titol("Escriu el número")

        // Número que s'ha escrit fins ara, amb la unitat al costat
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Blanc)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = if (quantitat == "") "0" else quantitat,
                    fontSize = mida(48),
                    fontWeight = FontWeight.Bold,
                    color = TextFosc
                )
                Text(
                    text = "  $unitat",
                    fontSize = mida(22),
                    color = TextSuau
                )
            }
        }

        // Teclat: 1-9 i a baix Esborra, 0 i Fet
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            for (fila in 0 until 3) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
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
                            colorFons = color,
                            colorText = TextFosc,
                            midaText = 30
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                BotoGran(
                    text = "Esborra",
                    onClick = { quantitat = quantitat.dropLast(1) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    colorFons = Vermell,
                    midaText = 18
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
                    colorFons = color,
                    colorText = TextFosc,
                    midaText = 30
                )
                BotoGran(
                    text = "Fet",
                    onClick = { onFet(quantitat) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    colorFons = Verd,
                    enabled = quantitat != ""
                )
            }
        }
    }
}
