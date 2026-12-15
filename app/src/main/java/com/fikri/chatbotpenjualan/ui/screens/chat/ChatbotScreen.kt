package com.fikri.chatbotpenjualan.ui.screens.chat

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.StartOffset
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.data.formatRupiah
import com.fikri.chatbotpenjualan.data.model.FeedbackPesan
import com.fikri.chatbotpenjualan.data.model.PengirimPesan
import com.fikri.chatbotpenjualan.data.model.Percakapan
import com.fikri.chatbotpenjualan.data.model.PesanChat
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.model.SumberRAG
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import com.fikri.chatbotpenjualan.ui.components.CompactTouchTarget
import com.fikri.chatbotpenjualan.ui.components.SapaMartIcons
import com.fikri.chatbotpenjualan.ui.illustration.MascotSize
import com.fikri.chatbotpenjualan.ui.illustration.SapaBotMascot
import com.fikri.chatbotpenjualan.ui.theme.BorderBarTop
import com.fikri.chatbotpenjualan.ui.theme.BorderBotBubble
import com.fikri.chatbotpenjualan.ui.theme.BorderButtonSubtle
import com.fikri.chatbotpenjualan.ui.theme.BorderChatHeader
import com.fikri.chatbotpenjualan.ui.theme.BorderInputFocus
import com.fikri.chatbotpenjualan.ui.theme.BorderQuickReply
import com.fikri.chatbotpenjualan.ui.theme.BorderRag
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftTint
import com.fikri.chatbotpenjualan.ui.theme.Error
import com.fikri.chatbotpenjualan.ui.theme.ErrorSoft
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.LowStock
import com.fikri.chatbotpenjualan.ui.theme.Muted
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.PrimaryDark
import com.fikri.chatbotpenjualan.ui.theme.PrimaryDisabled
import com.fikri.chatbotpenjualan.ui.theme.SapaMartCustomShapes
import com.fikri.chatbotpenjualan.ui.theme.SapaMartElevation
import com.fikri.chatbotpenjualan.ui.theme.SapaMartGradients
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartSpacing
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.ShadowBlue
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk
import com.fikri.chatbotpenjualan.ui.theme.StatusSelesaiBg
import com.fikri.chatbotpenjualan.ui.theme.Success
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoftCool
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoftInput
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintCard
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintHover
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintPale
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import com.fikri.chatbotpenjualan.ui.theme.WhiteGlass80
import com.fikri.chatbotpenjualan.ui.theme.WhiteGlass85
import com.fikri.chatbotpenjualan.ui.theme.WhiteGlass95
import kotlinx.coroutines.delay
import java.util.Locale

/**
 * Layar Chatbot AI SapaMart sesuai `ChatbotScreen.tsx`:
 * header status online, stream pesan dengan kartu produk inline (flash "Dipesan" 450 ms),
 * chip RAG collapsible, feedback thumbs up/down, indikator mengetik 3 titik,
 * auto-scroll ke pesan terbaru, dan bar input menempel dengan quick reply.
 */
@Composable
fun ChatbotScreen(
    percakapan: Percakapan,
    produkList: List<Produk>,
    isTyping: Boolean,
    openRagIds: Set<String>,
    onBack: () -> Unit,
    onNewConversation: () -> Unit,
    onSendMessage: (String) -> Unit,
    onFeedback: (pesanId: String, vote: FeedbackPesan) -> Unit,
    onToggleRag: (pesanId: String) -> Unit,
    onViewProduct: (Produk) -> Unit,
    onOrderProductFromChat: (Produk) -> Unit,
    modifier: Modifier = Modifier,
) {
    var inputText by remember { mutableStateOf("") }
    var orderedFlashTarget by remember { mutableStateOf<Pair<String, Produk>?>(null) }

    LaunchedEffect(orderedFlashTarget) {
        val target = orderedFlashTarget ?: return@LaunchedEffect
        delay(SapaMartMotion.INLINE_ORDER_FLASH_MS)
        orderedFlashTarget = null
        onOrderProductFromChat(target.second)
    }

    val listState = rememberLazyListState()
    val totalItems = 1 + percakapan.pesan.size + if (isTyping) 1 else 0
    LaunchedEffect(percakapan.id, percakapan.pesan.size, isTyping) {
        if (totalItems > 0) {
            listState.animateScrollToItem(totalItems - 1)
        }
    }

    val produkById = remember(produkList) { produkList.associateBy { it.id } }

    Column(modifier = modifier.fillMaxSize()) {
        ChatbotHeader(
            onBack = onBack,
            onNewConversation = onNewConversation,
        )

        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(
                horizontal = SapaMartSpacing.chatStreamHorizontal,
                vertical = 14.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(SapaMartSpacing.chatStreamGap),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            item(key = "verified-banner") {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(WhiteGlass80)
                            .border(width = 1.dp, color = BorderSoftTint, shape = CircleShape)
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.chat_verified_banner, percakapan.tanggal),
                            style = SapaMartTextStyles.captionSmall,
                        )
                    }
                }
            }

            items(items = percakapan.pesan, key = { it.id }) { msg ->
                if (msg.pengirim == PengirimPesan.User) {
                    UserChatBubble(message = msg)
                } else {
                    val linkedProduk = msg.produkId?.let { produkById[it] }
                    BotChatBubble(
                        message = msg,
                        linkedProduk = linkedProduk,
                        isRagOpen = msg.id in openRagIds,
                        isOrderFlashing = orderedFlashTarget?.first == msg.id,
                        onToggleRag = { onToggleRag(msg.id) },
                        onFeedback = { vote -> onFeedback(msg.id, vote) },
                        onViewProduct = { prod -> onViewProduct(prod) },
                        onOrderProduct = { prod -> orderedFlashTarget = msg.id to prod },
                    )
                }
            }

            if (isTyping) {
                item(key = "typing-indicator") {
                    TypingIndicatorRow()
                }
            }
        }

        ChatBottomInputBar(
            inputText = inputText,
            isTyping = isTyping,
            onInputChange = { inputText = it },
            onQuickReply = onSendMessage,
            onSubmit = {
                val trimmed = inputText.trim()
                if (trimmed.isNotEmpty() && !isTyping) {
                    onSendMessage(trimmed)
                    inputText = ""
                }
            },
        )
    }
}

@Composable
private fun ChatbotHeader(
    onBack: () -> Unit,
    onNewConversation: () -> Unit,
) {
    val newChatInteraction = remember { MutableInteractionSource() }
    val isNewChatPressed by newChatInteraction.collectIsPressedAsState()
    val newChatScale by animateFloatAsState(
        targetValue = if (isNewChatPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "newChatScale",
    )
    val newChatBg by animateColorAsState(
        targetValue = if (isNewChatPressed) SurfaceTintHover else SurfaceTint,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "newChatBg",
    )

    val backLabel = stringResource(R.string.cd_back)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(WhiteGlass85)
            .statusBarsPadding(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 6.dp, bottom = 10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
            ) {
                CompactTouchTarget(
                    visualWidth = 36.dp,
                    visualHeight = 36.dp,
                    contentDescription = backLabel,
                    onClick = onBack,
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(SurfaceSoftInput),
                    ) {
                        Icon(
                            imageVector = SapaMartIcons.ArrowLeft,
                            contentDescription = null,
                            tint = Ink,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }

                Box(modifier = Modifier.size(40.dp)) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .shadow(
                                elevation = 1.dp,
                                shape = CircleShape,
                                ambientColor = ShadowInk.copy(alpha = 0.08f),
                                spotColor = ShadowInk.copy(alpha = 0.08f),
                            )
                            .clip(CircleShape)
                            .background(SurfaceTint)
                            .border(width = 1.dp, color = SurfaceWhite, shape = CircleShape),
                    ) {
                        SapaBotMascot(size = MascotSize.Sm)
                    }
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(10.dp)
                            .border(width = 2.dp, color = SurfaceWhite, shape = CircleShape)
                            .clip(CircleShape)
                            .background(Success),
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.chat_header_name),
                        style = SapaMartTextStyles.chatHeaderName,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(Success),
                        )
                        Text(
                            text = stringResource(R.string.chat_status_online),
                            style = SapaMartTextStyles.metaMedium,
                            color = Success,
                        )
                        Text(
                            text = stringResource(R.string.chat_status_engine),
                            style = SapaMartTextStyles.captionSmall,
                            maxLines = 1,
                        )
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .graphicsLayer {
                        scaleX = newChatScale
                        scaleY = newChatScale
                    }
                    .clip(SapaMartCustomShapes.buttonSmall)
                    .background(newChatBg)
                    .clickable(
                        interactionSource = newChatInteraction,
                        indication = null,
                        role = Role.Button,
                        onClick = onNewConversation,
                    )
                    .padding(horizontal = 10.dp, vertical = 7.dp),
            ) {
                Icon(
                    imageVector = SapaMartIcons.MessageSquarePlus,
                    contentDescription = null,
                    tint = Primary,
                    modifier = Modifier.size(14.dp),
                )
                Text(
                    text = stringResource(R.string.chat_new_conversation),
                    style = SapaMartTextStyles.metaSemiBold.copy(fontWeight = FontWeight.Bold),
                    color = Primary,
                )
            }
        }
        HorizontalDivider(thickness = 1.dp, color = BorderChatHeader)
    }
}

@Composable
private fun UserChatBubble(message: PesanChat) {
    Column(
        horizontalAlignment = Alignment.End,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .widthIn(max = 286.dp)
                .shadow(
                    elevation = SapaMartElevation.blueGlow,
                    shape = SapaMartCustomShapes.userChatBubble,
                    ambientColor = ShadowBlue.copy(alpha = 0.40f),
                    spotColor = ShadowBlue.copy(alpha = 0.40f),
                )
                .clip(SapaMartCustomShapes.userChatBubble)
                .background(Primary)
                .padding(horizontal = 16.dp, vertical = 10.dp),
        ) {
            Text(
                text = message.teks,
                style = SapaMartTextStyles.chatBubble.copy(color = SurfaceWhite),
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = message.waktu,
            style = SapaMartTextStyles.captionSmall,
            modifier = Modifier.padding(horizontal = 4.dp),
        )
    }
}

@Composable
private fun BotChatBubble(
    message: PesanChat,
    linkedProduk: Produk?,
    isRagOpen: Boolean,
    isOrderFlashing: Boolean,
    onToggleRag: () -> Unit,
    onFeedback: (FeedbackPesan) -> Unit,
    onViewProduct: (Produk) -> Unit,
    onOrderProduct: (Produk) -> Unit,
) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(28.dp)
                .shadow(
                    elevation = 2.dp,
                    shape = CircleShape,
                    ambientColor = ShadowInk.copy(alpha = 0.08f),
                    spotColor = ShadowInk.copy(alpha = 0.08f),
                )
                .clip(CircleShape)
                .background(SurfaceWhite)
                .border(width = 1.dp, color = BorderSoftTint, shape = CircleShape),
        ) {
            SapaBotMascot(size = MascotSize.Xs)
        }

        Column(modifier = Modifier.widthIn(max = 306.dp)) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = SapaMartElevation.soft,
                        shape = SapaMartCustomShapes.botChatBubble,
                        ambientColor = ShadowInk.copy(alpha = 0.08f),
                        spotColor = ShadowInk.copy(alpha = 0.08f),
                    )
                    .clip(SapaMartCustomShapes.botChatBubble)
                    .background(SurfaceWhite)
                    .border(width = 1.dp, color = BorderBotBubble, shape = SapaMartCustomShapes.botChatBubble)
                    .padding(14.dp),
            ) {
                Text(
                    text = message.teks,
                    style = SapaMartTextStyles.botChatBubble.copy(color = Ink),
                )

                if (linkedProduk != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    InlineChatProductCard(
                        produk = linkedProduk,
                        isOrderFlashing = isOrderFlashing,
                        onView = { onViewProduct(linkedProduk) },
                        onOrder = { onOrderProduct(linkedProduk) },
                    )
                }
            }

            if (message.sumberRag != null) {
                Spacer(modifier = Modifier.height(6.dp))
                RagSourceSection(
                    sumberRag = message.sumberRag,
                    isOpen = isRagOpen,
                    onToggle = onToggleRag,
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            BotMessageFooter(
                waktu = message.waktu,
                feedback = message.feedback,
                onFeedback = onFeedback,
            )
        }
    }
}

@Composable
private fun InlineChatProductCard(
    produk: Produk,
    isOrderFlashing: Boolean,
    onView: () -> Unit,
    onOrder: () -> Unit,
) {
    val cardShape = SapaMartCustomShapes.inlineProductCard
    val imageShape = SapaMartCustomShapes.inlineImage
    val placeholderPainter = remember { ColorPainter(SurfaceWhite) }
    val isInPreview = LocalInspectionMode.current

    val viewInteraction = remember { MutableInteractionSource() }
    val isViewPressed by viewInteraction.collectIsPressedAsState()
    val viewScale by animateFloatAsState(
        targetValue = if (isViewPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "inlineViewScale",
    )

    val orderInteraction = remember { MutableInteractionSource() }
    val isOrderPressed by orderInteraction.collectIsPressedAsState()
    val orderScale by animateFloatAsState(
        targetValue = if (isOrderPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "inlineOrderScale",
    )
    val orderBg by animateColorAsState(
        targetValue = when {
            isOrderFlashing -> Success
            isOrderPressed -> PrimaryDark
            else -> Primary
        },
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "inlineOrderBg",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(SurfaceTintCard)
            .border(width = 1.dp, color = SurfaceTintHover, shape = cardShape)
            .padding(10.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(imageShape)
                    .background(SurfaceWhite),
            ) {
                if (isInPreview) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        Icon(
                            imageVector = SapaMartIcons.ShoppingBag,
                            contentDescription = produk.nama,
                            tint = Primary.copy(alpha = 0.35f),
                            modifier = Modifier.size(22.dp),
                        )
                    }
                } else {
                    AsyncImage(
                        model = produk.gambar,
                        contentDescription = produk.nama,
                        contentScale = ContentScale.Crop,
                        placeholder = placeholderPainter,
                        error = placeholderPainter,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = pluralStringResource(R.plurals.chat_inline_stock, produk.stok, produk.stok),
                    style = SapaMartTextStyles.badgeSmall,
                    color = if (produk.stok <= 10) LowStock else Success,
                )
                Text(
                    text = produk.nama,
                    style = SapaMartTextStyles.bodySmallBold,
                    color = Ink,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = formatRupiah(produk.harga),
                    style = SapaMartTextStyles.priceInline,
                    color = Primary,
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            val btnShape = SapaMartCustomShapes.chipSmall
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
                modifier = Modifier
                    .weight(1f)
                    .graphicsLayer {
                        scaleX = viewScale
                        scaleY = viewScale
                    }
                    .clip(btnShape)
                    .background(SurfaceWhite)
                    .border(width = 1.dp, color = BorderButtonSubtle, shape = btnShape)
                    .clickable(
                        interactionSource = viewInteraction,
                        indication = null,
                        role = Role.Button,
                        onClick = onView,
                    )
                    .padding(horizontal = 10.dp, vertical = 7.dp),
            ) {
                Icon(
                    imageVector = SapaMartIcons.Eye,
                    contentDescription = null,
                    tint = Primary,
                    modifier = Modifier.size(14.dp),
                )
                Text(
                    text = stringResource(R.string.chat_inline_view),
                    style = SapaMartTextStyles.label,
                    color = Ink,
                )
            }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .graphicsLayer {
                        scaleX = orderScale
                        scaleY = orderScale
                    }
                    .clip(btnShape)
                    .background(orderBg)
                    .clickable(
                        interactionSource = orderInteraction,
                        indication = null,
                        role = Role.Button,
                        onClick = onOrder,
                    )
                    .padding(horizontal = 10.dp, vertical = 7.dp),
            ) {
                AnimatedContent(
                    targetState = isOrderFlashing,
                    transitionSpec = {
                        (scaleIn(tween(150)) + fadeIn(tween(150)))
                            .togetherWith(scaleOut(tween(120)) + fadeOut(tween(120)))
                    },
                    label = "inlineOrderContent",
                ) { ordered ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = if (ordered) SapaMartIcons.Check else SapaMartIcons.ShoppingBag,
                            contentDescription = null,
                            tint = SurfaceWhite,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = stringResource(
                                if (ordered) R.string.chat_inline_ordered else R.string.chat_inline_order,
                            ),
                            style = SapaMartTextStyles.label.copy(fontWeight = FontWeight.Bold),
                            color = SurfaceWhite,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RagSourceSection(
    sumberRag: SumberRAG,
    isOpen: Boolean,
    onToggle: () -> Unit,
) {
    val scoreFormatted = remember(sumberRag.skorKemiripan) {
        String.format(Locale.US, "%.2f", sumberRag.skorKemiripan)
    }
    val scorePercent = (sumberRag.skorKemiripan * 100).toInt()

    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .clip(CircleShape)
                .background(SurfaceWhite)
                .border(width = 1.dp, color = BorderRag, shape = CircleShape)
                .clickable(role = Role.Button, onClick = onToggle)
                .padding(horizontal = 10.dp, vertical = 4.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.BookOpen,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(12.dp),
            )
            Text(
                text = stringResource(R.string.chat_rag_source_chip),
                style = SapaMartTextStyles.metaSemiBold,
                color = Primary,
            )
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(StatusSelesaiBg)
                    .padding(horizontal = 6.dp, vertical = 1.dp),
            ) {
                Text(
                    text = scoreFormatted,
                    style = SapaMartTextStyles.micro.copy(fontWeight = FontWeight.Bold),
                    color = Success,
                )
            }
            Icon(
                imageVector = if (isOpen) SapaMartIcons.ChevronUp else SapaMartIcons.ChevronDown,
                contentDescription = null,
                tint = Muted,
                modifier = Modifier.size(12.dp),
            )
        }

        AnimatedVisibility(
            visible = isOpen,
            enter = expandVertically(tween(SapaMartMotion.TRANSITION_COLOR_MS)) +
                fadeIn(tween(SapaMartMotion.TRANSITION_COLOR_MS)),
            exit = shrinkVertically(tween(SapaMartMotion.TRANSITION_FAST_MS)) +
                fadeOut(tween(SapaMartMotion.TRANSITION_FAST_MS)),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp)
                    .clip(SapaMartCustomShapes.ragDetailCard)
                    .background(WhiteGlass95)
                    .border(width = 1.dp, color = BorderRag, shape = SapaMartCustomShapes.ragDetailCard)
                    .padding(12.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Box(
                        modifier = Modifier
                            .clip(SapaMartCustomShapes.ragTypeBadge)
                            .background(SurfaceTint)
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                    ) {
                        Text(
                            text = sumberRag.tipeSumber.label,
                            style = SapaMartTextStyles.micro.copy(fontWeight = FontWeight.Bold),
                            color = Primary,
                        )
                    }
                    Text(
                        text = stringResource(R.string.chat_rag_similarity, scorePercent, scoreFormatted),
                        style = SapaMartTextStyles.labelMicro,
                        color = Success,
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = sumberRag.judulSumber,
                    style = SapaMartTextStyles.pillText,
                    color = Ink,
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = stringResource(R.string.chat_rag_quote, sumberRag.kutipan),
                    style = SapaMartTextStyles.bannerBody.copy(fontStyle = FontStyle.Italic),
                    color = Muted,
                )
            }
        }
    }
}

@Composable
private fun BotMessageFooter(
    waktu: String,
    feedback: FeedbackPesan?,
    onFeedback: (FeedbackPesan) -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
    ) {
        Text(
            text = waktu,
            style = SapaMartTextStyles.captionSmall,
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = stringResource(R.string.chat_helpful_label),
                style = SapaMartTextStyles.micro,
                color = Muted,
                modifier = Modifier.padding(end = 2.dp),
            )
            FeedbackCircleButton(
                icon = SapaMartIcons.ThumbsUp,
                description = stringResource(R.string.cd_feedback_up),
                active = feedback == FeedbackPesan.Up,
                activeBg = StatusSelesaiBg,
                activeTint = Success,
                onClick = { onFeedback(FeedbackPesan.Up) },
            )
            FeedbackCircleButton(
                icon = SapaMartIcons.ThumbsDown,
                description = stringResource(R.string.cd_feedback_down),
                active = feedback == FeedbackPesan.Down,
                activeBg = ErrorSoft,
                activeTint = Error,
                onClick = { onFeedback(FeedbackPesan.Down) },
            )
        }
    }
}

@Composable
private fun FeedbackCircleButton(
    icon: ImageVector,
    description: String,
    active: Boolean,
    activeBg: Color,
    activeTint: Color,
    onClick: () -> Unit,
) {
    val bgColor by animateColorAsState(
        targetValue = if (active) activeBg else WhiteGlass80,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "feedbackBg",
    )
    val iconTint by animateColorAsState(
        targetValue = if (active) activeTint else Muted,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "feedbackTint",
    )
    val borderColor by animateColorAsState(
        targetValue = if (active) Color.Transparent else BorderSoftTint,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "feedbackBorder",
    )

    CompactTouchTarget(
        visualWidth = 28.dp,
        visualHeight = 28.dp,
        contentDescription = description,
        onClick = onClick,
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(bgColor)
                .border(width = 1.dp, color = borderColor, shape = CircleShape),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(12.dp),
            )
        }
    }
}

@Composable
private fun TypingIndicatorRow() {
    val infiniteTransition = rememberInfiniteTransition(label = "typingBounce")

    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(28.dp)
                .shadow(
                    elevation = 2.dp,
                    shape = CircleShape,
                    ambientColor = ShadowInk.copy(alpha = 0.08f),
                    spotColor = ShadowInk.copy(alpha = 0.08f),
                )
                .clip(CircleShape)
                .background(SurfaceWhite)
                .border(width = 1.dp, color = BorderSoftTint, shape = CircleShape),
        ) {
            SapaBotMascot(size = MascotSize.Xs)
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .shadow(
                    elevation = SapaMartElevation.soft,
                    shape = SapaMartCustomShapes.typingBubble,
                    ambientColor = ShadowInk.copy(alpha = 0.08f),
                    spotColor = ShadowInk.copy(alpha = 0.08f),
                )
                .clip(SapaMartCustomShapes.typingBubble)
                .background(SurfaceWhite)
                .border(width = 1.dp, color = BorderBotBubble, shape = SapaMartCustomShapes.typingBubble)
                .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                repeat(3) { index ->
                    val startOffsetMs = index * SapaMartMotion.TYPING_DOT_STAGGER_MS
                    val peakMs = (SapaMartMotion.TYPING_BOUNCE_DURATION_MS * 0.4f).toInt()
                    val settleMs = (SapaMartMotion.TYPING_BOUNCE_DURATION_MS * 0.8f).toInt()

                    val dotOffsetDp by infiniteTransition.animateFloat(
                        initialValue = 0f,
                        targetValue = 0f,
                        animationSpec = infiniteRepeatable(
                            animation = keyframes {
                                durationMillis = SapaMartMotion.TYPING_BOUNCE_DURATION_MS
                                0f at 0 using FastOutSlowInEasing
                                SapaMartMotion.TYPING_BOUNCE_PEAK_DP at peakMs using FastOutSlowInEasing
                                0f at settleMs
                                0f at SapaMartMotion.TYPING_BOUNCE_DURATION_MS
                            },
                            repeatMode = RepeatMode.Restart,
                            initialStartOffset = StartOffset(startOffsetMs),
                        ),
                        label = "typingDotOffset$index",
                    )

                    val dotAlpha by infiniteTransition.animateFloat(
                        initialValue = SapaMartMotion.TYPING_MIN_ALPHA,
                        targetValue = SapaMartMotion.TYPING_MIN_ALPHA,
                        animationSpec = infiniteRepeatable(
                            animation = keyframes {
                                durationMillis = SapaMartMotion.TYPING_BOUNCE_DURATION_MS
                                SapaMartMotion.TYPING_MIN_ALPHA at 0 using FastOutSlowInEasing
                                1f at peakMs using FastOutSlowInEasing
                                SapaMartMotion.TYPING_MIN_ALPHA at settleMs
                                SapaMartMotion.TYPING_MIN_ALPHA at SapaMartMotion.TYPING_BOUNCE_DURATION_MS
                            },
                            repeatMode = RepeatMode.Restart,
                            initialStartOffset = StartOffset(startOffsetMs),
                        ),
                        label = "typingDotAlpha$index",
                    )

                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .graphicsLayer {
                                translationY = dotOffsetDp.dp.toPx()
                                alpha = dotAlpha
                            }
                            .clip(CircleShape)
                            .background(Primary),
                    )
                }
            }

            Text(
                text = stringResource(R.string.chat_typing_label),
                style = SapaMartTextStyles.pillText.copy(fontWeight = FontWeight.Medium),
                color = Muted,
            )
        }
    }
}

@Composable
private fun ChatBottomInputBar(
    inputText: String,
    isTyping: Boolean,
    onInputChange: (String) -> Unit,
    onQuickReply: (String) -> Unit,
    onSubmit: () -> Unit,
) {
    val quickReplies = listOf(
        stringResource(R.string.chat_quick_reply_1),
        stringResource(R.string.chat_quick_reply_2),
        stringResource(R.string.chat_quick_reply_3),
        stringResource(R.string.chat_quick_reply_4),
    )

    var isInputFocused by remember { mutableStateOf(false) }
    val inputBg by animateColorAsState(
        targetValue = if (isInputFocused) SurfaceWhite else SurfaceSoftInput,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "chatInputBg",
    )
    val inputBorder by animateColorAsState(
        targetValue = if (isInputFocused) Primary else BorderInputFocus,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "chatInputBorder",
    )

    val canSend = inputText.trim().isNotEmpty() && !isTyping
    val sendInteraction = remember { MutableInteractionSource() }
    val isSendPressed by sendInteraction.collectIsPressedAsState()
    val sendScale by animateFloatAsState(
        targetValue = if (isSendPressed && canSend) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "sendBtnScale",
    )
    val sendBg by animateColorAsState(
        targetValue = when {
            !canSend -> PrimaryDisabled
            isSendPressed -> PrimaryDark
            else -> Primary
        },
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "sendBtnBg",
    )
    val sendLabel = stringResource(R.string.cd_send_message)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(WhiteGlass95),
    ) {
        HorizontalDivider(thickness = 1.dp, color = BorderBarTop)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp, bottom = 16.dp)
                .navigationBarsPadding()
                .imePadding(),
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                items(items = quickReplies, key = { it }) { chip ->
                    val chipInteraction = remember { MutableInteractionSource() }
                    val isChipPressed by chipInteraction.collectIsPressedAsState()
                    val chipScale by animateFloatAsState(
                        targetValue = if (isChipPressed && !isTyping) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
                        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
                        label = "quickChipScale",
                    )

                    Box(
                        modifier = Modifier
                            .graphicsLayer {
                                scaleX = chipScale
                                scaleY = chipScale
                                alpha = if (isTyping) 0.5f else 1f
                            }
                            .clip(CircleShape)
                            .background(SurfaceTintPale)
                            .border(width = 1.dp, color = BorderQuickReply, shape = CircleShape)
                            .clickable(
                                interactionSource = chipInteraction,
                                indication = null,
                                enabled = !isTyping,
                                role = Role.Button,
                                onClick = { onQuickReply(chip) },
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                    ) {
                        Text(
                            text = chip,
                            style = SapaMartTextStyles.pillText,
                            color = Primary,
                            maxLines = 1,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
            ) {
                Box(
                    contentAlignment = Alignment.CenterStart,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .clip(CircleShape)
                        .background(inputBg)
                        .border(width = 1.dp, color = inputBorder, shape = CircleShape)
                        .padding(horizontal = 16.dp),
                ) {
                    BasicTextField(
                        value = inputText,
                        onValueChange = onInputChange,
                        singleLine = true,
                        textStyle = SapaMartTextStyles.body,
                        cursorBrush = SolidColor(Primary),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = { onSubmit() }),
                        decorationBox = { innerTextField ->
                            Box(contentAlignment = Alignment.CenterStart) {
                                if (inputText.isEmpty()) {
                                    Text(
                                        text = stringResource(R.string.chat_input_placeholder),
                                        style = SapaMartTextStyles.body.copy(color = Muted),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                innerTextField()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .onFocusChanged { isInputFocused = it.isFocused },
                    )
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .defaultMinSize(minHeight = SapaMartSpacing.minTouchTarget)
                        .graphicsLayer {
                            scaleX = sendScale
                            scaleY = sendScale
                        }
                        .semantics { contentDescription = sendLabel }
                        .clickable(
                            interactionSource = sendInteraction,
                            indication = null,
                            enabled = canSend,
                            role = Role.Button,
                            onClick = onSubmit,
                        ),
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(44.dp)
                            .then(
                                if (canSend) {
                                    Modifier.shadow(
                                        elevation = SapaMartElevation.blueGlow,
                                        shape = CircleShape,
                                        ambientColor = ShadowBlue.copy(alpha = 0.45f),
                                        spotColor = ShadowBlue.copy(alpha = 0.45f),
                                    )
                                } else {
                                    Modifier
                                },
                            )
                            .clip(CircleShape)
                            .background(sendBg),
                    ) {
                        Icon(
                            imageVector = SapaMartIcons.Send,
                            contentDescription = null,
                            tint = SurfaceWhite,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ChatbotScreenPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            ChatbotScreen(
                percakapan = MockSeedData.initialPercakapan[0],
                produkList = MockSeedData.produkList,
                isTyping = true,
                openRagIds = setOf("msg-3"),
                onBack = {},
                onNewConversation = {},
                onSendMessage = {},
                onFeedback = { _, _ -> },
                onToggleRag = {},
                onViewProduct = {},
                onOrderProductFromChat = {},
            )
        }
    }
}
