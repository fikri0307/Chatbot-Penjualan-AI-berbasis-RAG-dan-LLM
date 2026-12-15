package com.fikri.chatbotpenjualan.data.repository

import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.model.Kategori
import com.fikri.chatbotpenjualan.data.model.Produk
import kotlinx.coroutines.flow.StateFlow

/**
 * Kontrak akses katalog produk dan kategori SapaMart.
 */
interface ProductRepository {
    val produkList: StateFlow<List<Produk>>

    fun getKategoriList(): List<Kategori>

    suspend fun getProdukById(produkId: String): Produk?

    suspend fun recordPurchase(items: List<CartItem>)
}
