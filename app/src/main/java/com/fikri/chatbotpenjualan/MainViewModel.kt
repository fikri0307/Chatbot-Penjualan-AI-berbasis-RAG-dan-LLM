package com.fikri.chatbotpenjualan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.model.Kategori
import com.fikri.chatbotpenjualan.data.model.Pesanan
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.model.StatusPesanan
import com.fikri.chatbotpenjualan.data.repository.AppContainer
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import com.fikri.chatbotpenjualan.data.repository.OrderRepository
import com.fikri.chatbotpenjualan.data.repository.ProductRepository
import com.fikri.chatbotpenjualan.navigation.ScreenId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

/**
 * Nilai default global untuk identitas aplikasi dan nama panggilan pengguna.
 */
object AppDefaults {
    const val APP_NAME = "SapaMart"
    const val USER_NAME = "Nadia"
}

/**
 * State global aplikasi SapaMart yang dicerminkan dari `App.tsx`.
 */
data class AppUiState(
    val appName: String = AppDefaults.APP_NAME,
    val userName: String = AppDefaults.USER_NAME,
    val activeScreen: ScreenId = ScreenId.Home,
    val previousScreen: ScreenId = ScreenId.Home,
    val kategoriList: List<Kategori> = MockSeedData.kategoriList,
    val produkList: List<Produk> = MockSeedData.produkList,
    val selectedKategoriId: String = "semua",
    val homeSearchQuery: String = "",
    val selectedProdukId: String = "",
    val cart: List<CartItem> = emptyList(),
    val createdOrderSuccess: Pesanan? = null,
    val pesananList: List<Pesanan> = MockSeedData.initialPesanan,
    val selectedOrderDetail: Pesanan? = null,
    val aiMemoryEnabled: Boolean = true,
) {
    val selectedProduk: Produk
        get() = produkList.find { it.id == selectedProdukId }
            ?: produkList.firstOrNull()
            ?: MockSeedData.produkList.first()

    val totalCartCount: Int
        get() = cart.sumOf { it.qty }

    val activeOrderCount: Int
        get() = pesananList.count { it.status != StatusPesanan.Selesai }

    val showBottomNav: Boolean
        get() = ScreenId.shouldShowBottomNav(
            screen = activeScreen,
            isViewingOrderDetail = selectedOrderDetail != null,
        )

    val filteredProduk: List<Produk>
        get() {
            val query = homeSearchQuery.trim().lowercase(Locale.forLanguageTag("id-ID"))
            return produkList.filter { item ->
                val matchesCategory = selectedKategoriId == "semua" || item.kategoriId == selectedKategoriId
                val matchesQuery = query.isEmpty() ||
                    item.nama.lowercase(Locale.forLanguageTag("id-ID")).contains(query) ||
                    item.kategoriNama.lowercase(Locale.forLanguageTag("id-ID")).contains(query) ||
                    item.deskripsi.lowercase(Locale.forLanguageTag("id-ID")).contains(query)
                matchesCategory && matchesQuery
            }
        }
}

/**
 * ViewModel pusat untuk alur navigasi, keranjang, checkout, pesanan, percakapan AI, dan profil.
 */
class MainViewModel(
    private val productRepository: ProductRepository = AppContainer.productRepository,
    private val orderRepository: OrderRepository = AppContainer.orderRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AppUiState(
            kategoriList = productRepository.getKategoriList(),
            produkList = productRepository.produkList.value,
            pesananList = orderRepository.pesananList.value,
        ),
    )
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    init {
        productRepository.produkList
            .onEach { list -> _uiState.update { it.copy(produkList = list) } }
            .launchIn(viewModelScope)

        orderRepository.pesananList
            .onEach { list -> _uiState.update { it.copy(pesananList = list) } }
            .launchIn(viewModelScope)
    }

    fun navigateTo(next: ScreenId) {
        _uiState.update { current ->
            current.copy(
                previousScreen = if (next != current.activeScreen) current.activeScreen else current.previousScreen,
                createdOrderSuccess = if (next != ScreenId.Cart) null else current.createdOrderSuccess,
                selectedOrderDetail = if (next != ScreenId.Orders) null else current.selectedOrderDetail,
                activeScreen = next,
            )
        }
    }

    fun navigateBackFromProductDetail() {
        val target = if (_uiState.value.previousScreen == ScreenId.Chatbot) {
            ScreenId.Chatbot
        } else {
            ScreenId.Home
        }
        navigateTo(target)
    }

    fun selectProduk(produk: Produk) {
        _uiState.update { it.copy(selectedProdukId = produk.id) }
        navigateTo(ScreenId.ProductDetail)
    }

    fun selectHomeKategori(kategoriId: String, toggleIfActive: Boolean = false) {
        _uiState.update { current ->
            val nextId = if (toggleIfActive && current.selectedKategoriId == kategoriId) {
                "semua"
            } else {
                kategoriId
            }
            current.copy(selectedKategoriId = nextId)
        }
    }

    fun updateHomeSearchQuery(query: String) {
        _uiState.update { it.copy(homeSearchQuery = query) }
    }

    fun addToCart(produk: Produk, qty: Int = 1, viaChatbot: Boolean = false) {
        if (qty <= 0) return
        _uiState.update { current ->
            val existing = current.cart.find { it.produkId == produk.id }
            val updatedCart = if (existing != null) {
                current.cart.map { item ->
                    if (item.produkId == produk.id) {
                        item.copy(
                            qty = (item.qty + qty).coerceAtMost(produk.stok),
                            viaChatbot = item.viaChatbot || viaChatbot,
                        )
                    } else {
                        item
                    }
                }
            } else {
                current.cart + CartItem(
                    produkId = produk.id,
                    qty = qty.coerceAtMost(produk.stok),
                    viaChatbot = viaChatbot,
                )
            }
            current.copy(cart = updatedCart)
        }
    }

    fun updateCartQty(produkId: String, delta: Int) {
        _uiState.update { current ->
            val maxStok = current.produkList.find { it.id == produkId }?.stok ?: 99
            val updatedCart = current.cart
                .map { item ->
                    if (item.produkId != produkId) {
                        item
                    } else {
                        item.copy(qty = (item.qty + delta).coerceAtMost(maxStok))
                    }
                }
                .filter { it.qty > 0 }
            current.copy(cart = updatedCart)
        }
    }

    fun removeCartItem(produkId: String) {
        _uiState.update { current ->
            current.copy(cart = current.cart.filterNot { it.produkId == produkId })
        }
    }

    fun orderProductFromChat(produk: Produk) {
        addToCart(produk = produk, qty = 1, viaChatbot = true)
        navigateTo(ScreenId.Cart)
    }

    fun createOrder(kurir: String, ongkir: Long, metodePembayaran: String) {
        val state = _uiState.value
        if (state.cart.isEmpty()) return

        viewModelScope.launch {
            try {
                val newOrder = orderRepository.createOrder(
                    items = state.cart,
                    produkSnapshot = state.produkList,
                    userName = state.userName,
                    kurir = kurir,
                    ongkir = ongkir,
                    metodePembayaran = metodePembayaran,
                )
                _uiState.update {
                    it.copy(
                        cart = emptyList(),
                        createdOrderSuccess = newOrder,
                    )
                }
            } catch (e: Exception) {
                android.util.Log.e("ORDER_ERROR", "Gagal createOrder", e)
            }
        }
    }
    fun viewCreatedOrder(order: Pesanan) {
        _uiState.update { current ->
            current.copy(
                previousScreen = current.activeScreen,
                createdOrderSuccess = null,
                selectedOrderDetail = order,
                activeScreen = ScreenId.Orders,
            )
        }
    }

    fun continueShopping() {
        _uiState.update { it.copy(createdOrderSuccess = null) }
        navigateTo(ScreenId.Home)
    }

    fun selectOrderDetail(order: Pesanan?) {
        _uiState.update { it.copy(selectedOrderDetail = order) }
    }

    fun updateProfile(nextAppName: String, nextUserName: String) {
        _uiState.update {
            it.copy(
                appName = nextAppName.trim().ifEmpty { AppDefaults.APP_NAME },
                userName = nextUserName.trim().ifEmpty { AppDefaults.USER_NAME },
            )
        }
    }

    fun toggleAiMemory() {
        _uiState.update { it.copy(aiMemoryEnabled = !it.aiMemoryEnabled) }
    }

    companion object {
        fun provideFactory(
            productRepository: ProductRepository = AppContainer.productRepository,
            orderRepository: OrderRepository = AppContainer.orderRepository,
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                require(modelClass.isAssignableFrom(MainViewModel::class.java)) {
                    "Unknown ViewModel class: ${modelClass.name}"
                }
                return MainViewModel(
                    productRepository = productRepository,
                    orderRepository = orderRepository,
                ) as T
            }
        }
    }
}
