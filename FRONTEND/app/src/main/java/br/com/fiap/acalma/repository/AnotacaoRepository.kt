package br.com.fiap.mindtek.repository

import br.com.fiap.mindtek.model.Anotacao
import br.com.fiap.mindtek.network.NetworkConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class AnotacaoRepository {

    suspend fun enviar(anotacao: Anotacao): Boolean = withContext(Dispatchers.IO) {
        val url = URL("${NetworkConfig.getAnotacoesBaseUrl()}anotacoes")
        val connection = url.openConnection() as HttpURLConnection
        connection.requestMethod = "POST"
        connection.setRequestProperty("Content-Type", "application/json")
        connection.doOutput = true

        val json = JSONObject().apply {
            put("mensagem", anotacao.mensagem)
            put("anonimo", anotacao.anonimo)
        }

        connection.outputStream.use {
            it.write(json.toString().toByteArray())
        }

        return@withContext connection.responseCode == HttpURLConnection.HTTP_CREATED
    }
}
