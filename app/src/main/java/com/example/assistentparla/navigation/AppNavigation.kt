package com.example.assistentparla.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.assistentparla.data.DadesLocals
import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.situacions
import com.example.assistentparla.ui.AjustosScreen
import com.example.assistentparla.ui.BarraInferior
import com.example.assistentparla.ui.EntrenamentScreen
import com.example.assistentparla.ui.FavoritsScreen
import com.example.assistentparla.ui.GranScreen
import com.example.assistentparla.ui.HistorialScreen
import com.example.assistentparla.ui.HomeScreen
import com.example.assistentparla.ui.MissatgeScreen
import com.example.assistentparla.ui.OpcionsScreen
import com.example.assistentparla.ui.QuantitatScreen
import com.example.assistentparla.ui.pestanyes
import com.example.assistentparla.ui.theme.Fons

// Rutes de l'aplicació:
//  home, favorits, historial, entrenament   pestanyes de la barra de baix
//  ajustos                                  ajustos
//  opcions/{ruta}                           opcions d'una categoria (ids separats per punts)
//  quantitat/{ruta}                         per escriure un número
//  missatge/{ruta}                          frase final
//  gran                                     frase en gran per ensenyar-la
// El paràmetre situacio val -1 si no estem entrenant.
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // Ruta de la pantalla actual, per saber si mostrem la barra de baix
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route ?: ""
    val esPestanya = pestanyes.any { it.first == rutaActual }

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

    // Tira enrere tantes pantalles com calgui (per canviar una opció del camí)
    fun tornaEnrere(vegades: Int) {
        repeat(vegades) {
            navController.popBackStack()
        }
    }

    // Comença una situació de l'entrenament des de les opcions principals
    fun comencaSituacio(numero: Int) {
        navController.navigate("opcions/inici?situacio=$numero") {
            popUpTo("entrenament")
        }
    }

    // Guarda el text i obre la pantalla gran
    fun mostraGran(text: String, parlaSola: Boolean) {
        DadesLocals.textGran = text
        navController.navigate("gran?parla=$parlaSola")
    }

    // Canvi de pestanya: no s'acumulen pantalles
    fun obrePestanya(ruta: String) {
        if (ruta == "home") {
            tornaAlInici()
        } else {
            navController.navigate(ruta) {
                popUpTo("home")
                launchSingleTop = true
            }
        }
    }

    Scaffold(
        containerColor = Fons,
        bottomBar = {
            if (esPestanya) {
                BarraInferior(rutaActual = rutaActual, onPestanya = { ruta -> obrePestanya(ruta) })
            }
        }
    ) { espai ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(espai)
        ) {
            composable("home") {
                HomeScreen(
                    onOpcio = { opcio -> obreOpcio(opcio, "", -1) },
                    onResposta = { text -> mostraGran(text, true) },
                    onAjustos = { navController.navigate("ajustos") }
                )
            }

            composable("favorits") {
                FavoritsScreen(onMostrar = { frase -> mostraGran(frase, false) })
            }

            composable("historial") {
                HistorialScreen(onMostrar = { frase -> mostraGran(frase, false) })
            }

            composable("entrenament") {
                EntrenamentScreen(onSituacio = { numero -> comencaSituacio(numero) })
            }

            composable("ajustos") {
                AjustosScreen(onEnrere = { navController.popBackStack() })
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
                    onNou = { if (situacio >= 0) tornaAEntrenament() else tornaAlInici() },
                    onTornaPas = { vegades -> tornaEnrere(vegades) }
                )
            }

            composable(
                route = "quantitat/{ruta}?situacio={situacio}",
                arguments = listOf(navArgument("ruta") { type = NavType.StringType }, argSituacio)
            ) { entrada ->
                val ruta = entrada.arguments?.getString("ruta") ?: ""
                val situacio = entrada.arguments?.getInt("situacio") ?: -1

                QuantitatScreen(
                    ruta = ruta,
                    situacio = situacio,
                    onFet = { quantitat ->
                        navController.navigate("missatge/$ruta?quantitat=$quantitat&situacio=$situacio")
                    },
                    onEnrere = { navController.popBackStack() },
                    onNou = { if (situacio >= 0) tornaAEntrenament() else tornaAlInici() },
                    onTornaPas = { vegades -> tornaEnrere(vegades) }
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
                    onTornaPas = { vegades -> tornaEnrere(vegades) },
                    onMostrarGran = { frase -> mostraGran(frase, false) },
                    onReintentar = { comencaSituacio(situacio) },
                    onSeguent = seguent?.let { numero -> { comencaSituacio(numero) } }
                )
            }

            composable(
                route = "gran?parla={parla}",
                arguments = listOf(navArgument("parla") {
                    type = NavType.BoolType
                    defaultValue = false
                })
            ) { entrada ->
                val parla = entrada.arguments?.getBoolean("parla") ?: false

                GranScreen(
                    text = DadesLocals.textGran,
                    parlaSola = parla,
                    onTancar = { navController.popBackStack() }
                )
            }
        }
    }
}
