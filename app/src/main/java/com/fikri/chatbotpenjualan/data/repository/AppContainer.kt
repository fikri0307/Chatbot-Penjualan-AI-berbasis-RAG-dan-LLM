package com.fikri.chatbotpenjualan.data.repository

object AppContainer {
    private const val BASE_URL = "http://192.168.137.1:8000"

    val productRepository: ProductRepository by lazy {
        RemoteProductRepository(baseUrl = BASE_URL)
    }
    val orderRepository: OrderRepository by lazy {
        RemoteOrderRepository(
            baseUrl = BASE_URL,
            productRepository = productRepository,
        )
    }
    val chatRepository: ChatRepository by lazy {
        RemoteChatRepository(baseUrl = BASE_URL)
    }
}