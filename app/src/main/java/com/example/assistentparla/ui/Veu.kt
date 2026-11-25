package com.example.assistentparla.ui

import android.speech.tts.TextToSpeech
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.assistentparla.data.DadesLocals
import java.util.Locale

// Guarda l'estat de la síntesi de veu (el que fa llegir les frases en veu alta)
class Veu {
    var motor: TextToSpeech? = null
    var preparada by mutableStateOf(false)
    var error by mutableStateOf("")

    fun parla(text: String) {
        if (preparada) {
            // Si als ajustos s'ha triat veu lenta, parla més a poc a poc
            motor?.setSpeechRate(if (DadesLocals.veuLenta) 0.75f else 1f)
            motor?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "frase")
        }
    }
}

// Inicia el motor de veu en català i el tanca quan la pantalla desapareix
@Composable
fun rememberVeu(): Veu {
    val context = LocalContext.current.applicationContext
    val veu = remember { Veu() }

    DisposableEffect(context) {
        veu.motor = TextToSpeech(context) { estat ->
            if (estat == TextToSpeech.SUCCESS) {
                val resultat = veu.motor?.setLanguage(Locale.forLanguageTag("ca-ES"))
                if (resultat == TextToSpeech.LANG_MISSING_DATA || resultat == TextToSpeech.LANG_NOT_SUPPORTED) {
                    veu.error = "El mòbil no té la veu en català instal·lada."
                } else {
                    veu.preparada = true
                }
            } else {
                veu.error = "No s'ha pogut iniciar la veu."
            }
        }

        onDispose {
            veu.motor?.stop()
            veu.motor?.shutdown()
            veu.motor = null
            veu.preparada = false
        }
    }

    return veu
}
