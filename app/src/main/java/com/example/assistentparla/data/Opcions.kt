package com.example.assistentparla.data

// Cada botó és una opció i pot tenir altres opcions a dins
data class Opcio(
    val text: String,
    val fills: List<Opcio> = emptyList(),
    val demanaNumero: Boolean = false
)

// Funcions per escriure l'arbre més curt
fun opcio(text: String) = Opcio(text)
fun numero(text: String) = Opcio(text, demanaNumero = true)
fun grup(text: String, vararg fills: Opcio) = Opcio(text, fills.toList())

// Opcions de la pantalla inicial
val opcionsInici = listOf(
    grup("Anar",
        grup("Dins de casa", opcio("Lavabo"), opcio("Cuina"), opcio("Habitació"), opcio("Sala d'estar")),
        grup("Fora de casa", opcio("Carrer"), opcio("Parc"), opcio("Botiga"), opcio("Metge")),
        opcio("Casa"),
        opcio("Feina")
    ),
    grup("Menjar",
        grup("Menjar a casa", opcio("Esmorzar"), opcio("Dinar"), opcio("Berenar"), opcio("Sopar")),
        grup("Menjar fora de casa",
            grup("Restaurant", opcio("Amb companyia"), opcio("Sola")),
            opcio("Cafeteria"),
            opcio("Per emportar")
        ),
        grup("Beure", opcio("Aigua"), opcio("Cafè"), opcio("Suc"), opcio("Llet"))
    ),
    grup("Emocions",
        opcio("Alegria"), opcio("Tristesa"), opcio("Enuig"), opcio("Por"), opcio("Cansament"), opcio("Nervis"),
        opcio("Tranquil·litat"), opcio("Avorriment"), opcio("Preocupació")
    ),
    grup("Treball",
        grup("Habitatges",
            grup("Lloguer", numero("Preu"), opcio("Visita"), opcio("Contracte"), opcio("Claus")),
            numero("Venda"),
            grup("La meva opinió", opcio("Bon preu"), opcio("Massa car"), opcio("Ho he de pensar"))
        ),
        grup("Clients",
            opcio("Bon dia"), opcio("Esperar"), opcio("Trucar més tard"),
            opcio("No t'he entès"), opcio("Gràcies"), opcio("Adéu")
        )
    ),
    grup("Salut",
        grup("Dolor", opcio("Cap"), opcio("Panxa"), opcio("Esquena"), opcio("Gola"), opcio("Braç"), opcio("Cames")),
        opcio("Metge"),
        opcio("Medicina"),
        opcio("Dormir"),
        opcio("Em trobo malament")
    ),
    grup("Necessitats",
        grup("Ajuda",
            grup("Persiana", opcio("Pujar"), opcio("Baixar")),
            grup("Llum", opcio("Encendre"), opcio("Apagar")),
            grup("Porta", opcio("Obrir"), opcio("Tancar")),
            grup("Finestra", opcio("Obrir"), opcio("Tancar"))
        ),
        opcio("Fred"), opcio("Calor"), opcio("Gana"), opcio("Set"), opcio("Parla més a poc a poc")
    ),
    grup("Comprar",
        grup("Aliments", opcio("Pa"), opcio("Fruita"), opcio("Verdura"), opcio("Llet"), opcio("Carn"), opcio("Peix")),
        opcio("Roba"),
        opcio("Medicines")
    ),
    grup("Oci",
        opcio("Passejar"), opcio("Música"), opcio("Televisió"), opcio("Cinema"), opcio("Llegir"), opcio("Veure amics")
    ),
    grup("Preguntar",
        opcio("Qui"), opcio("Què"), opcio("On"), opcio("Quan"), opcio("Quant"), opcio("Per què")
    ),
    grup("Família",
        grup("Trucar a", opcio("Mare"), opcio("Pare"), opcio("Parella"), opcio("Germans"), opcio("Amics")),
        grup("Veure", opcio("Mare"), opcio("Pare"), opcio("Parella"), opcio("Germans"), opcio("Amics"))
    )
)
