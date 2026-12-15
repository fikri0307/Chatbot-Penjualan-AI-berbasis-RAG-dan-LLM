package com.fikri.chatbotpenjualan.data.repository

/**
 * Kontainer dependensi tunggal untuk menjaga konsistensi data mock in-memory
 * lintas ViewModel (`MainViewModel` dan `ChatViewModel`).
 */
object AppContainer {
    val productRepository: ProductRepository by lazy { MockProductRepository() }
    val orderRepository: OrderRepository by lazy { MockOrderRepository() }
    val chatRepository: ChatRepository by lazy {
        MockChatRepository(
            productRepository = productRepository,
            orderRepository = orderRepository,
        )
    }
}
