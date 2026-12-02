package com.example.assistentparla.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.ui.theme.BlauFosc
import com.example.assistentparla.ui.theme.GrisClar
import com.example.assistentparla.ui.theme.GrisFosc

// Estructura comuna de totes les pantalles
@Composable
fun Pantalla(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .systemBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        content = content
    )
}

// Botó gran de l'app
@Composable
fun BotoGran(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colorFons: Color = BlauFosc,
    colorText: Color = Color.White,
    midaText: TextUnit = 22.sp
) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = 72.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = colorFons, contentColor = colorText)
    ) {
        Text(text = text, fontSize = midaText, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
    }
}

// Botons Enrere i Nou missatge
@Composable
fun BarraSuperior(onEnrere: () -> Unit, onNou: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        BotoGran("Enrere", onEnrere, Modifier.weight(1f), GrisFosc, midaText = 20.sp)
        BotoGran("Nou missatge", onNou, Modifier.weight(1f), GrisFosc, midaText = 20.sp)
    }
}

// Títol de la pantalla
@Composable
fun Titol(text: String) {
    Text(text = text, fontSize = 26.sp, fontWeight = FontWeight.Bold)
}

// Quadre gris amb text gran
@Composable
fun Targeta(text: String, midaText: TextUnit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = GrisClar)
    ) {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
            Text(
                text = text,
                fontSize = midaText,
                lineHeight = midaText * 1.2f,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

// Graella de 6 botons, 3 files de 2
@Composable
fun Graella(opcions: List<Opcio>, onOpcio: (Opcio) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        for (fila in 0 until 3) {
            Row(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (columna in 0 until 2) {
                    val opcio = opcions.getOrNull(fila * 2 + columna)
                    if (opcio != null) {
                        BotoGran(opcio.text, { onOpcio(opcio) }, Modifier.weight(1f).fillMaxHeight())
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
