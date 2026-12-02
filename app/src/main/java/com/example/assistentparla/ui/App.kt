package com.example.assistentparla.ui

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.assistentparla.data.Opcio

// Decideix quina pantalla es mostra
@Composable
fun App(onParla: (String) -> Unit) {
    // Opcions que ha triat fins ara
    var cami by remember { mutableStateOf(listOf<Opcio>()) }
    // Número escrit al teclat
    var numero by remember { mutableStateOf("") }
    // Resposta ràpida (Sí, No, No ho sé)
    var resposta by remember { mutableStateOf("") }

    val ultima = cami.lastOrNull()
    val esFinal = ultima != null && ultima.fills.isEmpty()

    fun nou() {
        cami = listOf()
        numero = ""
        resposta = ""
    }

    fun enrere() {
        if (resposta != "") {
            resposta = ""
        } else if (numero != "") {
            numero = ""
        } else {
            cami = cami.dropLast(1)
        }
    }

    // Botó enrere del mòbil
    BackHandler(enabled = cami.isNotEmpty() || resposta != "") { enrere() }

    if (resposta != "") {
        RespostaScreen(resposta, onParla, { enrere() })
    } else if (!esFinal) {
        OpcionsScreen(
            cami = cami,
            onOpcio = { opcio -> cami = cami + opcio },
            onEnrere = { enrere() },
            onNou = { nou() },
            onResposta = { text -> resposta = text }
        )
    } else if (ultima!!.demanaNumero && numero == "") {
        NumeroScreen(onFet = { n -> numero = n }, onEnrere = { enrere() }, onNou = { nou() })
    } else {
        // Paraules que enviem a la IA
        val paraules = cami.map { it.text } + (if (numero != "") listOf("$numero euros") else listOf())
        MissatgeScreen(paraules, onParla, { enrere() }, { nou() })
    }
}
