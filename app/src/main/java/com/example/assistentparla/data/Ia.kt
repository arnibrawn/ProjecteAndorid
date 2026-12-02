package com.example.assistentparla.data

import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

// Models que provem en ordre si un està saturat
val MODELS = listOf("gemini-3.5-flash-lite", "gemini-3.1-flash-lite", "gemini-3.8-flash")

// Prova els models fins que un respon
fun demanaFrase(paraules: List<String>, esPregunta: Boolean): String {
    var ultimError = ""
    for (model in MODELS) {
        try {
            return demanaFraseAmbModel(model, paraules, esPregunta)
        } catch (e: Exception) {
            ultimError = e.message ?: ""
        }
    }
    throw Exception(ultimError)
}

// Envia les paraules a Gemini i retorna la frase
fun demanaFraseAmbModel(model: String, paraules: List<String>, esPregunta: Boolean): String {
    // Text que li enviem a la IA
    val tipus = if (esPregunta) "una pregunta" else "una afirmació"
    val instruccions = "Ets un assistent per a una dona que té dificultats per parlar. " +
        "Ella ha triat aquestes paraules en ordre: ${paraules.joinToString(", ")}. " +
        "Escriu $tipus curta i natural en català, en primera persona, que digui el que ella vol comunicar. " +
        "Respon només amb la frase, sense cometes ni explicacions."

    // Muntem el JSON de la petició
    val part = JSONObject().put("text", instruccions)
    val content = JSONObject().put("parts", JSONArray().put(part))
    // Que pensi poc perquè respongui més ràpid
    val config = JSONObject().put("thinkingConfig", JSONObject().put("thinkingLevel", "LOW"))
    val cos = JSONObject()
        .put("contents", JSONArray().put(content))
        .put("generationConfig", config)

    // Fem la petició POST amb la clau
    val url = URL("https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent")
    val connexio = url.openConnection() as HttpURLConnection
    connexio.requestMethod = "POST"
    // Si triga massa passem al següent model
    connexio.connectTimeout = 4000
    connexio.readTimeout = 8000
    connexio.setRequestProperty("Content-Type", "application/json")
    connexio.setRequestProperty("x-goog-api-key", CLAU_API)
    connexio.doOutput = true
    connexio.outputStream.write(cos.toString().toByteArray())

    // Si no és 200 hi ha hagut un error
    if (connexio.responseCode != 200) {
        throw Exception("Error ${connexio.responseCode}")
    }

    // Traiem la frase del JSON de resposta
    val resposta = JSONObject(connexio.inputStream.bufferedReader().readText())
    return resposta.getJSONArray("candidates")
        .getJSONObject(0)
        .getJSONObject("content")
        .getJSONArray("parts")
        .getJSONObject(0)
        .getString("text")
        .trim()
}
