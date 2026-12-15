package com.fikri.chatbotpenjualan.data.repository

import com.fikri.chatbotpenjualan.data.formatRupiah
import com.fikri.chatbotpenjualan.data.model.FeedbackPesan
import com.fikri.chatbotpenjualan.data.model.PengirimPesan
import com.fikri.chatbotpenjualan.data.model.Percakapan
import com.fikri.chatbotpenjualan.data.model.PesanChat
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.model.StatusPercakapan
import com.fikri.chatbotpenjualan.data.model.SumberRAG
import com.fikri.chatbotpenjualan.data.model.TipeSumberRAG
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.atomic.AtomicLong

/**
 * Implementasi in-memory [ChatRepository] yang mensimulasikan mesin RAG + LLM
 * berbasis katalog produk, FAQ toko, dan pesanan aktif.
 */
class MockChatRepository(
    private val productRepository: ProductRepository,
    private val orderRepository: OrderRepository,
    private val typingDelayMs: Long = DEFAULT_TYPING_DELAY_MS,
    private val timeProvider: () -> String = {
        SimpleDateFormat("HH:mm", Locale.forLanguageTag("id-ID")).format(Date())
    },
) : ChatRepository {

    private val _percakapanList = MutableStateFlow(MockSeedData.initialPercakapan)
    override val percakapanList: StateFlow<List<Percakapan>> = _percakapanList.asStateFlow()

    private val idCounter = AtomicLong(1L)

    override suspend fun getPercakapanList(): List<Percakapan> = _percakapanList.value

    override suspend fun getPercakapanById(percakapanId: String): Percakapan? =
        _percakapanList.value.find { it.id == percakapanId }

    override fun observePercakapanById(percakapanId: String): Flow<Percakapan?> =
        _percakapanList.map { list -> list.find { it.id == percakapanId } }

    override suspend fun startNewConversation(
        userName: String,
        previousActiveId: String?,
        initialPrompt: String?,
    ): Percakapan {
        val timeStr = timeProvider()
        val currentSize = _percakapanList.value.size
        val newId = "PRC-2025-0${currentSize + 20}"
        val trimmedPrompt = initialPrompt?.trim().orEmpty()

        val newConv = Percakapan(
            id = newId,
            judul = if (trimmedPrompt.isNotEmpty()) {
                trimmedPrompt.take(36)
            } else {
                "Konsultasi Belanja Baru"
            },
            tanggal = "Hari ini, $timeStr",
            waktuTerakhir = timeStr,
            status = StatusPercakapan.Berlangsung,
            pesan = listOf(
                PesanChat(
                    id = "welcome-${idCounter.getAndIncrement()}",
                    pengirim = PengirimPesan.Bot,
                    teks = "Halo $userName! Percakapan baru dimulai. Tanyakan rekomendasi produk, detail spesifikasi, cek stok, atau cara pemesanan ya!",
                    waktu = timeStr,
                    feedback = null,
                ),
            ),
        )

        _percakapanList.update { current ->
            val updatedPrev = current.map { conv ->
                if (previousActiveId != null && conv.id == previousActiveId) {
                    conv.copy(status = StatusPercakapan.Selesai)
                } else {
                    conv
                }
            }
            listOf(newConv) + updatedPrev
        }
        return newConv
    }

    override suspend fun toggleFeedback(
        percakapanId: String,
        pesanId: String,
        vote: FeedbackPesan,
    ) {
        _percakapanList.update { current ->
            current.map { conv ->
                if (conv.id != percakapanId) {
                    conv
                } else {
                    conv.copy(
                        pesan = conv.pesan.map { msg ->
                            if (msg.id == pesanId) {
                                msg.copy(feedback = if (msg.feedback == vote) null else vote)
                            } else {
                                msg
                            }
                        },
                    )
                }
            }
        }
    }

    override fun sendMessageStream(
        percakapanId: String,
        text: String,
        userName: String,
    ): Flow<ChatStreamEvent> = flow {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) {
            emit(ChatStreamEvent.Error("Pesan tidak boleh kosong."))
            return@flow
        }

        val targetExists = _percakapanList.value.any { it.id == percakapanId }
        if (!targetExists) {
            emit(ChatStreamEvent.Error("Percakapan $percakapanId tidak ditemukan."))
            return@flow
        }

        val timeStr = timeProvider()
        val userMsg = PesanChat(
            id = "u-${idCounter.getAndIncrement()}",
            pengirim = PengirimPesan.User,
            teks = trimmed,
            waktu = timeStr,
        )

        _percakapanList.update { current ->
            current.map { conv ->
                if (conv.id != percakapanId) {
                    conv
                } else {
                    val updatedTitle = if (conv.pesan.size <= 1) {
                        trimmed.take(38) + if (trimmed.length > 38) "..." else ""
                    } else {
                        conv.judul
                    }
                    conv.copy(
                        judul = updatedTitle,
                        waktuTerakhir = timeStr,
                        status = StatusPercakapan.Berlangsung,
                        pesan = conv.pesan + userMsg,
                    )
                }
            }
        }

        emit(ChatStreamEvent.UserMessageSaved(userMsg))
        emit(ChatStreamEvent.SearchingContext)

        if (typingDelayMs > 0L) {
            delay(typingDelayMs)
        }

        val replyTime = timeProvider()
        val botMsg = buildRagBotResponse(
            userText = trimmed,
            userName = userName,
            replyTime = replyTime,
        )

        _percakapanList.update { current ->
            current.map { conv ->
                if (conv.id == percakapanId) {
                    conv.copy(
                        waktuTerakhir = replyTime,
                        pesan = conv.pesan + botMsg,
                    )
                } else {
                    conv
                }
            }
        }

        emit(ChatStreamEvent.Completed(botMsg))
    }

    override suspend fun sendMessage(
        percakapanId: String,
        text: String,
        userName: String,
    ): PesanChat {
        var completedMessage: PesanChat? = null
        var errorEvent: ChatStreamEvent.Error? = null

        sendMessageStream(percakapanId, text, userName).collect { event ->
            when (event) {
                is ChatStreamEvent.Completed -> completedMessage = event.botMessage
                is ChatStreamEvent.Error -> errorEvent = event
                is ChatStreamEvent.UserMessageSaved,
                ChatStreamEvent.SearchingContext,
                is ChatStreamEvent.TokenDelta,
                -> Unit
            }
        }

        errorEvent?.let { throw IllegalStateException(it.message, it.cause) }
        return completedMessage
            ?: throw IllegalStateException("Respons asisten tidak diterima.")
    }

    private suspend fun buildRagBotResponse(
        userText: String,
        userName: String,
        replyTime: String,
    ): PesanChat {
        val lower = userText.lowercase(Locale.forLanguageTag("id-ID"))
        val produkList = productRepository.produkList.value
        val msgId = "b-${idCounter.getAndIncrement()}"

        // 1. Specific product matching from catalog
        val matchedProduct = produkList.find { product -> matchesProductQuery(product, lower) }
        if (matchedProduct != null) {
            return PesanChat(
                id = msgId,
                pengirim = PengirimPesan.Bot,
                teks = "${matchedProduct.nama} tersedia dengan harga ${formatRupiah(matchedProduct.harga)} " +
                    "(stok: ${matchedProduct.stok} unit). Keunggulan utamanya: " +
                    "${matchedProduct.keunggulan.joinToString(", ")}, dilengkapi ${matchedProduct.garansi}. " +
                    "Kamu bisa lihat detailnya atau pesan langsung di bawah ini:",
                waktu = replyTime,
                produkId = matchedProduct.id,
                sumberRag = SumberRAG(
                    dokumenId = "${matchedProduct.id}-RAG",
                    judulSumber = "Deskripsi Produk: ${matchedProduct.nama}",
                    tipeSumber = TipeSumberRAG.DeskripsiProduk,
                    kutipan = "${matchedProduct.deskripsi} (${matchedProduct.garansi})",
                    skorKemiripan = 0.95,
                ),
                feedback = null,
            )
        }

        // 2. Quick reply: Cek stok
        if (lower.contains("stok") || lower.contains("tersedia")) {
            val topStock = produkList
                .take(3)
                .joinToString(", ") { "${it.nama} (${it.stok} unit)" }
            return PesanChat(
                id = msgId,
                pengirim = PengirimPesan.Bot,
                teks = "Berdasarkan data gudang real-time saat ini, seluruh produk utama siap dikirim hari ini: " +
                    "$topStock. Sebutkan nama produk jika ingin saya cekkan varian tertentu!",
                waktu = replyTime,
                produkId = produkList.getOrNull(1)?.id,
                sumberRag = MockSeedData.faqRagChunks.getValue("cekStokUmum"),
                feedback = null,
            )
        }

        // 3. Quick reply: Cara pemesanan
        if (lower.contains("cara pesan") || lower.contains("cara pemesanan") || lower.contains("bayar")) {
            return PesanChat(
                id = msgId,
                pengirim = PengirimPesan.Bot,
                teks = "Cara memesan sangat mudah: 1) Pilih tombol \"Pesan\" langsung pada kartu produk di chat ini " +
                    "atau tekan \"+ Keranjang\" di katalog, 2) Periksa alamat & pilih kurir Gratis Ongkir, " +
                    "3) Klik \"Buat Pesanan\" dan selesaikan pembayaran QRIS / Virtual Account.",
                waktu = replyTime,
                sumberRag = MockSeedData.faqRagChunks.getValue("caraPemesanan"),
                feedback = null,
            )
        }

        // 4. Quick reply: Status pesanan
        if (lower.contains("status pesanan") ||
            lower.contains("lacak") ||
            lower.contains("pengiriman") ||
            lower.contains("ord-")
        ) {
            val latestOrder = orderRepository.getLatestPesanan()
            val replyText = if (latestOrder != null) {
                "Pesanan terakhirmu #${latestOrder.id} saat ini berstatus \"${latestOrder.status.label}\" " +
                    "menggunakan ${latestOrder.kurir} dengan total ${formatRupiah(latestOrder.total)}. " +
                    "Kamu dapat memantau timeline lengkapnya di menu Pesanan."
            } else {
                "Saat ini belum ada pesanan aktif. Yuk pilih produk favoritmu dan buat pesanan pertama!"
            }
            return PesanChat(
                id = msgId,
                pengirim = PengirimPesan.Bot,
                teks = replyText,
                waktu = replyTime,
                sumberRag = MockSeedData.faqRagChunks.getValue("statusPesanan"),
                feedback = null,
            )
        }

        // 5. Default / Rekomendasi produk (PRD-004)
        val recommended = produkList.getOrNull(3) ?: produkList.first()
        return PesanChat(
            id = msgId,
            pengirim = PengirimPesan.Bot,
            teks = "Tentu, $userName! Salah satu produk paling direkomendasikan minggu ini adalah " +
                "${recommended.nama} yang sedang promo menjadi ${formatRupiah(recommended.harga)}. " +
                "Layar AMOLED jernih, baterai awet 10 hari, dan garansi resmi 12 bulan.",
            waktu = replyTime,
            produkId = recommended.id,
            sumberRag = SumberRAG(
                dokumenId = "${recommended.id}-REC",
                judulSumber = "Katalog Unggulan: ${recommended.nama}",
                tipeSumber = TipeSumberRAG.DeskripsiProduk,
                kutipan = recommended.deskripsi,
                skorKemiripan = 0.93,
            ),
            feedback = null,
        )
    }

    private fun matchesProductQuery(product: Produk, lowerQuery: String): Boolean {
        val productNameLower = product.nama.lowercase(Locale.forLanguageTag("id-ID"))
        if (lowerQuery.contains(productNameLower)) return true
        val matchesWord = productNameLower.split(" ").any { word ->
            word.length >= 4 && lowerQuery.contains(word)
        }
        if (matchesWord) return true

        return when (product.id) {
            "PRD-001" -> lowerQuery.contains("earbud") || lowerQuery.contains("headphone") || lowerQuery.contains("audio")
            "PRD-002" -> lowerQuery.contains("serum") || lowerQuery.contains("ceramide") || lowerQuery.contains("kulit")
            "PRD-003" -> lowerQuery.contains("tumbler") || lowerQuery.contains("botol") || lowerQuery.contains("kopi")
            "PRD-004" -> lowerQuery.contains("jam") || lowerQuery.contains("smartwatch") || lowerQuery.contains("watch")
            "PRD-005" -> lowerQuery.contains("keyboard") || lowerQuery.contains("ketik")
            "PRD-006" -> lowerQuery.contains("toner") || lowerQuery.contains("mist")
            else -> false
        }
    }

    companion object {
        const val DEFAULT_TYPING_DELAY_MS = 750L
    }
}
