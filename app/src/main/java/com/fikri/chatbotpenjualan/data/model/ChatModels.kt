package com.fikri.chatbotpenjualan.data.model

/**
 * Jenis dokumen sumber yang dirujuk oleh mesin RAG chatbot.
 */
enum class TipeSumberRAG(val label: String) {
    DeskripsiProduk("Deskripsi Produk"),
    FaqToko("FAQ Toko"),
    KebijakanPesanan("Kebijakan Pesanan"),
}

/**
 * Kutipan sumber RAG untuk transparansi jawaban asisten AI.
 */
data class SumberRAG(
    val dokumenId: String,
    val judulSumber: String,
    val tipeSumber: TipeSumberRAG,
    val kutipan: String,
    val skorKemiripan: Double,
)

/**
 * Pihak pengirim pesan dalam percakapan chatbot.
 */
enum class PengirimPesan {
    User,
    Bot,
}

/**
 * Penilaian pengguna terhadap jawaban asisten AI.
 */
enum class FeedbackPesan {
    Up,
    Down,
}

/**
 * Satu item pesan dalam percakapan chatbot.
 */
data class PesanChat(
    val id: String,
    val pengirim: PengirimPesan,
    val teks: String,
    val waktu: String,
    val produkId: String? = null,
    val sumberRag: SumberRAG? = null,
    val feedback: FeedbackPesan? = null,
)

/**
 * Status sesi percakapan chatbot.
 */
enum class StatusPercakapan(val label: String) {
    Berlangsung("Berlangsung"),
    Selesai("Selesai"),
}

/**
 * Sesi percakapan antara pengguna dan asisten belanja AI.
 */
data class Percakapan(
    val id: String,
    val judul: String,
    val tanggal: String,
    val waktuTerakhir: String,
    val status: StatusPercakapan,
    val pesan: List<PesanChat>,
)
