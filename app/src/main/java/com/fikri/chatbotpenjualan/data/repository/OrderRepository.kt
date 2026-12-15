package com.fikri.chatbotpenjualan.data.repository

import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.model.Pesanan
import com.fikri.chatbotpenjualan.data.model.Produk
import kotlinx.coroutines.flow.StateFlow

/**
 * Kontrak pengelolaan riwayat dan pembuatan pesanan.
 */
interface OrderRepository {
    val pesananList: StateFlow<List<Pesanan>>

    suspend fun getPesananList(): List<Pesanan>

    suspend fun getPesananById(orderId: String): Pesanan?

    suspend fun getLatestPesanan(): Pesanan?

    suspend fun createOrder(
        items: List<CartItem>,
        produkSnapshot: List<Produk>,
        userName: String,
        kurir: String,
        ongkir: Long,
        metodePembayaran: String,
    ): Pesanan
}
