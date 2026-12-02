package com.example.assistentparla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.demanaFrase
import com.example.assistentparla.ui.theme.BlauFosc
import com.example.assistentparla.ui.theme.GrisClar
import com.example.assistentparla.ui.theme.GrisFosc
import com.example.assistentparla.ui.theme.VerdFosc
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

// Pantalla on la IA fa la frase
@Composable
fun MissatgeScreen(
    paraules: List<String>,
    onParla: (String) -> Unit,
    onEnrere: () -> Unit,
    onNou: () -> Unit
) {
    var esPregunta by remember { mutableStateOf(false) }
    var frase by remember { mutableStateOf("") }
    var carregant by remember { mutableStateOf(true) }
    // Serveix per demanar una altra frase
    var intent by remember { mutableStateOf(0) }

    // Demanem la frase en un altre fil perquè no es bloquegi la pantalla
    LaunchedEffect(esPregunta, intent) {
        carregant = true
        frase = try {
            withContext(Dispatchers.IO) { demanaFrase(paraules, esPregunta) }
        } catch (e: Exception) {
            // Si falla ho mostrem
            "No s'ha pogut fer la frase (${e.message}). Prem «Una altra»."
        }
        carregant = false
    }

    Pantalla {
        BarraSuperior(onEnrere, onNou)
        Text(paraules.joinToString(" › "), fontSize = 18.sp, color = GrisFosc)

        // El botó triat surt en blau
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            BotoGran(
                "Afirmació", { esPregunta = false }, Modifier.weight(1f),
                if (!esPregunta) BlauFosc else GrisClar, if (!esPregunta) Color.White else Color.Black
            )
            BotoGran(
                "Pregunta", { esPregunta = true }, Modifier.weight(1f),
                if (esPregunta) BlauFosc else GrisClar, if (esPregunta) Color.White else Color.Black
            )
        }

        // Mentre carrega mostrem les paraules
        Targeta(if (carregant) paraules.joinToString(" · ") + "..." else frase, 34.sp, Modifier.weight(1f))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            BotoGran("Una altra", { intent++ }, Modifier.weight(1f), GrisFosc)
            BotoGran("Escoltar", { if (!carregant) onParla(frase) }, Modifier.weight(1f), VerdFosc)
        }
    }
}
