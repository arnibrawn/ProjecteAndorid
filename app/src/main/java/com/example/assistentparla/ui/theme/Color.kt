package com.example.assistentparla.ui.theme

import androidx.compose.ui.graphics.Color

// Colors generals
val Fons = Color(0xFFF3F5FA)
val Blanc = Color.White
val TextFosc = Color(0xFF1A1C2E)
val TextSuau = Color(0xFF5A5F73)
val Principal = Color(0xFF3949AB)
val PrincipalClar = Color(0xFFE3E7FB)
val Verd = Color(0xFF1E7B45)
val Vermell = Color(0xFFC62828)
val Ambre = Color(0xFFFFC94D)
val Vora = Color(0xFFD9DDEA)

// Un color suau per a cada categoria principal.
// El text sempre és fosc a sobre perquè es llegeixi bé.
val ColorAnar = Color(0xFFD6E4FF)
val ColorMenjar = Color(0xFFFFE2C7)
val ColorEmocions = Color(0xFFFAD9E1)
val ColorTreball = Color(0xFFE6DDFF)
val ColorSalut = Color(0xFFD4F1DE)
val ColorNecessitats = Color(0xFFFFF0B8)
val ColorComprar = Color(0xFFCDEFEC)
val ColorOci = Color(0xFFFFD9F2)
val ColorPreguntar = Color(0xFFE4E7EE)
val ColorFamilia = Color(0xFFF2E3D3)

// Retorna el color de la categoria a partir de l'id de la primera opció
fun colorCategoria(id: String): Color {
    return when (id) {
        "anar" -> ColorAnar
        "menjar" -> ColorMenjar
        "emocions" -> ColorEmocions
        "treball" -> ColorTreball
        "salut" -> ColorSalut
        "necessitats" -> ColorNecessitats
        "comprar" -> ColorComprar
        "oci" -> ColorOci
        "preguntar" -> ColorPreguntar
        "familia" -> ColorFamilia
        else -> PrincipalClar
    }
}
