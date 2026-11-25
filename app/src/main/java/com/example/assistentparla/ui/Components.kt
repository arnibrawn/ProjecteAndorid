package com.example.assistentparla.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.assistentparla.data.DadesLocals
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.Situacio
import com.example.assistentparla.data.primerPas
import com.example.assistentparla.ui.theme.Ambre
import com.example.assistentparla.ui.theme.Blanc
import com.example.assistentparla.ui.theme.Fons
import com.example.assistentparla.ui.theme.Principal
import com.example.assistentparla.ui.theme.TextFosc
import com.example.assistentparla.ui.theme.TextSuau
import com.example.assistentparla.ui.theme.Vermell
import com.example.assistentparla.ui.theme.Vora
import com.example.assistentparla.ui.theme.colorCategoria

// Mida d'un text tenint en compte l'ajust de mida (normal, gran o molt gran)
fun mida(base: Int): TextUnit {
    return (base * DadesLocals.escala()).sp
}

// Contenidor de totes les pantalles: mateix fons i mateix marge
@Composable
fun PantallaBase(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fons)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        content = content
    )
}

// Títol gran de cada pantalla
@Composable
fun Titol(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        fontSize = mida(30),
        fontWeight = FontWeight.Bold,
        color = TextFosc
    )
}

// Text petit d'explicació sota el títol
@Composable
fun Subtitol(text: String) {
    Text(text = text, fontSize = mida(18), color = TextSuau)
}

// Botó principal de color
@Composable
fun BotoGran(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colorFons: Color = Principal,
    colorText: Color = Blanc,
    midaText: Int = 22,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = 64.dp),
        enabled = enabled,
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorFons,
            contentColor = colorText
        )
    ) {
        Text(
            text = text,
            fontSize = mida(midaText),
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

// Botó blanc amb vora, per a accions secundàries (Enrere, Inici, Ajustos...)
@Composable
fun BotoSecundari(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    midaText: Int = 18
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = 56.dp),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(2.dp, Vora),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Blanc,
            contentColor = TextFosc
        )
    ) {
        Text(text = text, fontSize = mida(midaText), fontWeight = FontWeight.Bold)
    }
}

// Fila de dalt: "Enrere" a l'esquerra i un altre botó a la dreta.
// Sempre al mateix lloc a totes les pantalles.
@Composable
fun BarraSuperior(
    onEnrere: (() -> Unit)?,
    textDreta: String? = null,
    onDreta: () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onEnrere != null) {
            BotoSecundari("‹ Enrere", onEnrere)
        }
        Spacer(modifier = Modifier.weight(1f))
        if (textDreta != null) {
            BotoSecundari(textDreta, onDreta)
        }
    }
}

// Fila amb les opcions triades fins ara (per exemple: Menjar · Fora · Restaurant).
// Tocant-ne una es torna a aquell pas per canviar-la.
@Composable
fun CamiSeleccionat(
    cami: List<Opcio>,
    onPas: (Int) -> Unit
) {
    if (cami.isEmpty()) {
        return
    }
    val color = colorCategoria(cami.first().id)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        cami.forEachIndexed { i, opcio ->
            Card(
                onClick = { onPas(i) },
                shape = RoundedCornerShape(50),
                colors = CardDefaults.cardColors(containerColor = color)
            ) {
                Text(
                    text = opcio.text,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    fontSize = mida(18),
                    fontWeight = FontWeight.Bold,
                    color = TextFosc
                )
            }
            if (i < cami.size - 1) {
                Text(text = "›", fontSize = mida(22), color = TextSuau)
            }
        }
    }
}

// Botó d'una opció. Si l'opció té més opcions a dins, surt una fletxa a la cantonada.
@Composable
fun BotoOpcio(
    opcio: Opcio,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            Text(
                text = opcio.text,
                modifier = Modifier.align(Alignment.Center),
                fontSize = mida(22),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = TextFosc
            )
            if (!opcio.esFinal()) {
                Text(
                    text = "›",
                    modifier = Modifier.align(Alignment.BottomEnd),
                    fontSize = mida(28),
                    fontWeight = FontWeight.Bold,
                    color = TextSuau
                )
            }
        }
    }
}

// Mostra fins a 6 opcions en 3 files de 2.
// colorDe diu de quin color és cada botó.
@Composable
fun GraellaOpcions(
    opcions: List<Opcio>,
    colorDe: (Opcio) -> Color,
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
                        BotoOpcio(
                            opcio = opcio,
                            color = colorDe(opcio),
                            onClick = { onOpcio(opcio) },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

// Botó "Cap d'aquestes" amb uns puntets que diuen a quina pantalla som
@Composable
fun BotoCap(pagina: Int, total: Int, onClick: () -> Unit) {
    if (total <= 1) {
        return
    }
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        BotoGran(
            text = "Cap d'aquestes",
            onClick = onClick,
            modifier = Modifier.fillMaxWidth(),
            colorFons = Ambre,
            colorText = TextFosc
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (i in 0 until total) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(if (i == pagina) TextFosc else Vora)
                )
            }
        }
    }
}

// Quadre groc amb la situació de l'entrenament i un botó de pista
@Composable
fun BannerSituacio(situacio: Situacio) {
    var veurePista by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF4CC))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = situacio.text,
                    fontSize = mida(20),
                    fontWeight = FontWeight.Bold,
                    color = TextFosc
                )
                if (veurePista) {
                    Text(
                        text = "Comença per: ${primerPas(situacio.ruta)}",
                        fontSize = mida(18),
                        color = TextSuau
                    )
                }
            }
            if (!veurePista) {
                BotoSecundari("Pista", { veurePista = true })
            }
        }
    }
}

// Missatge quan una llista està buida
@Composable
fun MissatgeBuit(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = mida(20),
            color = TextSuau,
            textAlign = TextAlign.Center
        )
    }
}

// Error de la veu (per exemple si no hi ha veu en català)
@Composable
fun ErrorVeu(veu: Veu) {
    if (veu.error != "") {
        Text(text = veu.error, fontSize = mida(16), color = Vermell)
    }
}
