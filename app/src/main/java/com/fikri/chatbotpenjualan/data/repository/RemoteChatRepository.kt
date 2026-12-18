package com.fikri.chatbotpenjualan.data.repository

import com.fikri.chatbotpenjualan.data.model.FeedbackPesan
import com.fikri.chatbotpenjualan.data.model.PengirimPesan
import com.fikri.chatbotpenjualan.data.model.Percakapan
import com.fikri.chatbotpenjualan.data.model.PesanChat
import com.fikri.chatbotpenjualan.data.model.StatusPercakapan
import com.fikri.chatbotpenjualan.data.model.SumberRAG
import com.fikri.chatbotpenjualan.data.model.TipeSumberRAG
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

/**
 * Implementasi ChatRepository yang terhubung langsung ke REST API FastAPI (POST /api/chat).
 *
 * Contoh baseUrl:
 * - Emulator Android Studio: "http://10.0.2.2:8000"
 * - HP fisik (satu Wi-Fi): "http://192.168.1.15:8000"
 */
class RemoteChatRepository(
    private val baseUrl: String,
    private val defaultTopK: Int = 8,
) : ChatRepository {

    private val _percakapanList = MutableStateFlow<List<Percakapan>>(emptyList())
    override val percakapanList: StateFlow<List<Percakapan>> = _percakapanList.asStateFlow()

    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    private fun nowTime(): String = timeFormat.format(Date())
    private fun nowDate(): String = dateFormat.format(Date())

    override suspend fun getPercakapanList(): List<Percakapan> = _percakapanList.value

    override suspend fun getPercakapanById(percakapanId: String): Percakapan? =
        _percakapanList.value.firstOrNull { it.id == percakapanId }

    override fun observePercakapanById(percakapanId: String): Flow<Percakapan?> =
        _percakapanList.map { list -> list.firstOrNull { it.id == percakapanId } }

    override suspend fun startNewConversation(
        userName: String,
        previousActiveId: String?,
        initialPrompt: String?,
    ): Percakapan {
        val updatedOldList = _percakapanList.value.map { conv ->
            if (previousActiveId != null && conv.id == previousActiveId) {
                conv.copy(status = StatusPercakapan.Selesai)
            } else {
                conv
            }
        }

        val newId = "sesi_${UUID.randomUUID().toString().take(8)}"
        val waktuSekarang = nowTime()
        val sapaan = PesanChat(
            id = UUID.randomUUID().toString(),
            pengirim = PengirimPesan.Bot,
            teks = "Halo $userName! Ada produk atau informasi yang ingin ditanyakan?",
            waktu = waktuSekarang,
        )
        val percakapanBaru = Percakapan(
            id = newId,
            judul = initialPrompt?.take(32) ?: "Percakapan Baru",
            tanggal = nowDate(),
            waktuTerakhir = waktuSekarang,
            status = StatusPercakapan.Berlangsung,
            pesan = listOf(sapaan),
        )
        _percakapanList.value = listOf(percakapanBaru) + updatedOldList
        return percakapanBaru
    }

    override suspend fun toggleFeedback(
        percakapanId: String,
        pesanId: String,
        vote: FeedbackPesan,
    ) {
        _percakapanList.value = _percakapanList.value.map { conv ->
            if (conv.id == percakapanId) {
                conv.copy(
                    pesan = conv.pesan.map { item ->
                        if (item.id == pesanId) {
                            val nextVote = if (item.feedback == vote) null else vote
                            item.copy(feedback = nextVote)
                        } else {
                            item
                        }
                    }
                )
            } else {
                conv
            }
        }
    }

    override fun sendMessageStream(
        percakapanId: String,
        text: String,
        userName: String,
    ): Flow<ChatStreamEvent> = flow {
        val userMsg = PesanChat(
            id = UUID.randomUUID().toString(),
            pengirim = PengirimPesan.User,
            teks = text,
            waktu = nowTime(),
        )
        appendMessage(percakapanId, userMsg)
        emit(ChatStreamEvent.UserMessageSaved(userMsg))
        emit(ChatStreamEvent.SearchingContext)

        try {
            val botMsg = callChatApi(sessionId = percakapanId, question = text)
            appendMessage(percakapanId, botMsg)
            emit(ChatStreamEvent.TokenDelta(botMsg.id, botMsg.teks))
            emit(ChatStreamEvent.Completed(botMsg))
        } catch (e: Exception) {
            emit(
                ChatStreamEvent.Error(
                    message = "Gagal menghubungi server: ${e.message ?: "Unknown error"}",
                    cause = e,
                )
            )
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun sendMessage(
        percakapanId: String,
        text: String,
        userName: String,
    ): PesanChat = withContext(Dispatchers.IO) {
        val userMsg = PesanChat(
            id = UUID.randomUUID().toString(),
            pengirim = PengirimPesan.User,
            teks = text,
            waktu = nowTime(),
        )
        appendMessage(percakapanId, userMsg)

        val botMsg = callChatApi(sessionId = percakapanId, question = text)
        appendMessage(percakapanId, botMsg)
        botMsg
    }

    private fun appendMessage(percakapanId: String, pesanBaru: PesanChat) {
        _percakapanList.value = _percakapanList.value.map { conv ->
            if (conv.id == percakapanId) {
                conv.copy(
                    pesan = conv.pesan + pesanBaru,
                    waktuTerakhir = pesanBaru.waktu,
                )
            } else {
                conv
            }
        }
    }

    private fun callChatApi(sessionId: String, question: String): PesanChat {
        val endpoint = "${baseUrl.trimEnd('/')}/api/chat"
        val url = URL(endpoint)
        val conn = (url.openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            setRequestProperty("Content-Type", "application/json; charset=UTF-8")
            setRequestProperty("Accept", "application/json")
            connectTimeout = 15_000
            readTimeout = 30_000
            doOutput = true
        }

        return try {
            val payload = JSONObject().apply {
                put("question", question)
                put("session_id", sessionId)
                put("top_k", defaultTopK)
            }

            OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { writer ->
                writer.write(payload.toString())
                writer.flush()
            }

            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val body = BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use {
                it.readText()
            }

            if (code !in 200..299) {
                throw IllegalStateException("HTTP $code: $body")
            }

            val json = JSONObject(body)
            val jawaban = json.optString("jawaban", "Maaf, tidak ada jawaban dari server.")
            val sumberArray = json.optJSONArray("sumber_chunk")

            var sumberTeratas: SumberRAG? = null
            var produkIdTeratas: String? = null

            if (sumberArray != null && sumberArray.length() > 0) {
                val first = sumberArray.getJSONObject(0)
                val tipeRaw = first.optString("tipe_sumber", "produk")
                val idVektor = first.optString("id_vektor", "-")
                val skor = first.optDouble("skor_similarity", 0.0)
                val idProduk = if (first.isNull("id_produk")) null else first.optInt("id_produk").toString()

                produkIdTeratas = idProduk
                sumberTeratas = SumberRAG(
                    dokumenId = idVektor,
                    judulSumber = if (tipeRaw == "faq") "FAQ Toko" else "Katalog Produk",
                    tipeSumber = if (tipeRaw == "faq") TipeSumberRAG.FaqToko else TipeSumberRAG.DeskripsiProduk,
                    kutipan = "Rujukan ID: $idVektor",
                    skorKemiripan = skor,
                )
            }

            PesanChat(
                id = UUID.randomUUID().toString(),
                pengirim = PengirimPesan.Bot,
                teks = jawaban,
                waktu = nowTime(),
                produkId = produkIdTeratas,
                sumberRag = sumberTeratas,
            )
        } finally {
            conn.disconnect()
        }
    }
}