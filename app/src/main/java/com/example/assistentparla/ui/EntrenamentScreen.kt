package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.situacions

// Llista de situacions per practicar. Van de més fàcils a més difícils.
@Composable
fun EntrenamentScreen(
    onSituacio: (Int) -> Unit,
    onEnrere: () -> Unit
) {
    PantallaBase {
        BarraSuperior(onEnrere = onEnrere)

        Text(
            text = "Entrenament",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Text(
            text = "Tria una situació i busca el missatge.",
            fontSize = 20.sp,
            color = Color.Black
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            situacions.forEachIndexed { i, situacio ->
                BotoGran(
                    text = "${i + 1}. ${situacio.text}",
                    onClick = { onSituacio(i) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    midaText = 22.sp
                )
            }
        }
    }
}
