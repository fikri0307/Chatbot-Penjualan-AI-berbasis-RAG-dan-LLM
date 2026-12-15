package com.fikri.chatbotpenjualan.data.model

/**
 * Item produk yang berada di dalam keranjang belanja.
 */
data class CartItem(
    val produkId: String,
    val qty: Int,
    val viaChatbot: Boolean = false,
)

/**
 * Rincian satu item produk di dalam pesanan yang telah dibuat.
 */
data class DetailPesananItem(
    val produkId: String,
    val namaProduk: String,
    val gambar: String,
    val hargaSatuan: Long,
    val qty: Int,
    val subtotal: Long,
)

/**
 * Status siklus hidup pesanan.
 */
enum class StatusPesanan(val label: String) {
    Diproses("Diproses"),
    Dikirim("Dikirim"),
    Selesai("Selesai"),
}

/**
 * Satu langkah pada timeline pelacakan status pesanan.
 */
data class TimelineStep(
    val judul: String,
    val waktu: String,
    val keterangan: String,
    val selesai: Boolean,
    val aktif: Boolean = false,
)

/**
 * Entitas pesanan pelanggan beserta item dan riwayat statusnya.
 */
data class Pesanan(
    val id: String,
    val tanggal: String,
    val status: StatusPesanan,
    val dibuatLewatChatbot: Boolean,
    val metodePembayaran: String,
    val kurir: String,
    val alamat: String,
    val ongkir: Long,
    val diskon: Long,
    val total: Long,
    val items: List<DetailPesananItem>,
    val timeline: List<TimelineStep>,
)
