package com.fikri.chatbotpenjualan.ui.screens.orders

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.data.formatRupiah
import com.fikri.chatbotpenjualan.data.model.DetailPesananItem
import com.fikri.chatbotpenjualan.data.model.Pesanan
import com.fikri.chatbotpenjualan.data.model.StatusPesanan
import com.fikri.chatbotpenjualan.data.model.TimelineStep
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import com.fikri.chatbotpenjualan.ui.components.ChatbotOrderTag
import com.fikri.chatbotpenjualan.ui.components.SapaMartIcons
import com.fikri.chatbotpenjualan.ui.components.StatusChip
import com.fikri.chatbotpenjualan.ui.theme.BorderCardFocus
import com.fikri.chatbotpenjualan.ui.theme.BorderSoft
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftBlue
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftDivider
import com.fikri.chatbotpenjualan.ui.theme.DividerOrderDetail
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.Muted
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.SapaMartCustomShapes
import com.fikri.chatbotpenjualan.ui.theme.SapaMartElevation
import com.fikri.chatbotpenjualan.ui.theme.SapaMartGradients
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartRadius
import com.fikri.chatbotpenjualan.ui.theme.SapaMartSpacing
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk
import com.fikri.chatbotpenjualan.ui.theme.SkyTop
import com.fikri.chatbotpenjualan.ui.theme.Success
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoft
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoftCool
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintHover
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import com.fikri.chatbotpenjualan.ui.theme.TimelineDoneLine
import com.fikri.chatbotpenjualan.ui.theme.TrackOff
import com.fikri.chatbotpenjualan.ui.theme.WhiteGlass95

private enum class OrderTabFilter(val status: StatusPesanan?) {
    Semua(null),
    Diproses(StatusPesanan.Diproses),
    Dikirim(StatusPesanan.Dikirim),
    Selesai(StatusPesanan.Selesai),
}

/**
 * Layar Riwayat Pesanan SapaMart sesuai `OrderHistoryScreen.tsx`:
 * daftar pesanan dengan tab status + kartu pesanan, serta tampilan detail pesanan dengan timeline.
 */
@Composable
fun OrderHistoryScreen(
    pesananList: List<Pesanan>,
    selectedOrder: Pesanan?,
    onSelectOrder: (Pesanan?) -> Unit,
    onAskOrderStatusInChat: (Pesanan) -> Unit,
    modifier: Modifier = Modifier,
) {
    var activeTab by remember { mutableStateOf(OrderTabFilter.Semua) }

    AnimatedContent(
        targetState = selectedOrder,
        contentKey = { it?.id },
        transitionSpec = {
            fadeIn(tween(SapaMartMotion.TRANSITION_COLOR_MS))
                .togetherWith(fadeOut(tween(SapaMartMotion.TRANSITION_FAST_MS)))
        },
        label = "orderHistoryView",
        modifier = modifier.fillMaxSize(),
    ) { detailOrder ->
        if (detailOrder != null) {
            OrderDetailView(
                order = detailOrder,
                onBack = { onSelectOrder(null) },
                onAskOrderStatusInChat = { onAskOrderStatusInChat(detailOrder) },
            )
        } else {
            OrderListView(
                pesananList = pesananList,
                activeTab = activeTab,
                onSelectTab = { activeTab = it },
                onSelectOrder = onSelectOrder,
            )
        }
    }
}

@Composable
private fun OrderListView(
    pesananList: List<Pesanan>,
    activeTab: OrderTabFilter,
    onSelectTab: (OrderTabFilter) -> Unit,
    onSelectOrder: (Pesanan) -> Unit,
) {
    val filteredOrders = remember(pesananList, activeTab) {
        if (activeTab.status == null) {
            pesananList
        } else {
            pesananList.filter { it.status == activeTab.status }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(bottom = SapaMartSpacing.scrollBottomNavPadding)
            .navigationBarsPadding(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = SapaMartSpacing.screenHorizontal)
                .padding(top = 8.dp, bottom = 12.dp),
        ) {
            Text(
                text = stringResource(R.string.orders_title),
                style = SapaMartTextStyles.screenTitle,
            )
            Text(
                text = stringResource(R.string.orders_subtitle),
                style = SapaMartTextStyles.caption,
            )
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = SapaMartSpacing.screenHorizontal),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(items = OrderTabFilter.entries, key = { it.name }) { tab ->
                val isActive = activeTab == tab
                val label = orderTabLabel(tab)
                val bgColor by animateColorAsState(
                    targetValue = if (isActive) Primary else SurfaceWhite,
                    animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                    label = "orderTabBg",
                )
                val textColor by animateColorAsState(
                    targetValue = if (isActive) SurfaceWhite else Muted,
                    animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                    label = "orderTabText",
                )
                val borderColor by animateColorAsState(
                    targetValue = if (isActive) Color.Transparent else BorderSoftBlue,
                    animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                    label = "orderTabBorder",
                )

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(bgColor)
                        .border(width = 1.dp, color = borderColor, shape = CircleShape)
                        .clickable(role = Role.Tab, onClick = { onSelectTab(tab) })
                        .padding(horizontal = 14.dp, vertical = 7.dp),
                ) {
                    Text(
                        text = label,
                        style = SapaMartTextStyles.bodySmallSemiBold.copy(
                            fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Medium,
                        ),
                        color = textColor,
                        maxLines = 1,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = SapaMartSpacing.screenHorizontal),
        ) {
            if (filteredOrders.isEmpty()) {
                OrdersEmptyCard(tabLabel = orderTabLabel(activeTab))
            } else {
                filteredOrders.forEach { order ->
                    OrderSummaryListCard(
                        order = order,
                        onClick = { onSelectOrder(order) },
                    )
                }
            }
        }
    }
}

@Composable
private fun orderTabLabel(tab: OrderTabFilter): String = when (tab) {
    OrderTabFilter.Semua -> stringResource(R.string.orders_tab_all)
    OrderTabFilter.Diproses -> stringResource(R.string.status_diproses)
    OrderTabFilter.Dikirim -> stringResource(R.string.status_dikirim)
    OrderTabFilter.Selesai -> stringResource(R.string.status_selesai)
}

@Composable
private fun OrdersEmptyCard(tabLabel: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = SapaMartCustomShapes.contentCard,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(SapaMartCustomShapes.contentCard)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = BorderSoft, shape = SapaMartCustomShapes.contentCard)
            .padding(32.dp),
    ) {
        Icon(
            imageVector = SapaMartIcons.Package,
            contentDescription = null,
            tint = SkyTop,
            modifier = Modifier.size(40.dp),
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.orders_empty_title, tabLabel),
            style = SapaMartTextStyles.cardTitle,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(R.string.orders_empty_subtitle),
            style = SapaMartTextStyles.caption,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun OrderSummaryListCard(
    order: Pesanan,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_CARD else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "orderCardScale",
    )
    val borderColor by animateColorAsState(
        targetValue = if (isPressed) BorderCardFocus else BorderSoft,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "orderCardBorder",
    )

    val itemCount = order.items.sumOf { it.qty }
    val firstItem = order.items.firstOrNull()
    val placeholderPainter = remember { ColorPainter(SurfaceWhite) }
    val isInPreview = LocalInspectionMode.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = SapaMartCustomShapes.contentCard,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(SapaMartCustomShapes.contentCard)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = borderColor, shape = SapaMartCustomShapes.contentCard)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(16.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column {
                Text(
                    text = stringResource(R.string.orders_id_format, order.id),
                    style = SapaMartTextStyles.itemTitle.copy(fontWeight = FontWeight.ExtraBold),
                    color = Ink,
                )
                Text(
                    text = order.tanggal,
                    style = SapaMartTextStyles.meta,
                    color = Muted,
                )
            }

            StatusChip(status = order.status)
        }

        if (order.dibuatLewatChatbot) {
            Spacer(modifier = Modifier.height(8.dp))
            ChatbotOrderTag()
        }

        if (firstItem != null) {
            Spacer(modifier = Modifier.height(12.dp))
            val previewShape = SapaMartCustomShapes.ragDetailCard
            val thumbShape = RoundedCornerShape(SapaMartRadius.chipSmall)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(previewShape)
                    .background(SurfaceSoft)
                    .padding(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(thumbShape)
                        .background(SurfaceWhite),
                ) {
                    if (isInPreview) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize(),
                        ) {
                            Icon(
                                imageVector = SapaMartIcons.ShoppingBag,
                                contentDescription = firstItem.namaProduk,
                                tint = Primary.copy(alpha = 0.35f),
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    } else {
                        AsyncImage(
                            model = firstItem.gambar,
                            contentDescription = firstItem.namaProduk,
                            contentScale = ContentScale.Crop,
                            placeholder = placeholderPainter,
                            error = placeholderPainter,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = firstItem.namaProduk,
                        style = SapaMartTextStyles.bodySmallBold,
                        color = Ink,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    val goodsText = pluralStringResource(R.plurals.orders_goods_count, itemCount, itemCount)
                    val moreText = if (order.items.size > 1) {
                        val extraCount = order.items.size - 1
                        pluralStringResource(R.plurals.orders_more_products, extraCount, extraCount)
                    } else {
                        ""
                    }
                    Text(
                        text = goodsText + moreText,
                        style = SapaMartTextStyles.helper,
                        color = Muted,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        HorizontalDivider(thickness = 1.dp, color = BorderSoftDivider)
        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column {
                Text(
                    text = stringResource(R.string.orders_total_spending),
                    style = SapaMartTextStyles.meta,
                    color = Muted,
                )
                Text(
                    text = formatRupiah(order.total),
                    style = SapaMartTextStyles.priceOrderCard,
                    color = Primary,
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(R.string.orders_view_detail),
                    style = SapaMartTextStyles.label,
                    color = Primary,
                )
                Icon(
                    imageVector = SapaMartIcons.ChevronRight,
                    contentDescription = null,
                    tint = Primary,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
private fun OrderDetailView(
    order: Pesanan,
    onBack: () -> Unit,
    onAskOrderStatusInChat: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        OrderDetailTopBar(onBack = onBack)

        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = SapaMartSpacing.screenHorizontal)
                .padding(bottom = SapaMartSpacing.scrollBottomNavPadding)
                .navigationBarsPadding(),
        ) {
            OrderDetailSummaryCard(order = order)
            OrderTimelineCard(timeline = order.timeline)
            OrderPurchasedItemsCard(order = order)
            OrderAddressCard(alamat = order.alamat)
            AskShippingChatButton(onClick = onAskOrderStatusInChat)
        }
    }
}

@Composable
private fun OrderDetailTopBar(
    onBack: () -> Unit,
) {
    val backInteraction = remember { MutableInteractionSource() }
    val isPressed by backInteraction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "orderDetailBackScale",
    )
    val backLabel = stringResource(R.string.cd_back_to_orders)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = SapaMartSpacing.screenHorizontal)
            .padding(top = 8.dp, bottom = 10.dp),
    ) {
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .defaultMinSize(
                    minWidth = SapaMartSpacing.minTouchTarget,
                    minHeight = SapaMartSpacing.minTouchTarget,
                )
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .semantics { contentDescription = backLabel }
                .clickable(
                    interactionSource = backInteraction,
                    indication = null,
                    role = Role.Button,
                    onClick = onBack,
                ),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .shadow(
                        elevation = SapaMartElevation.soft,
                        shape = CircleShape,
                        ambientColor = ShadowInk.copy(alpha = 0.08f),
                        spotColor = ShadowInk.copy(alpha = 0.08f),
                    )
                    .clip(CircleShape)
                    .background(WhiteGlass95),
            ) {
                Icon(
                    imageVector = SapaMartIcons.ArrowLeft,
                    contentDescription = null,
                    tint = Ink,
                    modifier = Modifier.size(20.dp),
                )
            }
        }

        Text(
            text = stringResource(R.string.order_detail_title),
            style = SapaMartTextStyles.orderDetailCode,
            color = Ink,
        )

        Spacer(modifier = Modifier.size(48.dp))
    }
}

@Composable
private fun OrderDetailSummaryCard(order: Pesanan) {
    OrderSectionCard {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column {
                Text(
                    text = order.tanggal,
                    style = SapaMartTextStyles.helper,
                    color = Muted,
                )
                Text(
                    text = stringResource(R.string.orders_id_format, order.id),
                    style = SapaMartTextStyles.priceCompact,
                    color = Ink,
                )
            }
            StatusChip(status = order.status)
        }
        if (order.dibuatLewatChatbot) {
            Spacer(modifier = Modifier.height(10.dp))
            ChatbotOrderTag()
        }
    }
}

@Composable
private fun OrderTimelineCard(timeline: List<TimelineStep>) {
    OrderSectionCard {
        Text(
            text = stringResource(R.string.order_detail_timeline_title),
            style = SapaMartTextStyles.cardTitle,
        )
        Spacer(modifier = Modifier.height(12.dp))

        Column {
            timeline.forEachIndexed { idx, step ->
                val isLast = idx == timeline.lastIndex
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.width(20.dp),
                    ) {
                        val iconVector = if (step.selesai) SapaMartIcons.CheckCircle2 else SapaMartIcons.Circle
                        val iconTint = when {
                            step.selesai && step.aktif -> Primary
                            step.selesai -> Success
                            else -> TrackOff
                        }
                        Icon(
                            imageVector = iconVector,
                            contentDescription = null,
                            tint = iconTint,
                            modifier = Modifier.size(20.dp),
                        )
                        if (!isLast) {
                            Box(
                                modifier = Modifier
                                    .width(2.dp)
                                    .weight(1f)
                                    .defaultMinSize(minHeight = 26.dp)
                                    .padding(vertical = 4.dp)
                                    .background(if (step.selesai) TimelineDoneLine else BorderSoftBlue),
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp, bottom = if (isLast) 0.dp else 14.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = step.judul,
                                style = SapaMartTextStyles.itemTitle,
                                color = if (step.selesai) Ink else Muted,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 8.dp),
                            )
                            Text(
                                text = step.waktu,
                                style = SapaMartTextStyles.labelMicro.copy(fontWeight = FontWeight.Normal),
                                color = Muted,
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = step.keterangan,
                            style = SapaMartTextStyles.timelineDescription,
                            color = Muted,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OrderPurchasedItemsCard(order: Pesanan) {
    val totalQty = order.items.sumOf { it.qty }
    OrderSectionCard {
        Text(
            text = pluralStringResource(R.plurals.order_detail_items_heading, totalQty, totalQty),
            style = SapaMartTextStyles.cardTitle,
        )
        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            order.items.forEach { item ->
                PurchasedItemRow(item = item)
            }
        }

        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(thickness = 1.dp, color = BorderSoft)
        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            OrderDetailMetaRow(
                label = stringResource(R.string.order_detail_courier),
                value = order.kurir,
            )
            OrderDetailMetaRow(
                label = stringResource(R.string.order_detail_payment),
                value = order.metodePembayaran,
            )
        }

        Spacer(modifier = Modifier.height(6.dp))
        HorizontalDivider(thickness = 1.dp, color = DividerOrderDetail)
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = stringResource(R.string.order_detail_total),
                style = SapaMartTextStyles.cardSectionTitle,
                color = Ink,
            )
            Text(
                text = formatRupiah(order.total),
                style = SapaMartTextStyles.priceCompact,
                color = Primary,
            )
        }
    }
}

@Composable
private fun PurchasedItemRow(item: DetailPesananItem) {
    val thumbShape = RoundedCornerShape(SapaMartRadius.buttonSmall)
    val placeholderPainter = remember { ColorPainter(SurfaceSoftCool) }
    val isInPreview = LocalInspectionMode.current

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(thumbShape)
                .background(SurfaceSoftCool),
        ) {
            if (isInPreview) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize(),
                ) {
                    Icon(
                        imageVector = SapaMartIcons.ShoppingBag,
                        contentDescription = item.namaProduk,
                        tint = Primary.copy(alpha = 0.35f),
                        modifier = Modifier.size(20.dp),
                    )
                }
            } else {
                AsyncImage(
                    model = item.gambar,
                    contentDescription = item.namaProduk,
                    contentScale = ContentScale.Crop,
                    placeholder = placeholderPainter,
                    error = placeholderPainter,
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.namaProduk,
                style = SapaMartTextStyles.itemSubtitle,
                color = Ink,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = stringResource(
                    R.string.order_detail_qty_price,
                    item.qty,
                    formatRupiah(item.hargaSatuan),
                ),
                style = SapaMartTextStyles.helper,
                color = Muted,
            )
        }

        Text(
            text = formatRupiah(item.subtotal),
            style = SapaMartTextStyles.itemTitle,
            color = Ink,
        )
    }
}

@Composable
private fun OrderDetailMetaRow(
    label: String,
    value: String,
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            text = label,
            style = SapaMartTextStyles.label.copy(fontWeight = FontWeight.Normal),
            color = Muted,
        )
        Text(
            text = value,
            style = SapaMartTextStyles.label.copy(fontWeight = FontWeight.Medium),
            color = Ink,
            textAlign = TextAlign.End,
            modifier = Modifier.padding(start = 12.dp),
        )
    }
}

@Composable
private fun OrderAddressCard(alamat: String) {
    OrderSectionCard {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.MapPin,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = stringResource(R.string.order_detail_address_title),
                style = SapaMartTextStyles.itemTitle,
                color = Ink,
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = alamat,
            style = SapaMartTextStyles.addressBody,
            color = Muted,
        )
    }
}

@Composable
private fun AskShippingChatButton(onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_LARGE else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "askShippingScale",
    )
    val bgColor by animateColorAsState(
        targetValue = if (isPressed) SurfaceTintHover else SurfaceTint,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "askShippingBg",
    )
    val shape = SapaMartCustomShapes.buttonLarge

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = SapaMartSpacing.minTouchTarget)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .background(bgColor)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
        Icon(
            imageVector = SapaMartIcons.Sparkles,
            contentDescription = null,
            tint = Primary,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = stringResource(R.string.order_detail_ask_shipping),
            style = SapaMartTextStyles.itemTitle,
            color = Primary,
        )
    }
}

@Composable
private fun OrderSectionCard(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = SapaMartCustomShapes.contentCard,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(SapaMartCustomShapes.contentCard)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = BorderSoft, shape = SapaMartCustomShapes.contentCard)
            .padding(16.dp),
    ) {
        content()
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun OrderHistoryListPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            OrderHistoryScreen(
                pesananList = MockSeedData.initialPesanan,
                selectedOrder = null,
                onSelectOrder = {},
                onAskOrderStatusInChat = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun OrderHistoryDetailPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            OrderHistoryScreen(
                pesananList = MockSeedData.initialPesanan,
                selectedOrder = MockSeedData.initialPesanan[0],
                onSelectOrder = {},
                onAskOrderStatusInChat = {},
            )
        }
    }
}
