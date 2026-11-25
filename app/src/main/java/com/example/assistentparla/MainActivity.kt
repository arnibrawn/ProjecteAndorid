package com.example.assistentparla

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.assistentparla.data.DadesLocals
import com.example.assistentparla.navigation.AppNavigation
import com.example.assistentparla.ui.theme.AssistentParlaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Carreguem els favorits, l'historial i els ajustos guardats
        DadesLocals.carrega(this)

        setContent {
            AssistentParlaTheme {
                AppNavigation()
            }
        }
    }
}
