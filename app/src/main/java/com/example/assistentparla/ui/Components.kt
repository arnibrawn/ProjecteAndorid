package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.ui.theme.Ambre
import com.example.assistentparla.ui.theme.BlauFosc
import com.example.assistentparla.ui.theme.GrisFosc
import com.example.assistentparla.ui.theme.GrocClar

// Pantalla base: totes les pantalles tenen el mateix marge i la mateixa estructura
@Composable
fun PantallaBase(content: @Composable ColumnScope.() -> Unit) {
    Scaffold(containerColor = Color.White) { espai ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(espai)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

// Botó gran que fem servir a tota l'aplicació
@Composable
fun BotoGran(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colorFons: Color = BlauFosc,
    colorText: Color = Color.White,
    midaText: TextUnit = 24.sp,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = 72.dp),
        enabled = enabled,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorFons,
            contentColor = colorText
        )
    ) {
        Text(
            text = text,
            fontSize = midaText,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

// Fila de dalt: botó per tornar enrere (a l'esquerra) i un altre a la dreta.
// Si no hi ha botó es deixa el buit perquè els altres no es moguin.
@Composable
fun BarraSuperior(
    onEnrere: (() -> Unit)?,
    textDreta: String? = null,
    onDreta: () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (onEnrere != null) {
            BotoGran("Enrere", onEnrere, Modifier.weight(1f), GrisFosc, midaText = 20.sp)
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }

        if (textDreta != null) {
            BotoGran(textDreta, onDreta, Modifier.weight(1f), GrisFosc, midaText = 20.sp)
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

// Quadre groc que mostra la situació quan estem entrenant
@Composable
fun BannerSituacio(text: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = GrocClar)
    ) {
        Text(
            text = "Situació: $text",
            modifier = Modifier.padding(16.dp),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}

// Botó "Cap d'aquestes", sempre amb el mateix color i lloc
@Composable
fun BotoCap(onClick: () -> Unit) {
    BotoGran(
        text = "Cap d'aquestes",
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colorFons = Ambre,
        colorText = Color.Black
    )
}

// Mostra fins a 6 opcions en 3 files de 2 botons.
// Els botons ocupen tot l'espai perquè siguin fàcils de prémer.
@Composable
fun GraellaOpcions(
    opcions: List<Opcio>,
    onOpcio: (Opcio) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        for (fila in 0 until 3) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (columna in 0 until 2) {
                    val opcio = opcions.getOrNull(fila * 2 + columna)
                    if (opcio != null) {
                        BotoGran(
                            text = opcio.text,
                            onClick = { onOpcio(opcio) },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            midaText = 22.sp
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
