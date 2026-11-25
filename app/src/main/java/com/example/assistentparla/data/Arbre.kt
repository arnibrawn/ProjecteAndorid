package com.example.assistentparla.data

// Màxim d'opcions que es veuen alhora a la pantalla
const val OPCIONS_PER_PANTALLA = 6

// Crea una opció final (amb les dues frases)
private fun opcioFinal(id: String, text: String, afirmacio: String, pregunta: String): Opcio {
    return Opcio(id = id, text = text, afirmacio = afirmacio, pregunta = pregunta)
}

// Crea una opció final que demana un número abans de fer la frase
private fun opcioNumero(id: String, text: String, unitat: String, afirmacio: String, pregunta: String): Opcio {
    return Opcio(id = id, text = text, afirmacio = afirmacio, pregunta = pregunta, unitat = unitat)
}

// Crea una opció que té altres opcions a dins
private fun grup(id: String, text: String, vararg fills: Opcio): Opcio {
    return Opcio(id = id, text = text, fills = fills.toList())
}

// Persones per a la part de família
private data class Persona(val id: String, val text: String, val frase: String)

private val persones = listOf(
    Persona("mare", "Mare", "la meva mare"),
    Persona("pare", "Pare", "el meu pare"),
    Persona("parella", "Parella", "la meva parella"),
    Persona("germans", "Germans", "els meus germans"),
    Persona("amics", "Amics", "els meus amics"),
    Persona("companys", "Companys", "els meus companys de feina")
)

// Una opció final per cada persona, amb la frase que li toqui
private fun opcionsPersones(afirmacio: (String) -> String, pregunta: (String) -> String): Array<Opcio> {
    return persones.map { persona ->
        opcioFinal(persona.id, persona.text, afirmacio(persona.frase), pregunta(persona.frase))
    }.toTypedArray()
}

// Totes les opcions de la pantalla inicial.
// Les 6 primeres surten a la primera pantalla i la resta amb "Cap d'aquestes".
val arrel = listOf(
    grup(
        "anar", "Anar",
        grup(
            "interior", "Interior d'un edifici",
            opcioFinal("lavabo", "Lavabo", "Vull anar al lavabo.", "Puc anar al lavabo?"),
            opcioFinal("cuina", "Cuina", "Vull anar a la cuina.", "Puc anar a la cuina?"),
            opcioFinal("habitacio", "Habitació", "Vull anar a l'habitació.", "Puc anar a l'habitació?"),
            opcioFinal("sala", "Sala d'estar", "Vull anar a la sala d'estar.", "Puc anar a la sala d'estar?")
        ),
        grup(
            "exterior", "Fora de casa",
            opcioFinal("carrer", "Carrer", "Vull anar al carrer.", "Podem anar al carrer?"),
            opcioFinal("parc", "Parc", "Vull anar al parc.", "Podem anar al parc?"),
            opcioFinal("botiga", "Botiga", "Vull anar a la botiga.", "Podem anar a la botiga?"),
            opcioFinal("habitatge", "Habitatge", "Vull anar a veure un habitatge.", "Podem anar a veure un habitatge?")
        ),
        opcioFinal("casa", "Casa", "Vull anar a casa.", "Podem anar a casa?"),
        opcioFinal("feina", "Feina", "Vull anar a la feina.", "Hem d'anar a la feina?")
    ),
    grup(
        "menjar", "Menjar",
        grup(
            "casa", "Menjar a casa",
            opcioFinal("esmorzar", "Esmorzar", "Vull esmorzar.", "Podem esmorzar?"),
            opcioFinal("dinar", "Dinar", "Vull dinar.", "Podem dinar?"),
            opcioFinal("berenar", "Berenar", "Vull berenar.", "Podem berenar?"),
            opcioFinal("sopar", "Sopar", "Vull sopar.", "Podem sopar?")
        ),
        grup(
            "fora", "Menjar fora de casa",
            grup(
                "restaurant", "Restaurant",
                opcioFinal(
                    "companyia", "Amb companyia",
                    "Vull anar a menjar a un restaurant amb companyia.",
                    "Podem anar a menjar a un restaurant junts?"
                ),
                opcioFinal(
                    "sola", "Sola",
                    "Vull anar a menjar a un restaurant sola.",
                    "Puc anar a menjar sola a un restaurant?"
                )
            ),
            opcioFinal("cafeteria", "Cafeteria", "Vull anar a una cafeteria.", "Podem anar a una cafeteria?"),
            opcioFinal("emportar", "Per emportar", "Vull menjar per emportar.", "Podem demanar menjar per emportar?")
        ),
        grup(
            "beure", "Beure",
            opcioFinal("aigua", "Aigua", "Vull aigua.", "Em dones aigua?"),
            opcioFinal("cafe", "Cafè", "Vull un cafè.", "Em dones un cafè?"),
            opcioFinal("suc", "Suc", "Vull un suc.", "Em dones un suc?"),
            opcioFinal("llet", "Llet", "Vull llet.", "Em dones llet?")
        )
    ),
    grup(
        "emocions", "Emocions",
        opcioFinal("alegria", "Alegria", "Estic contenta.", "Et ve de gust celebrar-ho?"),
        opcioFinal("tristesa", "Tristesa", "Estic trista.", "Pots quedar-te amb mi?"),
        opcioFinal("enuig", "Enuig", "Estic enfadada.", "Podem parlar-ne?"),
        opcioFinal("por", "Por", "Tinc por.", "Em pots acompanyar?"),
        opcioFinal("cansament", "Cansament", "Estic cansada.", "Podem descansar una estona?"),
        opcioFinal("nervis", "Nervis", "Estic nerviosa.", "Podem anar més a poc a poc?"),
        opcioFinal("tranquil", "Tranquil·litat", "Estic tranquil·la.", "Podem estar tranquils?"),
        opcioFinal("avorriment", "Avorriment", "Estic avorrida.", "Podem fer alguna cosa?"),
        opcioFinal("sorpresa", "Sorpresa", "Estic sorpresa.", "Això és de debò?"),
        opcioFinal("preocupacio", "Preocupació", "Estic preocupada.", "Hi ha algun problema?")
    ),
    grup(
        "treball", "Treball",
        grup(
            "habitatges", "Habitatges",
            grup(
                "lloguer", "Lloguer",
                opcioNumero(
                    "preu", "Preu", "euros al mes",
                    "Vull llogar aquest habitatge per {quantitat} euros al mes.",
                    "Vols llogar aquest habitatge per {quantitat} euros al mes?"
                ),
                opcioFinal("visita", "Visita", "T'ensenyo l'habitatge.", "Vols veure l'habitatge?"),
                opcioFinal("contracte", "Contracte", "Hem de signar el contracte.", "Vols signar el contracte?"),
                opcioNumero(
                    "fianca", "Fiança", "mesos",
                    "La fiança és de {quantitat} mesos.",
                    "Pots pagar {quantitat} mesos de fiança?"
                ),
                opcioFinal("claus", "Claus", "Aquí tens les claus.", "Tens les claus?"),
                opcioFinal("disponible", "Disponible", "L'habitatge està disponible.", "L'habitatge està disponible?")
            ),
            opcioNumero(
                "venda", "Venda", "euros",
                "Vull vendre aquest habitatge per {quantitat} euros.",
                "Vols comprar aquest habitatge per {quantitat} euros?"
            ),
            grup(
                "descripcio", "Com és",
                opcioNumero(
                    "habitacions", "Habitacions", "habitacions",
                    "L'habitatge té {quantitat} habitacions.",
                    "Vols un habitatge amb {quantitat} habitacions?"
                ),
                opcioNumero(
                    "banys", "Banys", "banys",
                    "L'habitatge té {quantitat} banys.",
                    "Necessites {quantitat} banys?"
                ),
                opcioNumero(
                    "metres", "Metres", "metres quadrats",
                    "L'habitatge fa {quantitat} metres quadrats.",
                    "Vols un habitatge de {quantitat} metres quadrats?"
                ),
                opcioFinal("moblat", "Moblat", "L'habitatge està moblat.", "El vols moblat?"),
                opcioFinal("terrassa", "Terrassa", "L'habitatge té terrassa.", "Vols un habitatge amb terrassa?"),
                opcioFinal("garatge", "Garatge", "L'habitatge té garatge.", "Necessites garatge?")
            ),
            grup(
                "opinio", "La meva opinió",
                opcioFinal("bo", "Bon preu", "Aquest és un bon preu.", "Et sembla un bon preu?"),
                opcioFinal("car", "Massa car", "Aquest preu és massa car.", "Et sembla massa car?"),
                opcioFinal("barat", "Massa barat", "Aquest preu és massa barat.", "Et sembla massa barat?"),
                opcioFinal("pensar", "Ho he de pensar", "Ho he de pensar.", "Ho vols pensar?")
            )
        ),
        grup(
            "clients", "Clients",
            opcioFinal("salutar", "Bon dia", "Bon dia.", "En què et puc ajudar?"),
            opcioFinal("esperar", "Esperar", "Espera un moment, si us plau.", "Pots esperar un moment?"),
            opcioFinal("trucar", "Trucar", "Et trucaré més tard.", "Et puc trucar més tard?"),
            opcioFinal("repetir", "No t'he entès", "No t'he entès.", "Ho pots repetir?"),
            opcioFinal("gracies", "Gràcies", "Gràcies.", "Necessites alguna cosa més?"),
            opcioFinal("adeu", "Adéu", "Adéu, fins aviat.", "Ens veiem un altre dia?"),
            opcioFinal("escriure", "Escriure-ho", "T'ho escric en un paper.", "M'ho pots escriure?"),
            opcioFinal("parlar", "Tinc dificultats per parlar", "Tinc dificultats per parlar. Faig servir aquesta aplicació.", "Pots tenir paciència amb mi?")
        ),
        grup(
            "cites", "Cites",
            opcioFinal("avui", "Avui", "Podem quedar avui.", "Podem quedar avui?"),
            opcioFinal("dema", "Demà", "Podem quedar demà.", "Podem quedar demà?"),
            opcioFinal("mati", "Al matí", "Millor al matí.", "Et va bé al matí?"),
            opcioFinal("tarda", "A la tarda", "Millor a la tarda.", "Et va bé a la tarda?"),
            opcioNumero(
                "hora", "A una hora", "hores",
                "Quedem a les {quantitat}.",
                "Et va bé a les {quantitat}?"
            ),
            opcioFinal("cancelar", "Anul·lar", "He d'anul·lar la cita.", "Podem canviar la cita?")
        )
    ),
    grup(
        "salut", "Salut",
        grup(
            "dolor", "Dolor",
            opcioFinal("cap", "Cap", "Em fa mal el cap.", "Et fa mal el cap?"),
            opcioFinal("panxa", "Panxa", "Em fa mal la panxa.", "Et fa mal la panxa?"),
            opcioFinal("esquena", "Esquena", "Em fa mal l'esquena.", "Et fa mal l'esquena?"),
            opcioFinal("gola", "Gola", "Em fa mal la gola.", "Et fa mal la gola?"),
            opcioFinal("brac", "Braç", "Em fa mal el braç.", "Et fa mal el braç?"),
            opcioFinal("cames", "Cames", "Em fan mal les cames.", "Et fan mal les cames?")
        ),
        opcioFinal("metge", "Metge", "Necessito anar al metge.", "Puc anar al metge?"),
        opcioFinal("medicina", "Medicina", "Necessito la meva medicina.", "Em dones la meva medicina?"),
        opcioFinal("dormir", "Dormir", "Vull dormir.", "Puc anar a dormir?"),
        opcioFinal("malament", "Em trobo malament", "Em trobo malament.", "Et trobes bé?")
    ),
    grup(
        "necessitats", "Necessitats",
        grup(
            "ajuda", "Ajuda",
            grup(
                "persiana", "Persiana",
                opcioFinal(
                    "pujar", "Pujar",
                    "Necessito ajuda per pujar la persiana.",
                    "Em pots ajudar a pujar la persiana?"
                ),
                opcioFinal(
                    "baixar", "Baixar",
                    "Necessito ajuda per baixar la persiana.",
                    "Em pots ajudar a baixar la persiana?"
                )
            ),
            grup(
                "llum", "Llum",
                opcioFinal("encendre", "Encendre", "Necessito ajuda per encendre el llum.", "Pots encendre el llum?"),
                opcioFinal("apagar", "Apagar", "Necessito ajuda per apagar el llum.", "Pots apagar el llum?")
            ),
            grup(
                "porta", "Porta",
                opcioFinal("obrir", "Obrir", "Necessito ajuda per obrir la porta.", "Pots obrir la porta?"),
                opcioFinal("tancar", "Tancar", "Necessito ajuda per tancar la porta.", "Pots tancar la porta?")
            ),
            grup(
                "finestra", "Finestra",
                opcioFinal("obrir", "Obrir", "Necessito ajuda per obrir la finestra.", "Pots obrir la finestra?"),
                opcioFinal("tancar", "Tancar", "Necessito ajuda per tancar la finestra.", "Pots tancar la finestra?")
            )
        ),
        grup(
            "temperatura", "Temperatura",
            opcioFinal("fred", "Fred", "Tinc fred.", "Tens fred?"),
            opcioFinal("calor", "Calor", "Tinc calor.", "Tens calor?")
        ),
        opcioFinal("gana", "Gana", "Tinc gana.", "Tens gana?"),
        opcioFinal("set", "Set", "Tinc set.", "Tens set?"),
        opcioFinal(
            "lent", "Més a poc a poc",
            "Parla més a poc a poc, si us plau.",
            "Pots parlar més a poc a poc?"
        ),
        opcioFinal("repeteix", "Repeteix", "Repeteix-ho, si us plau.", "Ho pots repetir?")
    ),
    grup(
        "comprar", "Comprar",
        grup(
            "aliments", "Aliments",
            opcioFinal("pa", "Pa", "Vull comprar pa.", "Podem comprar pa?"),
            opcioFinal("fruita", "Fruita", "Vull comprar fruita.", "Podem comprar fruita?"),
            opcioFinal("verdura", "Verdura", "Vull comprar verdura.", "Podem comprar verdura?"),
            opcioFinal("llet", "Llet", "Vull comprar llet.", "Podem comprar llet?"),
            opcioFinal("carn", "Carn", "Vull comprar carn.", "Podem comprar carn?"),
            opcioFinal("peix", "Peix", "Vull comprar peix.", "Podem comprar peix?")
        ),
        opcioFinal("roba", "Roba", "Vull comprar roba.", "Podem anar a comprar roba?"),
        opcioFinal("medicines", "Medicines", "Vull comprar medicines.", "Podem anar a la farmàcia?"),
        opcioFinal("preu", "Preu", "Això és massa car.", "Quant costa això?")
    ),
    grup(
        "oci", "Oci",
        opcioFinal("passejar", "Passejar", "Vull anar a passejar.", "Vols anar a passejar?"),
        opcioFinal("musica", "Música", "Vull escoltar música.", "Vols escoltar música?"),
        opcioFinal("tele", "Televisió", "Vull veure la televisió.", "Vols veure la televisió?"),
        opcioFinal("cinema", "Cinema", "Vull anar al cinema.", "Vols venir al cinema?"),
        opcioFinal("llegir", "Llegir", "Vull llegir.", "Vols llegir amb mi?"),
        opcioFinal("amics", "Amics", "Vull veure els meus amics.", "Podem quedar amb els meus amics?")
    ),
    grup(
        "preguntar", "Preguntar",
        opcioFinal("qui", "Qui", "Vull saber qui és.", "Qui és?"),
        opcioFinal("que", "Què", "Vull saber què passa.", "Què passa?"),
        opcioFinal("on", "On", "Vull saber on és.", "On és?"),
        opcioFinal("quan", "Quan", "Vull saber quan serà.", "Quan serà?"),
        opcioFinal("quant", "Quant", "Vull saber quant costa.", "Quant costa?"),
        opcioFinal("perque", "Per què", "Vull saber per què.", "Per què?")
    ),
    grup(
        "familia", "Família",
        grup(
            "trucar", "Trucar a",
            *opcionsPersones({ "Vull trucar a $it." }, { "Podem trucar a $it?" })
        ),
        grup(
            "veure", "Veure",
            *opcionsPersones({ "Vull veure $it." }, { "Podem veure $it?" })
        )
    )
)

// Respostes ràpides de la pantalla inicial
val respostesRapides = listOf(
    Opcio("si", "Sí"),
    Opcio("no", "No"),
    Opcio("nosap", "No ho sé")
)

// Situacions per entrenar. Nivell 1 = un o dos passos, nivell 3 = recorreguts llargs.
val situacions = listOf(
    Situacio("Estàs trista.", "emocions.tristesa", 1),
    Situacio("Tens gana.", "necessitats.gana", 1),
    Situacio("Tens fred.", "necessitats.temperatura.fred", 1),
    Situacio("Vols anar al lavabo.", "anar.interior.lavabo", 2),
    Situacio("Et fa mal el cap.", "salut.dolor.cap", 2),
    Situacio("Vols trucar a la teva mare.", "familia.trucar.mare", 2),
    Situacio("Saludes un client.", "treball.clients.salutar", 2),
    Situacio("Vols que algú pugi la persiana.", "necessitats.ajuda.persiana.pujar", 3),
    Situacio("Vols anar a dinar a un restaurant amb algú.", "menjar.fora.restaurant.companyia", 3),
    Situacio("Dius a un client el preu del lloguer.", "treball.habitatges.lloguer.preu", 3)
)

// La ruta és la llista d'ids separats per punts, per exemple "menjar.fora.restaurant"
// Retorna totes les opcions que hi ha en el camí, de la primera a l'última.
fun trobaCami(ruta: String): List<Opcio> {
    val cami = mutableListOf<Opcio>()
    var llista = arrel
    for (id in ruta.split(".")) {
        val opcio = llista.find { it.id == id } ?: break
        cami.add(opcio)
        llista = opcio.fills
    }
    return cami
}

// Retorna l'última opció de la ruta (o null si la ruta no existeix)
fun trobaOpcio(ruta: String): Opcio? {
    val cami = trobaCami(ruta)
    if (cami.size != ruta.split(".").size) {
        return null
    }
    return cami.last()
}

// Nombre de pantalles que fan falta per mostrar totes les opcions
fun totalPagines(opcions: List<Opcio>): Int {
    return maxOf(1, (opcions.size + OPCIONS_PER_PANTALLA - 1) / OPCIONS_PER_PANTALLA)
}

// Les opcions d'una pantalla concreta, sempre en el mateix ordre
fun opcionsDePagina(opcions: List<Opcio>, pagina: Int): List<Opcio> {
    return opcions.drop(pagina * OPCIONS_PER_PANTALLA).take(OPCIONS_PER_PANTALLA)
}

// Construeix la frase final segons si és afirmació o pregunta
fun construeixFrase(opcio: Opcio, esPregunta: Boolean, quantitat: String): String {
    val frase = if (esPregunta) opcio.pregunta else opcio.afirmacio
    return frase.replace("{quantitat}", quantitat)
}

// Situacions d'un nivell concret
fun situacionsDeNivell(nivell: Int): List<Situacio> {
    return situacions.filter { it.nivell == nivell }
}

// Opció principal per on comença la ruta (per donar una pista a l'entrenament)
fun primerPas(ruta: String): String {
    val cami = trobaCami(ruta)
    if (cami.isEmpty()) {
        return ""
    }
    return cami.first().text
}
