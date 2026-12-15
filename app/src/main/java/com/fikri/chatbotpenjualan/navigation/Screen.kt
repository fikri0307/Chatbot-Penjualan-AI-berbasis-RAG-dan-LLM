package com.fikri.chatbotpenjualan.navigation

/**
 * Daftar 7 rute layar aplikasi SapaMart sesuai `ScreenId` pada desain referensi.
 */
enum class ScreenId(val route: String) {
    Home("home"),
    ProductDetail("product-detail"),
    Chatbot("chatbot"),
    ChatHistory("chat-history"),
    Cart("cart"),
    Orders("orders"),
    Profile("profile"),
    ;

    companion object {
        fun fromRoute(route: String?): ScreenId =
            entries.find { it.route == route } ?: Home

        /**
         * Bottom navigation tampil hanya pada `home`, `chat-history`,
         * `orders` (saat tidak membuka detail pesanan), dan `profile`.
         */
        fun shouldShowBottomNav(
            screen: ScreenId,
            isViewingOrderDetail: Boolean,
        ): Boolean = when (screen) {
            Home, ChatHistory, Profile -> true
            Orders -> !isViewingOrderDetail
            ProductDetail, Chatbot, Cart -> false
        }
    }
}
