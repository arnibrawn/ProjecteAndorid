package com.example.assistentparla.data

// Una opció que es mostra en un botó.
// Si té fills, en prémer-la s'obre una pantalla amb les opcions de dins.
// Si no en té, és una opció final i guarda les dues frases (afirmació i pregunta).
// La unitat només es fa servir quan la frase demana un número (euros, habitacions...).
data class Opcio(
    val id: String,
    val text: String,
    val fills: List<Opcio> = emptyList(),
    val afirmacio: String = "",
    val pregunta: String = "",
    val unitat: String = ""
) {
    fun esFinal(): Boolean {
        return fills.isEmpty()
    }

    // Les frases que porten {quantitat} demanen primer un número
    fun necessitaQuantitat(): Boolean {
        return afirmacio.contains("{quantitat}")
    }
}

// Situació de l'entrenament: el que ha de dir, el recorregut correcte i el nivell (1, 2 o 3)
data class Situacio(
    val text: String,
    val ruta: String,
    val nivell: Int
)
