package com.example.assistentparla.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.respostesRapides
import com.example.assistentparla.ui.HomeScreen
import com.example.assistentparla.ui.MissatgeScreen
import com.example.assistentparla.ui.OpcionsScreen
import com.example.assistentparla.ui.QuantitatScreen
import com.example.assistentparla.ui.RespostaScreen

// Rutes de l'aplicació:
//  home              pantalla inicial
//  opcions/{ruta}    opcions d'una categoria (la ruta són els ids separats per punts)
//  quantitat/{ruta}  per escriure un número
//  missatge/{ruta}   frase final
//  resposta/{id}     Sí, No o No ho sé
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Decideix a quina pantalla anem quan es prem una opció
    fun obreOpcio(opcio: Opcio, rutaPare: String) {
        val ruta = if (rutaPare == "") opcio.id else "$rutaPare.${opcio.id}"
        if (!opcio.esFinal()) {
            navController.navigate("opcions/$ruta")
        } else if (opcio.necessitaQuantitat()) {
            navController.navigate("quantitat/$ruta")
        } else {
            navController.navigate("missatge/$ruta")
        }
    }

    // Torna a la pantalla inicial i esborra les pantalles anteriors
    fun tornaAlInici() {
        navController.navigate("home") {
            popUpTo("home") { inclusive = true }
        }
    }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                onOpcio = { opcio -> obreOpcio(opcio, "") },
                onResposta = { resposta -> navController.navigate("resposta/${resposta.id}") }
            )
        }

        composable("opcions/{ruta}") { entrada ->
            val ruta = entrada.arguments?.getString("ruta") ?: ""

            OpcionsScreen(
                ruta = ruta,
                onOpcio = { opcio -> obreOpcio(opcio, ruta) },
                onEnrere = { navController.popBackStack() },
                onNou = { tornaAlInici() }
            )
        }

        composable("quantitat/{ruta}") { entrada ->
            val ruta = entrada.arguments?.getString("ruta") ?: ""

            QuantitatScreen(
                onFet = { quantitat -> navController.navigate("missatge/$ruta?quantitat=$quantitat") },
                onEnrere = { navController.popBackStack() },
                onNou = { tornaAlInici() }
            )
        }

        composable(
            route = "missatge/{ruta}?quantitat={quantitat}",
            arguments = listOf(
                navArgument("ruta") { type = NavType.StringType },
                navArgument("quantitat") {
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ) { entrada ->
            val ruta = entrada.arguments?.getString("ruta") ?: ""
            val quantitat = entrada.arguments?.getString("quantitat") ?: ""

            MissatgeScreen(
                ruta = ruta,
                quantitat = quantitat,
                onEnrere = { navController.popBackStack() },
                onNou = { tornaAlInici() }
            )
        }

        composable("resposta/{id}") { entrada ->
            val id = entrada.arguments?.getString("id") ?: ""
            val text = respostesRapides.find { it.id == id }?.text ?: ""

            RespostaScreen(
                text = text,
                onEnrere = { navController.popBackStack() }
            )
        }
    }
}
