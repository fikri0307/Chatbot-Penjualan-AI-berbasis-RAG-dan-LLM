package com.fikri.chatbotpenjualan.data.repository

import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.model.DetailPesananItem
import com.fikri.chatbotpenjualan.data.model.Pesanan
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.model.StatusPesanan
import com.fikri.chatbotpenjualan.data.model.TimelineStep
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class RemoteOrderRepository(
    private val baseUrl: String,
    private val productRepository: ProductRepository? = null,
) : OrderRepository {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val _pesananList = MutableStateFlow<List<Pesanan>>(emptyList())
    override val pesananList: StateFlow<List<Pesanan>> = _pesananList.asStateFlow()

    init {
        scope.launch {
            fetchOrders()
        }
    }

    override suspend fun getPesananList(): List<Pesanan> = fetchOrders()

    override suspend fun getPesananById(orderId: String): Pesanan? {
        if (_pesananList.value.isEmpty()) {
            fetchOrders()
        }
        return _pesananList.value.firstOrNull { it.id == orderId }
    }

    override suspend fun getLatestPesanan(): Pesanan? {
        val list = fetchOrders()
        return list.firstOrNull()
    }

    override suspend fun createOrder(
        items: List<CartItem>,
        produkSnapshot: List<Produk>,
        userName: String,
        kurir: String,
        ongkir: Long,
        metodePembayaran: String,
    ): Pesanan = withContext(Dispatchers.IO) {
        val endpoint = "${baseUrl.trimEnd('/')}/api/orders"
        val conn = (URL(endpoint).openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            setRequestProperty("Content-Type", "application/json; charset=UTF-8")
            setRequestProperty("Accept", "application/json")
            connectTimeout = 15_000
            readTimeout = 20_000
            doOutput = true
        }

        try {
            val itemsJson = JSONArray().apply {
                items.forEach { cartItem ->
                    put(
                        JSONObject().apply {
                            put("product_id", cartItem.produkId.toIntOrNull() ?: 1)
                            put("qty", cartItem.qty)
                        }
                    )
                }
            }

            val payload = JSONObject().apply {
                put("nama_pelanggan", userName.ifBlank { "Pelanggan" })
                put("no_hp", "081234567890")
                put("alamat", "Alamat Pengiriman ($kurir)")
                put("catatan", "Pembayaran: $metodePembayaran | Kurir: $kurir | Ongkir: Rp$ongkir")
                put("items", itemsJson)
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
                throw IllegalStateException("Gagal membuat pesanan (HTTP $code): $body")
            }

            val obj = JSONObject(body)
            val createdOrder = parseOrder(
                obj = obj,
                produkSnapshot = produkSnapshot,
                kurirFallback = kurir,
                ongkirFallback = ongkir,
                metodePembayaranFallback = metodePembayaran,
                viaChatbot = items.any { it.viaChatbot },
            )

            _pesananList.value = listOf(createdOrder) + _pesananList.value

            // Segarkan katalog produk dari server agar stok terbaru langsung tampil
            (productRepository as? RemoteProductRepository)?.fetchProducts()

            createdOrder
        } finally {
            conn.disconnect()
        }
    }

    suspend fun fetchOrders(): List<Pesanan> = withContext(Dispatchers.IO) {
        val endpoint = "${baseUrl.trimEnd('/')}/api/orders"
        val conn = (URL(endpoint).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            setRequestProperty("Accept", "application/json")
            connectTimeout = 10_000
            readTimeout = 15_000
        }

        try {
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val body = BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).use {
                it.readText()
            }

            if (code !in 200..299) {
                return@withContext _pesananList.value
            }

            val array = JSONArray(body)
            val produkSnapshot = productRepository?.produkList?.value.orEmpty()
            val result = buildList {
                for (i in 0 until array.length()) {
                    add(parseOrder(array.getJSONObject(i), produkSnapshot))
                }
            }

            _pesananList.value = result
            result
        } catch (_: Exception) {
            _pesananList.value
        } finally {
            conn.disconnect()
        }
    }

    private fun parseOrder(
        obj: JSONObject,
        produkSnapshot: List<Produk>,
        kurirFallback: String = "Kurir Reguler",
        ongkirFallback: Long = 0L,
        metodePembayaranFallback: String = "QRIS / Transfer",
        viaChatbot: Boolean = false,
    ): Pesanan {
        val id = obj.optInt("id").toString()
        val namaPelanggan = obj.optString("nama_pelanggan", "Pelanggan")
        val alamat = obj.optString("alamat", "-")
        val catatan = obj.optString("catatan", "")
        val totalHarga = obj.optLong("total_harga", 0L)
        val statusRaw = obj.optString("status", "pending").lowercase()
        val createdAtRaw = obj.optString("created_at", "")
        val tanggal = formatTanggal(createdAtRaw)

        val statusEnum = when (statusRaw) {
            "shipped" -> StatusPesanan.Dikirim
            "completed" -> StatusPesanan.Selesai
            else -> StatusPesanan.Diproses
        }

        val itemsArray = obj.optJSONArray("items") ?: JSONArray()
        val detailItems = buildList {
            for (i in 0 until itemsArray.length()) {
                val itemObj = itemsArray.getJSONObject(i)
                val productId = itemObj.optInt("product_id").toString()
                val namaProduk = itemObj.optString("nama_produk", "Produk")
                val hargaSatuan = itemObj.optLong("harga_satuan", 0L)
                val qty = itemObj.optInt("qty", 1)
                val subtotal = itemObj.optLong("subtotal", hargaSatuan * qty)
                val gambarProduk = produkSnapshot.firstOrNull { it.id == productId }?.gambar
                    ?: "https://images.unsplash.com/photo-1559056199-641a0ac8b55e?w=800&q=80"

                add(
                    DetailPesananItem(
                        produkId = productId,
                        namaProduk = namaProduk,
                        gambar = gambarProduk,
                        hargaSatuan = hargaSatuan,
                        qty = qty,
                        subtotal = subtotal,
                    )
                )
            }
        }

        val timeline = listOf(
            TimelineStep(
                judul = "Pesanan Dibuat",
                waktu = tanggal,
                keterangan = if (catatan.isNotBlank()) catatan else "Pesanan berhasil masuk ke server backend.",
                selesai = true,
                aktif = statusEnum == StatusPesanan.Diproses,
            ),
            TimelineStep(
                judul = "Sedang Dikirim",
                waktu = if (statusEnum == StatusPesanan.Dikirim || statusEnum == StatusPesanan.Selesai) "Dalam pengiriman" else "-",
                keterangan = "Pesanan diproses oleh kurir menuju alamat tujuan.",
                selesai = statusEnum == StatusPesanan.Dikirim || statusEnum == StatusPesanan.Selesai,
                aktif = statusEnum == StatusPesanan.Dikirim,
            ),
            TimelineStep(
                judul = "Pesanan Selesai",
                waktu = if (statusEnum == StatusPesanan.Selesai) "Selesai" else "-",
                keterangan = "Pesanan telah diterima oleh $namaPelanggan.",
                selesai = statusEnum == StatusPesanan.Selesai,
                aktif = statusEnum == StatusPesanan.Selesai,
            ),
        )

        return Pesanan(
            id = "ORD-$id",
            tanggal = tanggal,
            status = statusEnum,
            dibuatLewatChatbot = viaChatbot,
            metodePembayaran = metodePembayaranFallback,
            kurir = kurirFallback,
            alamat = "$namaPelanggan · $alamat",
            ongkir = ongkirFallback,
            diskon = 0L,
            total = totalHarga + ongkirFallback,
            items = detailItems,
            timeline = timeline,
        )
    }

    private fun formatTanggal(isoDate: String): String {
        if (isoDate.length < 16) return isoDate.ifBlank { "Baru saja" }
        return "${isoDate.substring(0, 10)}, ${isoDate.substring(11, 16)}"
    }
}