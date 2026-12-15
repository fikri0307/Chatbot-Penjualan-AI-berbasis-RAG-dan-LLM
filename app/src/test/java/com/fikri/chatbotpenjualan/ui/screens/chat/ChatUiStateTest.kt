package com.fikri.chatbotpenjualan.ui.screens.chat

import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.repository.MockChatRepository
import com.fikri.chatbotpenjualan.data.repository.MockOrderRepository
import com.fikri.chatbotpenjualan.data.repository.MockProductRepository
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ChatUiStateTest {

    @Test
    fun chatUiState_filtersByStatusQueryAndEmptyPreview() {
        val initial = ChatUiState(
            percakapanList = MockSeedData.initialPercakapan,
            activePercakapanId = MockSeedData.initialPercakapan.first().id,
        )
        assertEquals(3, initial.filteredPercakapan.size)

        val ongoing = initial.copy(historyFilter = ChatHistoryFilter.Berlangsung)
        assertEquals(1, ongoing.filteredPercakapan.size)
        assertEquals("PRC-2025-019", ongoing.filteredPercakapan.first().id)

        val forcedEmpty = initial.copy(historyFilter = ChatHistoryFilter.Kosong)
        assertTrue(forcedEmpty.filteredPercakapan.isEmpty())

        val queryMatch = initial.copy(historyQuery = "kulit sensitif")
        assertEquals(1, queryMatch.filteredPercakapan.size)
        assertEquals("PRC-2025-014", queryMatch.filteredPercakapan.first().id)
    }

    @Test
    fun chatbotOrderFlow_createsChatbotOrderAndReflectsInOrderStatusReply() = runBlocking {
        val productRepo = MockProductRepository()
        val orderRepo = MockOrderRepository(timeProvider = { "14:00" }, orderSuffixProvider = { 901 })
        val chatRepo = MockChatRepository(
            productRepository = productRepo,
            orderRepository = orderRepo,
            typingDelayMs = 0L,
        )

        val product = productRepo.getProdukById("PRD-001")!!
        val createdOrder = orderRepo.createOrder(
            items = listOf(CartItem(produkId = product.id, qty = 1, viaChatbot = true)),
            produkSnapshot = productRepo.produkList.value,
            userName = "Nadia",
            kurir = "SapaExpress Reguler (Gratis Ongkir)",
            ongkir = 0L,
            metodePembayaran = "QRIS Instan",
        )
        assertTrue(createdOrder.dibuatLewatChatbot)

        val statusReply = chatRepo.sendMessage("PRC-2025-019", "Status pesanan", "Nadia")
        assertTrue(statusReply.teks.contains(createdOrder.id))
    }
}
