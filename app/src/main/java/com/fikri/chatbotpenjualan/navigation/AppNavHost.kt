package com.fikri.chatbotpenjualan.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fikri.chatbotpenjualan.AppUiState
import com.fikri.chatbotpenjualan.MainViewModel
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.data.model.FeedbackPesan
import com.fikri.chatbotpenjualan.data.model.Pesanan
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.repository.AppContainer
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import com.fikri.chatbotpenjualan.ui.components.FloatingBottomNav
import com.fikri.chatbotpenjualan.ui.screens.cart.CartCheckoutScreen
import com.fikri.chatbotpenjualan.ui.screens.chat.ChatHistoryFilter
import com.fikri.chatbotpenjualan.ui.screens.chat.ChatUiState
import com.fikri.chatbotpenjualan.ui.screens.chat.ChatViewModel
import com.fikri.chatbotpenjualan.ui.screens.chat.ChatbotScreen
import com.fikri.chatbotpenjualan.ui.screens.detail.ProductDetailScreen
import com.fikri.chatbotpenjualan.ui.screens.history.ChatHistoryScreen
import com.fikri.chatbotpenjualan.ui.screens.home.HomeScreen
import com.fikri.chatbotpenjualan.ui.screens.orders.OrderHistoryScreen
import com.fikri.chatbotpenjualan.ui.screens.profile.ProfileScreen
import com.fikri.chatbotpenjualan.ui.theme.SapaMartGradients
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme

/**
 * Host navigasi utama SapaMart yang menghubungkan [MainViewModel] ke 7 rute layar.
 */
@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = viewModel(factory = MainViewModel.provideFactory()),
    chatViewModel: ChatViewModel = viewModel(
        factory = ChatViewModel.provideFactory(AppContainer.chatRepository),
    ),
    navController: NavHostController = rememberNavController(),
) {
    val uiState by viewModel.uiState.collectAsState()
    val chatUiState by chatViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.activeScreen) {
        val targetRoute = uiState.activeScreen.route
        if (navController.currentDestination?.route != targetRoute) {
            navController.navigate(targetRoute) {
                popUpTo(ScreenId.Home.route) { inclusive = false }
                launchSingleTop = true
            }
        }
    }

    AppNavHostContent(
        uiState = uiState,
        chatUiState = chatUiState,
        navController = navController,
        onNavigate = viewModel::navigateTo,
        onSelectHomeKategori = viewModel::selectHomeKategori,
        onHomeSearchQueryChange = viewModel::updateHomeSearchQuery,
        onSelectProduk = viewModel::selectProduk,
        onAddToCart = { produk, qty -> viewModel.addToCart(produk, qty = qty, viaChatbot = false) },
        onUpdateCartQty = viewModel::updateCartQty,
        onRemoveCartItem = viewModel::removeCartItem,
        onCreateOrder = viewModel::createOrder,
        onViewCreatedOrder = viewModel::viewCreatedOrder,
        onContinueShopping = viewModel::continueShopping,
        onStartChat = { initialQuestion ->
            viewModel.navigateTo(ScreenId.Chatbot)
            val trimmed = initialQuestion?.trim().orEmpty()
            if (trimmed.isNotEmpty()) {
                chatViewModel.sendMessage(trimmed, uiState.userName)
            }
        },
        onNewConversation = {
            chatViewModel.startNewConversation(uiState.userName)
            viewModel.navigateTo(ScreenId.Chatbot)
        },
        onSendMessageInChat = { text -> chatViewModel.sendMessage(text, uiState.userName) },
        onChatFeedback = chatViewModel::toggleFeedback,
        onToggleRag = chatViewModel::toggleRag,
        onSelectPercakapan = { id ->
            chatViewModel.selectPercakapan(id)
            viewModel.navigateTo(ScreenId.Chatbot)
        },
        onHistoryQueryChange = chatViewModel::updateHistoryQuery,
        onHistoryFilterChange = chatViewModel::selectHistoryFilter,
        onOrderProductFromChat = viewModel::orderProductFromChat,
        onNavigateBackFromProductDetail = viewModel::navigateBackFromProductDetail,
        onSelectOrderDetail = viewModel::selectOrderDetail,
        onAskOrderStatusInChat = { prompt ->
            viewModel.selectOrderDetail(null)
            viewModel.navigateTo(ScreenId.Chatbot)
            chatViewModel.sendMessage(
                text = prompt,
                userName = uiState.userName,
            )
        },
        onToggleAiMemory = viewModel::toggleAiMemory,
        onUpdateProfile = viewModel::updateProfile,
        modifier = modifier,
    )
}

@Composable
internal fun AppNavHostContent(
    uiState: AppUiState,
    chatUiState: ChatUiState,
    navController: NavHostController,
    onNavigate: (ScreenId) -> Unit,
    onSelectHomeKategori: (String, Boolean) -> Unit,
    onHomeSearchQueryChange: (String) -> Unit,
    onSelectProduk: (Produk) -> Unit,
    onAddToCart: (Produk, Int) -> Unit,
    onUpdateCartQty: (String, Int) -> Unit,
    onRemoveCartItem: (String) -> Unit,
    onCreateOrder: (String, Long, String) -> Unit,
    onViewCreatedOrder: (Pesanan) -> Unit,
    onContinueShopping: () -> Unit,
    onStartChat: (String?) -> Unit,
    onNewConversation: () -> Unit,
    onSendMessageInChat: (String) -> Unit,
    onChatFeedback: (String, FeedbackPesan) -> Unit,
    onToggleRag: (String) -> Unit,
    onSelectPercakapan: (String) -> Unit,
    onHistoryQueryChange: (String) -> Unit,
    onHistoryFilterChange: (ChatHistoryFilter) -> Unit,
    onOrderProductFromChat: (Produk) -> Unit,
    onNavigateBackFromProductDetail: () -> Unit,
    onSelectOrderDetail: (Pesanan?) -> Unit,
    onAskOrderStatusInChat: (String) -> Unit,
    onToggleAiMemory: () -> Unit,
    onUpdateProfile: (String, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SapaMartGradients.appSkyBg),
    ) {
        NavHost(
            navController = navController,
            startDestination = ScreenId.Home.route,
            enterTransition = { fadeIn(tween(SapaMartMotion.TRANSITION_COLOR_MS)) },
            exitTransition = { fadeOut(tween(SapaMartMotion.TRANSITION_FAST_MS)) },
            modifier = Modifier.fillMaxSize(),
        ) {
            composable(ScreenId.Home.route) {
                HomeScreen(
                    appName = uiState.appName,
                    userName = uiState.userName,
                    kategoriList = uiState.kategoriList,
                    filteredProduk = uiState.filteredProduk,
                    selectedKategoriId = uiState.selectedKategoriId,
                    searchQuery = uiState.homeSearchQuery,
                    cartCount = uiState.totalCartCount,
                    onSelectKategori = onSelectHomeKategori,
                    onSearchQueryChange = onHomeSearchQueryChange,
                    onOpenCart = { onNavigate(ScreenId.Cart) },
                    onSelectProduk = onSelectProduk,
                    onAddToCart = { produk -> onAddToCart(produk, 1) },
                    onStartChat = onStartChat,
                )
            }

            composable(ScreenId.ProductDetail.route) {
                BackHandler(onBack = onNavigateBackFromProductDetail)
                val selectedProduk = uiState.selectedProduk
                val askPrompt = stringResource(R.string.detail_ask_assistant_prompt, selectedProduk.nama)
                ProductDetailScreen(
                    produk = selectedProduk,
                    cartCount = uiState.totalCartCount,
                    onBack = onNavigateBackFromProductDetail,
                    onOpenCart = { onNavigate(ScreenId.Cart) },
                    onAddToCartWithQty = onAddToCart,
                    onAskAssistantAboutProduct = { onStartChat(askPrompt) },
                )
            }

            composable(ScreenId.Chatbot.route) {
                BackHandler { onNavigate(ScreenId.Home) }
                val activePercakapan = chatUiState.activePercakapan
                if (activePercakapan != null) {
                    ChatbotScreen(
                        percakapan = activePercakapan,
                        produkList = uiState.produkList,
                        isTyping = chatUiState.isTyping,
                        openRagIds = chatUiState.openRagIds,
                        onBack = { onNavigate(ScreenId.Home) },
                        onNewConversation = onNewConversation,
                        onSendMessage = onSendMessageInChat,
                        onFeedback = onChatFeedback,
                        onToggleRag = onToggleRag,
                        onViewProduct = onSelectProduk,
                        onOrderProductFromChat = onOrderProductFromChat,
                    )
                }
            }

            composable(ScreenId.ChatHistory.route) {
                BackHandler { onNavigate(ScreenId.Home) }
                ChatHistoryScreen(
                    filteredPercakapan = chatUiState.filteredPercakapan,
                    query = chatUiState.historyQuery,
                    activeFilter = chatUiState.historyFilter,
                    onQueryChange = onHistoryQueryChange,
                    onSelectFilter = onHistoryFilterChange,
                    onSelectPercakapan = onSelectPercakapan,
                    onStartNewChat = onNewConversation,
                )
            }

            composable(ScreenId.Cart.route) {
                BackHandler { onNavigate(ScreenId.Home) }
                CartCheckoutScreen(
                    userName = uiState.userName,
                    cart = uiState.cart,
                    produkList = uiState.produkList,
                    createdOrder = uiState.createdOrderSuccess,
                    onBack = { onNavigate(ScreenId.Home) },
                    onUpdateQty = onUpdateCartQty,
                    onRemoveItem = onRemoveCartItem,
                    onCreateOrder = onCreateOrder,
                    onViewCreatedOrder = onViewCreatedOrder,
                    onContinueShopping = onContinueShopping,
                )
            }

            composable(ScreenId.Orders.route) {
                BackHandler {
                    if (uiState.selectedOrderDetail != null) {
                        onSelectOrderDetail(null)
                    } else {
                        onNavigate(ScreenId.Home)
                    }
                }
                val askOrderPrompt = uiState.selectedOrderDetail?.let {
                    stringResource(R.string.order_detail_ask_shipping_prompt, it.id)
                }.orEmpty()
                OrderHistoryScreen(
                    pesananList = uiState.pesananList,
                    selectedOrder = uiState.selectedOrderDetail,
                    onSelectOrder = onSelectOrderDetail,
                    onAskOrderStatusInChat = {
                        if (askOrderPrompt.isNotEmpty()) {
                            onAskOrderStatusInChat(askOrderPrompt)
                        }
                    },
                )
            }

            composable(ScreenId.Profile.route) {
                BackHandler { onNavigate(ScreenId.Home) }
                ProfileScreen(
                    appName = uiState.appName,
                    userName = uiState.userName,
                    totalOrders = uiState.pesananList.size,
                    totalChats = chatUiState.percakapanList.size,
                    aiMemoryEnabled = uiState.aiMemoryEnabled,
                    onToggleAiMemory = onToggleAiMemory,
                    onUpdateProfile = onUpdateProfile,
                    onOpenChat = { onStartChat(null) },
                )
            }
        }

        AnimatedVisibility(
            visible = uiState.showBottomNav,
            enter = fadeIn(tween(SapaMartMotion.TRANSITION_COLOR_MS)) +
                slideInVertically(tween(SapaMartMotion.TRANSITION_COLOR_MS)) { it / 2 },
            exit = fadeOut(tween(SapaMartMotion.TRANSITION_FAST_MS)) +
                slideOutVertically(tween(SapaMartMotion.TRANSITION_FAST_MS)) { it / 2 },
            modifier = Modifier.align(Alignment.BottomCenter),
        ) {
            FloatingBottomNav(
                activeScreen = uiState.activeScreen,
                onNavigate = onNavigate,
                activeOrderCount = uiState.activeOrderCount,
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun AppNavHostPreview() {
    SapaMartTheme {
        AppNavHostContent(
            uiState = AppUiState(),
            chatUiState = ChatUiState(
                percakapanList = MockSeedData.initialPercakapan,
                activePercakapanId = MockSeedData.initialPercakapan.first().id,
            ),
            navController = rememberNavController(),
            onNavigate = {},
            onSelectHomeKategori = { _, _ -> },
            onHomeSearchQueryChange = {},
            onSelectProduk = {},
            onAddToCart = { _, _ -> },
            onUpdateCartQty = { _, _ -> },
            onRemoveCartItem = {},
            onCreateOrder = { _, _, _ -> },
            onViewCreatedOrder = {},
            onContinueShopping = {},
            onStartChat = {},
            onNewConversation = {},
            onSendMessageInChat = {},
            onChatFeedback = { _, _ -> },
            onToggleRag = {},
            onSelectPercakapan = {},
            onHistoryQueryChange = {},
            onHistoryFilterChange = {},
            onOrderProductFromChat = {},
            onNavigateBackFromProductDetail = {},
            onSelectOrderDetail = {},
            onAskOrderStatusInChat = {},
            onToggleAiMemory = {},
            onUpdateProfile = { _, _ -> },
        )
    }
}
