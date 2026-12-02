package com.example.assistentparla

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.assistentparla.ui.App
import com.example.assistentparla.ui.theme.AssistentParlaTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    // Per llegir les frases en veu alta
    private var veu: TextToSpeech? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        veu = TextToSpeech(this) { estat ->
            if (estat == TextToSpeech.SUCCESS) {
                veu?.language = Locale.forLanguageTag("ca-ES")
            }
        }

        setContent {
            AssistentParlaTheme {
                App(onParla = { text -> veu?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "frase") })
            }
        }
    }

    // Tanquem la veu en sortir de l'app
    override fun onDestroy() {
        veu?.shutdown()
        super.onDestroy()
    }
}
