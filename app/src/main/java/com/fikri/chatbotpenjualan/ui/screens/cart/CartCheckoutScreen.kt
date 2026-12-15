package com.fikri.chatbotpenjualan.ui.screens.cart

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.fikri.chatbotpenjualan.data.model.CartItem
import com.fikri.chatbotpenjualan.data.model.Pesanan
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import com.fikri.chatbotpenjualan.ui.components.AppButton
import com.fikri.chatbotpenjualan.ui.components.AppButtonSize
import com.fikri.chatbotpenjualan.ui.components.AppButtonVariant
import com.fikri.chatbotpenjualan.ui.components.ChatbotOrderTag
import com.fikri.chatbotpenjualan.ui.components.CompactTouchTarget
import com.fikri.chatbotpenjualan.ui.components.SapaMartIcons
import com.fikri.chatbotpenjualan.ui.illustration.OrderSuccessIllustration
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.BorderBarTop
import com.fikri.chatbotpenjualan.ui.theme.BorderSoft
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftDivider
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftInput
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftTint
import com.fikri.chatbotpenjualan.ui.theme.DividerSoft
import com.fikri.chatbotpenjualan.ui.theme.Error
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.Muted
import com.fikri.chatbotpenjualan.ui.theme.Primary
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
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintSubtle
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import com.fikri.chatbotpenjualan.ui.theme.WhiteGlass95

private enum class CourierMode {
    Reguler,
    Instan,
}

private enum class PaymentMethod {
    Qris,
    BcaVa,
}

private enum class CartViewPhase {
    Success,
    Empty,
    Filled,
}

private data class DetailedCartEntry(
    val produk: Produk,
    val qty: Int,
    val viaChatbot: Boolean,
    val subtotal: Long,
)

/**
 * Layar Keranjang & Checkout SapaMart sesuai `CartCheckoutScreen.tsx`:
 * keadaan kosong, form checkout dengan kurir/pembayaran/promo, bar bawah menempel,
 * dan layar sukses pesanan dengan `OrderSuccessIllustration`.
 */
@Composable
fun CartCheckoutScreen(
    userName: String,
    cart: List<CartItem>,
    produkList: List<Produk>,
    createdOrder: Pesanan?,
    onBack: () -> Unit,
    onUpdateQty: (produkId: String, delta: Int) -> Unit,
    onRemoveItem: (produkId: String) -> Unit,
    onCreateOrder: (kurir: String, ongkir: Long, pembayaran: String) -> Unit,
    onViewCreatedOrder: (Pesanan) -> Unit,
    onContinueShopping: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var courierMode by remember { mutableStateOf(CourierMode.Reguler) }
    var paymentMethod by remember { mutableStateOf(PaymentMethod.Qris) }

    val detailedItems = remember(cart, produkList) {
        val byId = produkList.associateBy { it.id }
        cart.mapNotNull { item ->
            val produk = byId[item.produkId] ?: return@mapNotNull null
            DetailedCartEntry(
                produk = produk,
                qty = item.qty,
                viaChatbot = item.viaChatbot,
                subtotal = produk.harga * item.qty,
            )
        }
    }

    val phase = when {
        createdOrder != null -> CartViewPhase.Success
        detailedItems.isEmpty() -> CartViewPhase.Empty
        else -> CartViewPhase.Filled
    }

    AnimatedContent(
        targetState = phase,
        transitionSpec = {
            fadeIn(tween(SapaMartMotion.TRANSITION_COLOR_MS))
                .togetherWith(fadeOut(tween(SapaMartMotion.TRANSITION_FAST_MS)))
        },
        label = "cartCheckoutPhase",
        modifier = modifier.fillMaxSize(),
    ) { currentPhase ->
        when (currentPhase) {
            CartViewPhase.Success -> {
                if (createdOrder != null) {
                    OrderSuccessView(
                        userName = userName,
                        createdOrder = createdOrder,
                        onViewCreatedOrder = onViewCreatedOrder,
                        onContinueShopping = onContinueShopping,
                    )
                }
            }

            CartViewPhase.Empty -> {
                Column(modifier = Modifier.fillMaxSize()) {
                    CartHeader(totalItemCount = 0, onBack = onBack)
                    EmptyCartView(onContinueShopping = onContinueShopping)
                }
            }

            CartViewPhase.Filled -> {
                FilledCartView(
                    userName = userName,
                    detailedItems = detailedItems,
                    courierMode = courierMode,
                    paymentMethod = paymentMethod,
                    onCourierChange = { courierMode = it },
                    onPaymentChange = { paymentMethod = it },
                    onBack = onBack,
                    onUpdateQty = onUpdateQty,
                    onRemoveItem = onRemoveItem,
                    onCreateOrder = onCreateOrder,
                )
            }
        }
    }
}

@Composable
private fun CartHeader(
    totalItemCount: Int,
    onBack: () -> Unit,
) {
    val backInteraction = remember { MutableInteractionSource() }
    val isBackPressed by backInteraction.collectIsPressedAsState()
    val backScale by animateFloatAsState(
        targetValue = if (isBackPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "cartBackScale",
    )
    val backDescription = stringResource(R.string.cd_back)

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
                    scaleX = backScale
                    scaleY = backScale
                }
                .semantics { contentDescription = backDescription }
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
            text = stringResource(R.string.cart_title),
            style = SapaMartTextStyles.headerTitle,
        )

        Text(
            text = pluralStringResource(R.plurals.cart_item_count, totalItemCount, totalItemCount),
            style = SapaMartTextStyles.label.copy(fontWeight = FontWeight.Bold),
            color = Primary,
            textAlign = TextAlign.End,
            modifier = Modifier.widthIn(min = 48.dp),
        )
    }
}

@Composable
private fun EmptyCartView(
    onContinueShopping: () -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .padding(bottom = 64.dp)
            .navigationBarsPadding(),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(80.dp)
                .shadow(
                    elevation = SapaMartElevation.soft,
                    shape = CircleShape,
                    ambientColor = ShadowInk.copy(alpha = 0.08f),
                    spotColor = ShadowInk.copy(alpha = 0.08f),
                )
                .clip(CircleShape)
                .background(SurfaceWhite),
        ) {
            Icon(
                imageVector = SapaMartIcons.ShoppingBag,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(36.dp),
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.cart_empty_title),
            style = SapaMartTextStyles.headerTitle,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = stringResource(R.string.cart_empty_subtitle),
            style = SapaMartTextStyles.bodyRelaxed,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 240.dp),
        )

        Spacer(modifier = Modifier.height(20.dp))

        AppButton(
            onClick = onContinueShopping,
            variant = AppButtonVariant.Primary,
            size = AppButtonSize.Md,
        ) {
            Text(text = stringResource(R.string.cart_empty_cta))
        }
    }
}

@Composable
private fun FilledCartView(
    userName: String,
    detailedItems: List<DetailedCartEntry>,
    courierMode: CourierMode,
    paymentMethod: PaymentMethod,
    onCourierChange: (CourierMode) -> Unit,
    onPaymentChange: (PaymentMethod) -> Unit,
    onBack: () -> Unit,
    onUpdateQty: (produkId: String, delta: Int) -> Unit,
    onRemoveItem: (produkId: String) -> Unit,
    onCreateOrder: (kurir: String, ongkir: Long, pembayaran: String) -> Unit,
) {
    val totalItemCount = detailedItems.sumOf { it.qty }
    val subtotalProduk = detailedItems.sumOf { it.subtotal }
    val ongkir = if (courierMode == CourierMode.Reguler) 0L else 18_000L
    val diskonPromo = if (subtotalProduk >= 400_000L) 20_000L else 0L
    val totalBayar = (subtotalProduk + ongkir - diskonPromo).coerceAtLeast(0L)
    val hasChatbotItem = detailedItems.any { it.viaChatbot }

    val selectedCourierName = stringResource(
        if (courierMode == CourierMode.Reguler) {
            R.string.cart_courier_regular_name
        } else {
            R.string.cart_courier_instant_name
        },
    )
    val selectedPaymentName = stringResource(
        if (paymentMethod == PaymentMethod.Qris) {
            R.string.cart_payment_qris
        } else {
            R.string.cart_payment_bca
        },
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            CartHeader(totalItemCount = totalItemCount, onBack = onBack)

            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = SapaMartSpacing.screenHorizontal)
                    .padding(bottom = SapaMartSpacing.scrollCheckoutBarPadding)
                    .navigationBarsPadding(),
            ) {
                ShippingAddressCard(
                    userName = userName,
                    courierMode = courierMode,
                    onCourierChange = onCourierChange,
                )

                CartItemsCard(
                    detailedItems = detailedItems,
                    hasChatbotItem = hasChatbotItem,
                    onUpdateQty = onUpdateQty,
                    onRemoveItem = onRemoveItem,
                )

                PaymentMethodCard(
                    paymentMethod = paymentMethod,
                    onPaymentChange = onPaymentChange,
                )

                OrderSummaryCard(
                    subtotalProduk = subtotalProduk,
                    ongkir = ongkir,
                    diskonPromo = diskonPromo,
                    totalBayar = totalBayar,
                )
            }
        }

        StickyCheckoutBar(
            totalBayar = totalBayar,
            onPlaceOrder = {
                onCreateOrder(selectedCourierName, ongkir, selectedPaymentName)
            },
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}

@Composable
private fun ShippingAddressCard(
    userName: String,
    courierMode: CourierMode,
    onCourierChange: (CourierMode) -> Unit,
) {
    CheckoutSectionCard {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                val iconShape = SapaMartCustomShapes.iconBox
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(28.dp)
                        .clip(iconShape)
                        .background(SurfaceTint),
                ) {
                    Icon(
                        imageVector = SapaMartIcons.MapPin,
                        contentDescription = null,
                        tint = Primary,
                        modifier = Modifier.size(16.dp),
                    )
                }
                Text(
                    text = stringResource(R.string.cart_shipping_title),
                    style = SapaMartTextStyles.cardSectionTitle,
                    color = Ink,
                )
            }

            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(SurfaceSoftInput)
                    .padding(horizontal = 10.dp, vertical = 2.dp),
            ) {
                Text(
                    text = stringResource(R.string.cart_shipping_badge_primary),
                    style = SapaMartTextStyles.labelMicro,
                    color = Primary,
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.cart_shipping_recipient, userName),
            style = SapaMartTextStyles.itemSubtitle,
            color = Ink,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = stringResource(R.string.cart_shipping_address),
            style = SapaMartTextStyles.addressBody,
            color = Muted,
        )

        Spacer(modifier = Modifier.height(12.dp))
        HorizontalDivider(thickness = 1.dp, color = BorderSoftDivider)
        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            CourierOptionTile(
                title = stringResource(R.string.cart_courier_regular_title),
                priceLabel = stringResource(R.string.cart_courier_regular_price),
                priceColor = Success,
                iconTint = Primary,
                selected = courierMode == CourierMode.Reguler,
                onClick = { onCourierChange(CourierMode.Reguler) },
                modifier = Modifier.weight(1f),
            )
            CourierOptionTile(
                title = stringResource(R.string.cart_courier_instant_title),
                priceLabel = stringResource(R.string.cart_courier_instant_price),
                priceColor = Muted,
                iconTint = Accent,
                selected = courierMode == CourierMode.Instan,
                onClick = { onCourierChange(CourierMode.Instan) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun CourierOptionTile(
    title: String,
    priceLabel: String,
    priceColor: Color,
    iconTint: Color,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderColor by animateColorAsState(
        targetValue = if (selected) Primary else BorderSoftTint,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "courierBorder",
    )
    val bgColor by animateColorAsState(
        targetValue = if (selected) SurfaceTintSubtle else SurfaceWhite,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "courierBg",
    )
    val shape = SapaMartCustomShapes.buttonSmall

    Column(
        modifier = modifier
            .defaultMinSize(minHeight = SapaMartSpacing.minTouchTarget)
            .clip(shape)
            .background(bgColor)
            .border(width = 1.dp, color = borderColor, shape = shape)
            .clickable(role = Role.RadioButton, onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.Truck,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(14.dp),
            )
            Text(
                text = title,
                style = SapaMartTextStyles.pillText.copy(fontWeight = FontWeight.Bold),
                color = Ink,
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = priceLabel,
            style = SapaMartTextStyles.labelMicro.copy(
                fontWeight = if (priceColor == Success) FontWeight.SemiBold else FontWeight.Medium,
            ),
            color = priceColor,
        )
    }
}

@Composable
private fun CartItemsCard(
    detailedItems: List<DetailedCartEntry>,
    hasChatbotItem: Boolean,
    onUpdateQty: (produkId: String, delta: Int) -> Unit,
    onRemoveItem: (produkId: String) -> Unit,
) {
    CheckoutSectionCard {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = stringResource(R.string.cart_items_title),
                style = SapaMartTextStyles.cardTitle,
            )
            if (hasChatbotItem) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = SapaMartIcons.Sparkles,
                        contentDescription = null,
                        tint = Primary,
                        modifier = Modifier.size(12.dp),
                    )
                    Text(
                        text = stringResource(R.string.cart_includes_ai_item),
                        style = SapaMartTextStyles.labelMicro,
                        color = Primary,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            detailedItems.forEachIndexed { index, entry ->
                CartItemRow(
                    entry = entry,
                    onUpdateQty = { delta -> onUpdateQty(entry.produk.id, delta) },
                    onRemove = { onRemoveItem(entry.produk.id) },
                )
                if (index < detailedItems.lastIndex) {
                    HorizontalDivider(thickness = 1.dp, color = DividerSoft)
                }
            }
        }
    }
}

@Composable
private fun CartItemRow(
    entry: DetailedCartEntry,
    onUpdateQty: (delta: Int) -> Unit,
    onRemove: () -> Unit,
) {
    val produk = entry.produk
    val thumbShape = SapaMartCustomShapes.ragDetailCard
    val placeholderPainter = remember { ColorPainter(SurfaceSoftCool) }
    val isInPreview = LocalInspectionMode.current

    val deleteInteraction = remember { MutableInteractionSource() }
    val isDeletePressed by deleteInteraction.collectIsPressedAsState()
    val deleteTint by animateColorAsState(
        targetValue = if (isDeletePressed) Error else Muted,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "cartDeleteTint",
    )
    val removeLabel = stringResource(R.string.cart_remove_item_cd, produk.nama)

    Column {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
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
                            contentDescription = produk.nama,
                            tint = Primary.copy(alpha = 0.35f),
                            modifier = Modifier.size(24.dp),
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
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = produk.nama,
                        style = SapaMartTextStyles.cartItemTitle,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 4.dp),
                    )
                    CompactTouchTarget(
                        visualWidth = 36.dp,
                        visualHeight = 36.dp,
                        contentDescription = removeLabel,
                        interactionSource = deleteInteraction,
                        onClick = onRemove,
                    ) {
                        Box(
                            contentAlignment = Alignment.TopEnd,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(4.dp),
                        ) {
                            Icon(
                                imageVector = SapaMartIcons.Trash2,
                                contentDescription = null,
                                tint = deleteTint,
                                modifier = Modifier.size(14.dp),
                            )
                        }
                    }
                }

                Text(
                    text = stringResource(R.string.cart_price_per_unit, formatRupiah(produk.harga)),
                    style = SapaMartTextStyles.helper,
                    color = Muted,
                )

                if (entry.viaChatbot) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(SurfaceTint)
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.cart_from_ai_pill),
                            style = SapaMartTextStyles.badgeSmall,
                            color = Primary,
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            // Quantity Stepper (0 menghapus item, maks stok)
            val stepperShape = SapaMartCustomShapes.chipSmall
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clip(stepperShape)
                        .background(SurfaceSoftInput)
                        .border(width = 1.dp, color = BorderSoftInput, shape = stepperShape),
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .height(34.dp)
                        .padding(horizontal = 4.dp),
                ) {
                    CartStepperButton(
                        icon = SapaMartIcons.Minus,
                        description = stringResource(R.string.cd_decrease_qty),
                        enabled = true,
                        onClick = { onUpdateQty(-1) },
                    )
                    Text(
                        text = entry.qty.toString(),
                        style = SapaMartTextStyles.bodySmallBold,
                        color = Ink,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.widthIn(min = 18.dp),
                    )
                    CartStepperButton(
                        icon = SapaMartIcons.Plus,
                        description = stringResource(R.string.cd_increase_qty),
                        enabled = entry.qty < produk.stok,
                        onClick = { onUpdateQty(1) },
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = stringResource(R.string.cart_subtotal_label),
                    style = SapaMartTextStyles.meta,
                    color = Muted,
                )
                Text(
                    text = formatRupiah(entry.subtotal),
                    style = SapaMartTextStyles.priceInline,
                    color = Primary,
                )
            }
        }
    }
}

@Composable
private fun CartStepperButton(
    icon: ImageVector,
    description: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val btnShape = SapaMartCustomShapes.stepperInner

    CompactTouchTarget(
        visualWidth = 30.dp,
        visualHeight = 32.dp,
        contentDescription = description,
        enabled = enabled,
        onClick = onClick,
        modifier = Modifier.graphicsLayer {
            alpha = if (enabled) 1f else 0.4f
        },
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(24.dp)
                .shadow(
                    elevation = 1.dp,
                    shape = btnShape,
                    ambientColor = ShadowInk.copy(alpha = 0.08f),
                    spotColor = ShadowInk.copy(alpha = 0.08f),
                )
                .clip(btnShape)
                .background(SurfaceWhite),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Ink,
                modifier = Modifier.size(12.dp),
            )
        }
    }
}

@Composable
private fun PaymentMethodCard(
    paymentMethod: PaymentMethod,
    onPaymentChange: (PaymentMethod) -> Unit,
) {
    CheckoutSectionCard {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.CreditCard,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = stringResource(R.string.cart_payment_title),
                style = SapaMartTextStyles.cardSectionTitle,
                color = Ink,
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            PaymentMethodPill(
                label = stringResource(R.string.cart_payment_qris),
                selected = paymentMethod == PaymentMethod.Qris,
                onClick = { onPaymentChange(PaymentMethod.Qris) },
                modifier = Modifier.weight(1f),
            )
            PaymentMethodPill(
                label = stringResource(R.string.cart_payment_bca),
                selected = paymentMethod == PaymentMethod.BcaVa,
                onClick = { onPaymentChange(PaymentMethod.BcaVa) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun PaymentMethodPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderColor by animateColorAsState(
        targetValue = if (selected) Primary else BorderSoftTint,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "paymentBorder",
    )
    val bgColor by animateColorAsState(
        targetValue = if (selected) SurfaceTint else SurfaceWhite,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "paymentBg",
    )
    val textColor by animateColorAsState(
        targetValue = if (selected) Primary else Muted,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "paymentText",
    )
    val shape = SapaMartCustomShapes.buttonSmall

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .defaultMinSize(minHeight = SapaMartSpacing.minTouchTarget)
            .clip(shape)
            .background(bgColor)
            .border(width = 1.dp, color = borderColor, shape = shape)
            .clickable(role = Role.RadioButton, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
    ) {
        Text(
            text = label,
            style = SapaMartTextStyles.label,
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun OrderSummaryCard(
    subtotalProduk: Long,
    ongkir: Long,
    diskonPromo: Long,
    totalBayar: Long,
) {
    CheckoutSectionCard {
        Text(
            text = stringResource(R.string.cart_summary_title),
            style = SapaMartTextStyles.cardTitle,
        )
        Spacer(modifier = Modifier.height(8.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            SummaryLineRow(
                label = stringResource(R.string.cart_summary_subtotal),
                value = formatRupiah(subtotalProduk),
                labelColor = Muted,
                valueColor = Ink,
            )
            SummaryLineRow(
                label = stringResource(R.string.cart_summary_shipping),
                value = if (ongkir == 0L) {
                    stringResource(R.string.cart_summary_shipping_free)
                } else {
                    formatRupiah(ongkir)
                },
                labelColor = Muted,
                valueColor = Success,
            )
            if (diskonPromo > 0L) {
                SummaryLineRow(
                    label = stringResource(R.string.cart_summary_discount),
                    value = stringResource(R.string.cart_summary_discount_value, formatRupiah(diskonPromo)),
                    labelColor = Success,
                    valueColor = Success,
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        HorizontalDivider(thickness = 1.dp, color = BorderSoft)
        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = stringResource(R.string.cart_summary_total),
                style = SapaMartTextStyles.cardTitle,
            )
            Text(
                text = formatRupiah(totalBayar),
                style = SapaMartTextStyles.checkoutTotal,
            )
        }
    }
}

@Composable
private fun SummaryLineRow(
    label: String,
    value: String,
    labelColor: Color,
    valueColor: Color,
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            text = label,
            style = SapaMartTextStyles.bodySmallSemiBold.copy(fontWeight = FontWeight.Normal),
            color = labelColor,
        )
        Text(
            text = value,
            style = SapaMartTextStyles.bodySmallSemiBold,
            color = valueColor,
        )
    }
}

@Composable
private fun StickyCheckoutBar(
    totalBayar: Long,
    onPlaceOrder: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = SapaMartElevation.float,
                shape = SapaMartCustomShapes.sharp,
                ambientColor = ShadowInk.copy(alpha = 0.13f),
                spotColor = ShadowBlue.copy(alpha = 0.08f),
            )
            .background(WhiteGlass95),
    ) {
        HorizontalDivider(thickness = 1.dp, color = BorderBarTop)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = SapaMartSpacing.screenHorizontal)
                .padding(top = 12.dp, bottom = 20.dp)
                .navigationBarsPadding(),
        ) {
            Column {
                Text(
                    text = stringResource(R.string.cart_sticky_total_label),
                    style = SapaMartTextStyles.meta,
                    color = Muted,
                )
                Text(
                    text = formatRupiah(totalBayar),
                    style = SapaMartTextStyles.checkoutTotal.copy(color = Ink),
                )
            }

            AppButton(
                onClick = onPlaceOrder,
                variant = AppButtonVariant.Primary,
                size = AppButtonSize.Lg,
            ) {
                Text(text = stringResource(R.string.cart_place_order_cta))
            }
        }
    }
}

@Composable
private fun OrderSuccessView(
    userName: String,
    createdOrder: Pesanan,
    onViewCreatedOrder: (Pesanan) -> Unit,
    onContinueShopping: () -> Unit,
) {
    val totalQty = createdOrder.items.sumOf { it.qty }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 28.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
        ) {
            OrderSuccessIllustration()

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(StatusSelesaiBg)
                    .padding(horizontal = 12.dp, vertical = 4.dp),
            ) {
                Text(
                    text = stringResource(R.string.cart_success_badge),
                    style = SapaMartTextStyles.label.copy(fontWeight = FontWeight.Bold),
                    color = Success,
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(R.string.cart_success_title),
                style = SapaMartTextStyles.successTitle,
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = stringResource(R.string.cart_success_subtitle, userName),
                style = SapaMartTextStyles.bodyRelaxed,
                textAlign = TextAlign.Center,
                modifier = Modifier.widthIn(max = 270.dp),
            )

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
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
                    .border(
                        width = 1.dp,
                        color = BorderSoftTint,
                        shape = SapaMartCustomShapes.contentCard,
                    )
                    .padding(16.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = stringResource(R.string.cart_success_order_number_label),
                        style = SapaMartTextStyles.caption,
                    )
                    Text(
                        text = stringResource(R.string.cart_success_order_number_value, createdOrder.id),
                        style = SapaMartTextStyles.priceInline,
                        color = Primary,
                    )
                }

                HorizontalDivider(thickness = 1.dp, color = BorderSoftDivider)

                SuccessDetailRow(
                    label = stringResource(R.string.cart_success_item_count_label),
                    value = pluralStringResource(R.plurals.cart_item_count, totalQty, totalQty),
                )
                SuccessDetailRow(
                    label = stringResource(R.string.cart_success_payment_label),
                    value = createdOrder.metodePembayaran,
                )

                HorizontalDivider(thickness = 1.dp, color = BorderSoftDivider)

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = stringResource(R.string.cart_success_total_label),
                        style = SapaMartTextStyles.itemSubtitle,
                        color = Ink,
                    )
                    Text(
                        text = formatRupiah(createdOrder.total),
                        style = SapaMartTextStyles.amountHighlight,
                        color = Success,
                    )
                }

                if (createdOrder.dibuatLewatChatbot) {
                    ChatbotOrderTag(modifier = Modifier.padding(top = 4.dp))
                }
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
        ) {
            AppButton(
                onClick = { onViewCreatedOrder(createdOrder) },
                variant = AppButtonVariant.Primary,
                size = AppButtonSize.Lg,
                fullWidth = true,
            ) {
                Icon(
                    imageVector = SapaMartIcons.PackageCheck,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
                Text(text = stringResource(R.string.cart_success_view_order_cta))
            }
            AppButton(
                onClick = onContinueShopping,
                variant = AppButtonVariant.Secondary,
                size = AppButtonSize.Lg,
                fullWidth = true,
            ) {
                Text(text = stringResource(R.string.cart_success_continue_cta))
            }
        }
    }
}

@Composable
private fun SuccessDetailRow(
    label: String,
    value: String,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(text = label, style = SapaMartTextStyles.caption)
        Text(
            text = value,
            style = SapaMartTextStyles.bodySmallSemiBold,
            color = Ink,
        )
    }
}

@Composable
private fun CheckoutSectionCard(
    content: @Composable () -> Unit,
) {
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
private fun CartCheckoutFilledPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            CartCheckoutScreen(
                userName = "Nadia",
                cart = MockSeedData.initialCart,
                produkList = MockSeedData.produkList,
                createdOrder = null,
                onBack = {},
                onUpdateQty = { _, _ -> },
                onRemoveItem = {},
                onCreateOrder = { _, _, _ -> },
                onViewCreatedOrder = {},
                onContinueShopping = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun CartCheckoutEmptyPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            CartCheckoutScreen(
                userName = "Nadia",
                cart = emptyList(),
                produkList = MockSeedData.produkList,
                createdOrder = null,
                onBack = {},
                onUpdateQty = { _, _ -> },
                onRemoveItem = {},
                onCreateOrder = { _, _, _ -> },
                onViewCreatedOrder = {},
                onContinueShopping = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun CartCheckoutSuccessPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            CartCheckoutScreen(
                userName = "Nadia",
                cart = emptyList(),
                produkList = MockSeedData.produkList,
                createdOrder = MockSeedData.initialPesanan[0],
                onBack = {},
                onUpdateQty = { _, _ -> },
                onRemoveItem = {},
                onCreateOrder = { _, _, _ -> },
                onViewCreatedOrder = {},
                onContinueShopping = {},
            )
        }
    }
}
