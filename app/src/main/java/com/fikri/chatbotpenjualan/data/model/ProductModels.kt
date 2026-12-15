package com.fikri.chatbotpenjualan.data.model

/**
 * Nada warna pastel untuk ubin kategori pada halaman Beranda.
 */
enum class PastelTone {
    Sky,
    Mint,
    Peach,
    Lavender,
    Yellow,
}

/**
 * Kunci ikon kategori produk pada halaman Beranda.
 */
enum class CategoryIconKey {
    All,
    Audio,
    Skincare,
    Home,
    Desk,
}

/**
 * Kategori produk di katalog SapaMart.
 */
data class Kategori(
    val id: String,
    val nama: String,
    val pastel: PastelTone,
    val iconKey: CategoryIconKey,
)

/**
 * Label promosi pada kartu dan detail produk.
 */
enum class ProdukBadge(val label: String) {
    Terlaris("Terlaris"),
    Promo("Promo"),
}

/**
 * Entitas produk pada katalog SapaMart.
 */
data class Produk(
    val id: String,
    val kategoriId: String,
    val kategoriNama: String,
    val nama: String,
    val harga: Long,
    val hargaCoret: Long? = null,
    val stok: Int,
    val terjual: Int,
    val rating: Double,
    val badge: ProdukBadge? = null,
    val gambar: String,
    val deskripsi: String,
    val keunggulan: List<String>,
    val garansi: String,
)
