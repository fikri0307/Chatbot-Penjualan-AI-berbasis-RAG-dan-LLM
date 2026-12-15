package com.fikri.chatbotpenjualan.data.repository

import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.model.DetailPesananItem
import com.fikri.chatbotpenjualan.data.model.Pesanan
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.model.StatusPesanan
import com.fikri.chatbotpenjualan.data.model.TimelineStep
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Implementasi in-memory [OrderRepository] dengan data pesanan awal dari `mockData.ts`.
 */
class MockOrderRepository(
    private val timeProvider: () -> String = {
        SimpleDateFormat("HH:mm", Locale.forLanguageTag("id-ID")).format(Date())
    },
    private val orderSuffixProvider: () -> Int = { (720..979).random() },
) : OrderRepository {

    private val _pesananList = MutableStateFlow(MockSeedData.initialPesanan)
    override val pesananList: StateFlow<List<Pesanan>> = _pesananList.asStateFlow()

    override suspend fun getPesananList(): List<Pesanan> = _pesananList.value

    override suspend fun getPesananById(orderId: String): Pesanan? =
        _pesananList.value.find { it.id == orderId }

    override suspend fun getLatestPesanan(): Pesanan? = _pesananList.value.firstOrNull()

    override suspend fun createOrder(
        items: List<CartItem>,
        produkSnapshot: List<Produk>,
        userName: String,
        kurir: String,
        ongkir: Long,
        metodePembayaran: String,
    ): Pesanan {
        val produkById = produkSnapshot.associateBy { it.id }
        val itemsDetail = items.mapNotNull { cartItem ->
            val prod = produkById[cartItem.produkId] ?: return@mapNotNull null
            DetailPesananItem(
                produkId = prod.id,
                namaProduk = prod.nama,
                gambar = prod.gambar,
                hargaSatuan = prod.harga,
                qty = cartItem.qty,
                subtotal = prod.harga * cartItem.qty,
            )
        }
        require(itemsDetail.isNotEmpty()) { "Keranjang kosong, tidak dapat membuat pesanan." }

        val subtotal = itemsDetail.sumOf { it.subtotal }
        val diskon = if (subtotal >= PROMO_THRESHOLD) PROMO_DISCOUNT else 0L
        val total = (subtotal + ongkir - diskon).coerceAtLeast(0L)
        val fromChatbot = items.any { it.viaChatbot }
        val timeStr = timeProvider()

        val newOrder = Pesanan(
            id = "ORD-20250518-${orderSuffixProvider()}",
            tanggal = "Hari ini, $timeStr",
            status = StatusPesanan.Diproses,
            dibuatLewatChatbot = fromChatbot,
            metodePembayaran = metodePembayaran,
            kurir = kurir,
            alamat = "$userName Putri · Jl. Kemang Raya No. 42, Mampang Prapatan, Jakarta Selatan 12730",
            ongkir = ongkir,
            diskon = diskon,
            total = total,
            items = itemsDetail,
            timeline = listOf(
                TimelineStep(
                    judul = if (fromChatbot) "Pesanan Dibuat lewat Chatbot AI" else "Pesanan Dibuat",
                    waktu = "Hari ini, $timeStr",
                    keterangan = if (fromChatbot) {
                        "Pesanan berhasil dibuat dari rekomendasi asisten AI."
                    } else {
                        "Pesanan diterima oleh sistem toko."
                    },
                    selesai = true,
                ),
                TimelineStep(
                    judul = "Pembayaran Terverifikasi & Sedang Diproses",
                    waktu = "Hari ini, $timeStr",
                    keterangan = "Pembayaran via $metodePembayaran berhasil dikonfirmasi. Gudang sedang mengemas barang.",
                    selesai = true,
                    aktif = true,
                ),
                TimelineStep(
                    judul = "Diserahkan ke Kurir",
                    waktu = "Segera",
                    keterangan = "Menunggu penjemputan mitra $kurir.",
                    selesai = false,
                ),
                TimelineStep(
                    judul = "Pesanan Selesai",
                    waktu = "-",
                    keterangan = "Paket tiba di alamat penerima.",
                    selesai = false,
                ),
            ),
        )

        _pesananList.update { current -> listOf(newOrder) + current }
        return newOrder
    }

    private companion object {
        const val PROMO_THRESHOLD = 400_000L
        const val PROMO_DISCOUNT = 20_000L
    }
}
