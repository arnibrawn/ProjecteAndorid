package com.example.assistentparla.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.respostesRapides
import com.example.assistentparla.data.situacions
import com.example.assistentparla.ui.EntrenamentScreen
import com.example.assistentparla.ui.HomeScreen
import com.example.assistentparla.ui.MissatgeScreen
import com.example.assistentparla.ui.OpcionsScreen
import com.example.assistentparla.ui.QuantitatScreen
import com.example.assistentparla.ui.RespostaScreen

// Rutes de l'aplicació:
//  home                       pantalla inicial
//  opcions/{ruta}             opcions d'una categoria (la ruta són els ids separats per punts)
//  quantitat/{ruta}           per escriure un número
//  missatge/{ruta}            frase final
//  resposta/{id}              Sí, No o No ho sé
//  entrenament                llista de situacions
// El paràmetre situacio val -1 si no estem entrenant.
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val argSituacio = navArgument("situacio") {
        type = NavType.IntType
        defaultValue = -1
    }

    // Decideix a quina pantalla anem quan es prem una opció
    fun obreOpcio(opcio: Opcio, rutaPare: String, situacio: Int) {
        val ruta = if (rutaPare == "") opcio.id else "$rutaPare.${opcio.id}"
        if (!opcio.esFinal()) {
            navController.navigate("opcions/$ruta?situacio=$situacio")
        } else if (opcio.necessitaQuantitat()) {
            navController.navigate("quantitat/$ruta?situacio=$situacio")
        } else {
            navController.navigate("missatge/$ruta?situacio=$situacio")
        }
    }

    // Torna a la pantalla inicial i esborra les pantalles anteriors
    fun tornaAlInici() {
        navController.navigate("home") {
            popUpTo("home") { inclusive = true }
        }
    }

    fun tornaAEntrenament() {
        navController.navigate("entrenament") {
            popUpTo("entrenament") { inclusive = true }
        }
    }

    // Comença una situació de l'entrenament des de les opcions principals
    fun comencaSituacio(numero: Int) {
        navController.navigate("opcions/inici?situacio=$numero") {
            popUpTo("entrenament")
        }
    }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                onOpcio = { opcio -> obreOpcio(opcio, "", -1) },
                onResposta = { resposta -> navController.navigate("resposta/${resposta.id}") },
                onEntrenament = { navController.navigate("entrenament") }
            )
        }

        composable(
            route = "opcions/{ruta}?situacio={situacio}",
            arguments = listOf(navArgument("ruta") { type = NavType.StringType }, argSituacio)
        ) { entrada ->
            val ruta = entrada.arguments?.getString("ruta") ?: ""
            val situacio = entrada.arguments?.getInt("situacio") ?: -1
            // "inici" vol dir que som a les opcions principals
            val rutaPare = if (ruta == "inici") "" else ruta

            OpcionsScreen(
                ruta = ruta,
                situacio = situacio,
                onOpcio = { opcio -> obreOpcio(opcio, rutaPare, situacio) },
                onEnrere = { navController.popBackStack() },
                onNou = { if (situacio >= 0) tornaAEntrenament() else tornaAlInici() }
            )
        }

        composable(
            route = "quantitat/{ruta}?situacio={situacio}",
            arguments = listOf(navArgument("ruta") { type = NavType.StringType }, argSituacio)
        ) { entrada ->
            val ruta = entrada.arguments?.getString("ruta") ?: ""
            val situacio = entrada.arguments?.getInt("situacio") ?: -1

            QuantitatScreen(
                situacio = situacio,
                onFet = { quantitat ->
                    navController.navigate("missatge/$ruta?quantitat=$quantitat&situacio=$situacio")
                },
                onEnrere = { navController.popBackStack() },
                onNou = { if (situacio >= 0) tornaAEntrenament() else tornaAlInici() }
            )
        }

        composable(
            route = "missatge/{ruta}?quantitat={quantitat}&situacio={situacio}",
            arguments = listOf(
                navArgument("ruta") { type = NavType.StringType },
                navArgument("quantitat") {
                    type = NavType.StringType
                    defaultValue = ""
                },
                argSituacio
            )
        ) { entrada ->
            val ruta = entrada.arguments?.getString("ruta") ?: ""
            val quantitat = entrada.arguments?.getString("quantitat") ?: ""
            val situacio = entrada.arguments?.getInt("situacio") ?: -1

            // Següent situació de l'entrenament (null si ja era l'última)
            val seguent = if (situacio >= 0 && situacio + 1 < situacions.size) situacio + 1 else null

            MissatgeScreen(
                ruta = ruta,
                quantitat = quantitat,
                situacio = situacio,
                onEnrere = { navController.popBackStack() },
                onNou = { if (situacio >= 0) tornaAEntrenament() else tornaAlInici() },
                onReintentar = { comencaSituacio(situacio) },
                onSeguent = seguent?.let { numero -> { comencaSituacio(numero) } }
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

        composable("entrenament") {
            EntrenamentScreen(
                onSituacio = { numero -> comencaSituacio(numero) },
                onEnrere = { navController.popBackStack() }
            )
        }
    }
}
