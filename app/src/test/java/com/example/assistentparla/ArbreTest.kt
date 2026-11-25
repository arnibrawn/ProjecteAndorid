package com.example.assistentparla

import com.example.assistentparla.data.Opcio
import com.example.assistentparla.data.arrel
import com.example.assistentparla.data.construeixFrase
import com.example.assistentparla.data.opcionsDePagina
import com.example.assistentparla.data.primerPas
import com.example.assistentparla.data.situacionsDeNivell
import com.example.assistentparla.data.situacions
import com.example.assistentparla.data.totalPagines
import com.example.assistentparla.data.trobaOpcio
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ArbreTest {

    // Recorre totes les opcions i retorna només les finals
    private fun opcionsFinals(opcions: List<Opcio>): List<Opcio> {
        val resultat = mutableListOf<Opcio>()
        for (opcio in opcions) {
            if (opcio.esFinal()) {
                resultat.add(opcio)
            } else {
                resultat.addAll(opcionsFinals(opcio.fills))
            }
        }
        return resultat
    }

    // Comprova que dins de cada llista no hi ha dos ids iguals
    private fun idsRepetits(opcions: List<Opcio>): Boolean {
        val ids = opcions.map { it.id }
        if (ids.size != ids.toSet().size) {
            return true
        }
        return opcions.any { idsRepetits(it.fills) }
    }

    @Test
    fun totesLesOpcionsFinalsTenenLesDuesFrases() {
        for (opcio in opcionsFinals(arrel)) {
            assertTrue("Falta l'afirmació de ${opcio.id}", opcio.afirmacio != "")
            assertTrue("Falta la pregunta de ${opcio.id}", opcio.pregunta != "")
        }
    }

    @Test
    fun elsIdsNoEsRepeteixenDinsDeLaMateixaLlista() {
        assertTrue(!idsRepetits(arrel))
    }

    @Test
    fun lesSituacionsApuntenAOpcionsFinals() {
        for (situacio in situacions) {
            val opcio = trobaOpcio(situacio.ruta)
            assertNotNull("No existeix la ruta ${situacio.ruta}", opcio)
            assertTrue(opcio!!.esFinal())
        }
    }

    @Test
    fun elsExemplesDelEnunciatGeneranLaFraseCorrecta() {
        val restaurant = trobaOpcio("menjar.fora.restaurant.companyia")!!
        assertEquals(
            "Vull anar a menjar a un restaurant amb companyia.",
            construeixFrase(restaurant, false, "")
        )
        assertEquals(
            "Podem anar a menjar a un restaurant junts?",
            construeixFrase(restaurant, true, "")
        )

        val preu = trobaOpcio("treball.habitatges.lloguer.preu")!!
        assertTrue(preu.necessitaQuantitat())
        assertEquals(
            "Vull llogar aquest habitatge per 800 euros al mes.",
            construeixFrase(preu, false, "800")
        )
    }

    @Test
    fun unaRutaQueNoExisteixRetornaNull() {
        assertEquals(null, trobaOpcio("menjar.inventat"))
    }

    @Test
    fun laPantallaInicialTeMesDeSisOpcionsRepartides() {
        assertEquals(2, totalPagines(arrel))
        assertEquals(6, opcionsDePagina(arrel, 0).size)
        assertEquals(arrel.size - 6, opcionsDePagina(arrel, 1).size)
    }

    @Test
    fun lesOpcionsAmbNumeroTenenUnitat() {
        for (opcio in opcionsFinals(arrel)) {
            if (opcio.necessitaQuantitat()) {
                assertTrue("Falta la unitat de ${opcio.id}", opcio.unitat != "")
                assertTrue("La pregunta de ${opcio.id} no porta el número", opcio.pregunta.contains("{quantitat}"))
            }
        }
    }

    @Test
    fun totsElsNivellsTenenSituacions() {
        for (nivell in 1..3) {
            assertTrue(situacionsDeNivell(nivell).isNotEmpty())
        }
        assertEquals(situacions.size, (1..3).sumOf { situacionsDeNivell(it).size })
    }

    @Test
    fun laPistaEsLaPrimeraCategoria() {
        assertEquals("Necessitats", primerPas("necessitats.ajuda.persiana.pujar"))
        assertEquals("", primerPas("inventat"))
    }
}
