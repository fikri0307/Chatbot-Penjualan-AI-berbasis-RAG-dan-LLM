package com.fikri.chatbotpenjualan.data.repository

import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.model.Kategori
import com.fikri.chatbotpenjualan.data.model.Produk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Implementasi in-memory [ProductRepository] dengan data katalog dari `mockData.ts`.
 */
class MockProductRepository : ProductRepository {

    private val _produkList = MutableStateFlow(MockSeedData.produkList)
    override val produkList: StateFlow<List<Produk>> = _produkList.asStateFlow()

    override fun getKategoriList(): List<Kategori> = MockSeedData.kategoriList

    override suspend fun getProdukById(produkId: String): Produk? =
        _produkList.value.find { it.id == produkId }

    override suspend fun recordPurchase(items: List<CartItem>) {
        if (items.isEmpty()) return
        val qtyByProductId = items.associate { it.produkId to it.qty }
        _produkList.update { current ->
            current.map { prod ->
                val boughtQty = qtyByProductId[prod.id] ?: return@map prod
                prod.copy(
                    stok = (prod.stok - boughtQty).coerceAtLeast(1),
                    terjual = prod.terjual + boughtQty,
                )
            }
        }
    }
}
