package com.fikri.chatbotpenjualan.data.repository

import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.model.CategoryIconKey
import com.fikri.chatbotpenjualan.data.model.Kategori
import com.fikri.chatbotpenjualan.data.model.PastelTone
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.model.ProdukBadge
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

class RemoteProductRepository(
    private val baseUrl: String,
) : ProductRepository {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val _produkList = MutableStateFlow<List<Produk>>(emptyList())
    override val produkList: StateFlow<List<Produk>> = _produkList.asStateFlow()

    // Kategori disesuaikan dengan id_kategori di backend CSV (1, 2, 3)
    private val kategoriKopi = listOf(
        Kategori(id = "semua", nama = "Semua", pastel = PastelTone.Sky, iconKey = CategoryIconKey.All),
        Kategori(id = "1", nama = "Biji Kopi", pastel = PastelTone.Mint, iconKey = CategoryIconKey.Home),
        Kategori(id = "2", nama = "Kopi Praktis", pastel = PastelTone.Peach, iconKey = CategoryIconKey.Skincare),
        Kategori(id = "3", nama = "Alat Seduh", pastel = PastelTone.Lavender, iconKey = CategoryIconKey.Desk),
    )

    init {
        // Ambil katalog otomatis saat repository pertama kali dibuat
        scope.launch {
            fetchProducts()
        }
    }

    override fun getKategoriList(): List<Kategori> = kategoriKopi

    override suspend fun getProdukById(produkId: String): Produk? {
        if (_produkList.value.isEmpty()) {
            fetchProducts()
        }
        return _produkList.value.firstOrNull { it.id == produkId }
    }

    override suspend fun recordPurchase(items: List<CartItem>) {
        // Kurangi stok sementara di memori UI setelah checkout
        // (nanti bisa diganti refreshProducts() jika order sudah terhubung ke backend)
        _produkList.value = _produkList.value.map { produk ->
            val bought = items.firstOrNull { it.produkId == produk.id }
            if (bought != null) {
                produk.copy(
                    stok = (produk.stok - bought.qty).coerceAtLeast(0),
                    terjual = produk.terjual + bought.qty,
                )
            } else {
                produk
            }
        }
    }

    suspend fun fetchProducts(): List<Produk> = withContext(Dispatchers.IO) {
        val endpoint = "${baseUrl.trimEnd('/')}/api/products"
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
                return@withContext _produkList.value
            }

            val array = JSONArray(body)
            val result = buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    val id = obj.optInt("id").toString()
                    val kategoriId = obj.optInt("id_kategori", 1).toString()
                    val nama = obj.optString("nama", "Produk")
                    val harga = obj.optLong("harga", 0L)
                    val stok = obj.optInt("stok", 0)
                    val deskripsi = obj.optString("deskripsi", "")

                    val kategoriNama = when (kategoriId) {
                        "1" -> "Biji Kopi"
                        "2" -> "Kopi Praktis"
                        "3" -> "Alat Seduh"
                        else -> "Lainnya"
                    }

                    add(
                        Produk(
                            id = id,
                            kategoriId = kategoriId,
                            kategoriNama = kategoriNama,
                            nama = nama,
                            harga = harga,
                            stok = stok,
                            terjual = 0,
                            rating = 4.9,
                            badge = if (stok > 0) ProdukBadge.Terlaris else null,
                            gambar = defaultImageForCategory(kategoriId),
                            deskripsi = deskripsi,
                            keunggulan = listOf(kategoriNama, if (stok > 0) "Siap Kirim" else "Stok Habis"),
                            garansi = "Jaminan Produk Segar & Original",
                        )
                    )
                }
            }

            _produkList.value = result
            result
        } catch (_: Exception) {
            _produkList.value
        } finally {
            conn.disconnect()
        }
    }

    private fun defaultImageForCategory(kategoriId: String): String = when (kategoriId) {
        "1" -> "https://images.unsplash.com/photo-1559056199-641a0ac8b55e?w=800&q=80"
        "2" -> "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?w=800&q=80"
        "3" -> "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=800&q=80"
        else -> "https://images.unsplash.com/photo-1559056199-641a0ac8b55e?w=800&q=80"
    }
}