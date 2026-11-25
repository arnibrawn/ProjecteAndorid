package com.example.assistentparla.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

// Dades que es guarden al mòbil amb SharedPreferences.
// Així els favorits, l'historial, el progrés i els ajustos no es perden en tancar l'app.
// Les llistes són "state" perquè les pantalles s'actualitzin soles quan canvien.
object DadesLocals {
    private const val NOM_FITXER = "dades_parla"
    private const val MAX_HISTORIAL = 30

    private var prefs: SharedPreferences? = null

    val favorits = mutableStateListOf<String>()
    val historial = mutableStateListOf<String>()
    val situacionsFetes = mutableStateListOf<Int>()

    // 0 = normal, 1 = gran, 2 = molt gran
    var midaText by mutableStateOf(0)
    var veuLenta by mutableStateOf(false)

    // Text que es mostra a la pantalla gran
    var textGran = ""

    // S'ha de cridar una vegada en obrir l'app
    fun carrega(context: Context) {
        prefs = context.getSharedPreferences(NOM_FITXER, Context.MODE_PRIVATE)

        favorits.clear()
        favorits.addAll(llegeixLlista("favorits"))

        historial.clear()
        historial.addAll(llegeixLlista("historial"))

        situacionsFetes.clear()
        for (numero in llegeixLlista("fetes")) {
            // toIntOrNull per si el text no és un número
            val n = numero.toIntOrNull()
            if (n != null) {
                situacionsFetes.add(n)
            }
        }

        midaText = prefs?.getInt("midaText", 0) ?: 0
        veuLenta = prefs?.getBoolean("veuLenta", false) ?: false
    }

    // Les llistes es guarden com un sol text amb una frase per línia
    private fun llegeixLlista(clau: String): List<String> {
        val text = prefs?.getString(clau, "") ?: ""
        if (text == "") {
            return emptyList()
        }
        return text.split("\n")
    }

    private fun guardaLlista(clau: String, llista: List<String>) {
        prefs?.edit()?.putString(clau, llista.joinToString("\n"))?.apply()
    }

    // ---------- Favorits ----------

    fun esFavorit(frase: String): Boolean {
        return favorits.contains(frase)
    }

    // Si ja hi és el treu, si no hi és l'afegeix al principi
    fun canviaFavorit(frase: String) {
        if (frase == "") {
            return
        }
        if (favorits.contains(frase)) {
            favorits.remove(frase)
        } else {
            favorits.add(0, frase)
        }
        guardaLlista("favorits", favorits)
    }

    // ---------- Historial ----------

    // Posa la frase al principi. Si ja hi era, la mou a dalt.
    fun afegeixHistorial(frase: String) {
        if (frase == "") {
            return
        }
        historial.remove(frase)
        historial.add(0, frase)
        while (historial.size > MAX_HISTORIAL) {
            historial.removeAt(historial.size - 1)
        }
        guardaLlista("historial", historial)
    }

    fun esborraHistorial() {
        historial.clear()
        guardaLlista("historial", historial)
    }

    // ---------- Entrenament ----------

    fun marcaFeta(numero: Int) {
        if (!situacionsFetes.contains(numero)) {
            situacionsFetes.add(numero)
            guardaLlista("fetes", situacionsFetes.map { it.toString() })
        }
    }

    fun esborraProgres() {
        situacionsFetes.clear()
        guardaLlista("fetes", emptyList())
    }

    // ---------- Ajustos ----------

    fun canviaMidaText(mida: Int) {
        midaText = mida
        prefs?.edit()?.putInt("midaText", mida)?.apply()
    }

    fun canviaVeuLenta(lenta: Boolean) {
        veuLenta = lenta
        prefs?.edit()?.putBoolean("veuLenta", lenta)?.apply()
    }

    // Multiplicador per a totes les mides de text
    fun escala(): Float {
        return when (midaText) {
            1 -> 1.15f
            2 -> 1.3f
            else -> 1f
        }
    }
}
