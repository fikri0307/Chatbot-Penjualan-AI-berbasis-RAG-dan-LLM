package com.fikri.chatbotpenjualan.data

import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.model.FeedbackPesan
import com.fikri.chatbotpenjualan.data.model.PengirimPesan
import com.fikri.chatbotpenjualan.data.model.StatusPercakapan
import com.fikri.chatbotpenjualan.data.model.StatusPesanan
import com.fikri.chatbotpenjualan.data.repository.ChatStreamEvent
import com.fikri.chatbotpenjualan.data.repository.MockChatRepository
import com.fikri.chatbotpenjualan.data.repository.MockOrderRepository
import com.fikri.chatbotpenjualan.data.repository.MockProductRepository
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MockRepositoriesTest {

    @Test
    fun productRepository_loadsSeedAndUpdatesStockOnPurchase() = runBlocking {
        val productRepo = MockProductRepository()
        assertEquals(5, productRepo.getKategoriList().size)
        assertEquals(6, productRepo.produkList.value.size)

        val initialProduct = productRepo.getProdukById("PRD-004")
        assertNotNull(initialProduct)
        assertEquals(9, initialProduct!!.stok)

        // Purchase 20 exceeds 9, should clamp stock at 1 and increment terjual by 20
        productRepo.recordPurchase(listOf(CartItem(produkId = "PRD-004", qty = 20)))
        val updated = productRepo.getProdukById("PRD-004")!!
        assertEquals(1, updated.stok)
        assertEquals(initialProduct.terjual + 20, updated.terjual)
    }

    @Test
    fun orderRepository_calculatesDiscountAndChatbotTimeline() = runBlocking {
        val productRepo = MockProductRepository()
        val orderRepo = MockOrderRepository(timeProvider = { "12:30" }, orderSuffixProvider = { 888 })

        assertEquals(3, orderRepo.getPesananList().size)

        val created = orderRepo.createOrder(
            items = listOf(CartItem(produkId = "PRD-001", qty = 1, viaChatbot = true)),
            produkSnapshot = productRepo.produkList.value,
            userName = "Nadia",
            kurir = "SapaExpress Reguler (Gratis Ongkir)",
            ongkir = 0L,
            metodePembayaran = "QRIS Instan",
        )

        assertEquals("ORD-20250518-888", created.id)
        assertEquals(StatusPesanan.Diproses, created.status)
        assertTrue(created.dibuatLewatChatbot)
        assertEquals(20_000L, created.diskon)
        assertEquals(409_000L, created.total)
        assertEquals("Pesanan Dibuat lewat Chatbot AI", created.timeline.first().judul)
        assertEquals(created, orderRepo.getPesananById(created.id))
        assertEquals(created, orderRepo.getLatestPesanan())
    }

    @Test
    fun chatRepository_streamsAndSupportsLookupAndNewConversation() = runBlocking {
        val productRepo = MockProductRepository()
        val orderRepo = MockOrderRepository()
        val chatRepo = MockChatRepository(
            productRepository = productRepo,
            orderRepository = orderRepo,
            typingDelayMs = 0L,
            timeProvider = { "10:30" },
        )

        assertEquals(3, chatRepo.getPercakapanList().size)
        val initialConv = chatRepo.getPercakapanById("PRC-2025-019")
        assertNotNull(initialConv)
        assertEquals(3, initialConv!!.pesan.size)

        // Streaming flow emits UserMessageSaved -> SearchingContext -> Completed
        val events = chatRepo.sendMessageStream("PRC-2025-019", "Cek stok", "Nadia").toList()
        assertEquals(3, events.size)
        assertTrue(events[0] is ChatStreamEvent.UserMessageSaved)
        assertTrue(events[1] is ChatStreamEvent.SearchingContext)
        val completed = events[2] as ChatStreamEvent.Completed
        assertEquals(PengirimPesan.Bot, completed.botMessage.pengirim)
        assertEquals("PRD-002", completed.botMessage.produkId)
        assertNotNull(completed.botMessage.sumberRag)

        // Feedback toggle
        chatRepo.toggleFeedback("PRC-2025-019", completed.botMessage.id, FeedbackPesan.Up)
        val afterUp = chatRepo.getPercakapanById("PRC-2025-019")!!.pesan.last()
        assertEquals(FeedbackPesan.Up, afterUp.feedback)

        chatRepo.toggleFeedback("PRC-2025-019", completed.botMessage.id, FeedbackPesan.Up)
        val afterReset = chatRepo.getPercakapanById("PRC-2025-019")!!.pesan.last()
        assertNull(afterReset.feedback)

        // Start new conversation marks previous as Selesai and supports suspend sendMessage
        val newConv = chatRepo.startNewConversation(
            userName = "Nadia",
            previousActiveId = "PRC-2025-019",
        )
        assertEquals(StatusPercakapan.Selesai, chatRepo.getPercakapanById("PRC-2025-019")!!.status)
        assertEquals(StatusPercakapan.Berlangsung, newConv.status)

        val reply = chatRepo.sendMessage(newConv.id, "Rekomendasi smartwatch", "Nadia")
        assertEquals("PRD-004", reply.produkId)
        assertFalse(chatRepo.getPercakapanById(newConv.id)!!.judul == "Konsultasi Belanja Baru")
    }
}
