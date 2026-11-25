package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.assistentparla.ui.theme.Blanc
import com.example.assistentparla.ui.theme.TextFosc
import com.example.assistentparla.ui.theme.Verd

// Targeta d'una frase guardada (favorits i historial).
// Tocant la targeta es mostra en gran. A sota hi ha "Escoltar" i un altre botó.
@Composable
fun TargetaFrase(
    frase: String,
    textBoto: String,
    onMostrar: () -> Unit,
    onEscoltar: () -> Unit,
    onBoto: () -> Unit,
    veuPreparada: Boolean
) {
    Card(
        onClick = onMostrar,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Blanc)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = frase,
                fontSize = mida(22),
                fontWeight = FontWeight.Bold,
                color = TextFosc
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BotoGran(
                    text = "Escoltar",
                    onClick = onEscoltar,
                    modifier = Modifier.weight(1f),
                    colorFons = Verd,
                    midaText = 18,
                    enabled = veuPreparada
                )
                BotoSecundari(
                    text = textBoto,
                    onClick = onBoto,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
