package com.fikri.chatbotpenjualan.ui.screens.detail

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.data.formatRupiah
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import com.fikri.chatbotpenjualan.ui.components.CartHeaderButton
import com.fikri.chatbotpenjualan.ui.components.CompactTouchTarget
import com.fikri.chatbotpenjualan.ui.components.PromoBadge
import com.fikri.chatbotpenjualan.ui.components.SapaMartIcons
import com.fikri.chatbotpenjualan.ui.illustration.MascotSize
import com.fikri.chatbotpenjualan.ui.illustration.SapaBotMascot
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.BorderCardFocus
import com.fikri.chatbotpenjualan.ui.theme.BorderSoft
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftDivider
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftInput
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftTint
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.LowStock
import com.fikri.chatbotpenjualan.ui.theme.Muted
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.PrimaryButtonDark
import com.fikri.chatbotpenjualan.ui.theme.SapaMartCustomShapes
import com.fikri.chatbotpenjualan.ui.theme.SapaMartElevation
import com.fikri.chatbotpenjualan.ui.theme.SapaMartGradients
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartSpacing
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.ShadowBlue
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk
import com.fikri.chatbotpenjualan.ui.theme.StatusDiprosesBg
import com.fikri.chatbotpenjualan.ui.theme.StatusSelesaiBg
import com.fikri.chatbotpenjualan.ui.theme.Success
import com.fikri.chatbotpenjualan.ui.theme.SurfaceMintSoft
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoftAlt
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoftCool
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoftInput
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintPale
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import com.fikri.chatbotpenjualan.ui.theme.WhiteGlass95
import kotlinx.coroutines.delay

/**
 * Layar Detail Produk SapaMart sesuai `ProductDetailScreen.tsx`:
 * header, gambar besar 236 dp, info lengkap + garansi, kartu tanya asisten AI,
 * dan bar bawah menempel dengan stepper `1..stok` serta flash tombol hijau 1400 ms.
 */
@Composable
fun ProductDetailScreen(
    produk: Produk,
    cartCount: Int,
    onBack: () -> Unit,
    onOpenCart: () -> Unit,
    onAddToCartWithQty: (Produk, Int) -> Unit,
    onAskAssistantAboutProduct: (Produk) -> Unit,
    modifier: Modifier = Modifier,
) {
    val maxStock = produk.stok.coerceAtLeast(1)
    var qty by remember(produk.id) { mutableIntStateOf(1) }
    if (qty > maxStock) {
        qty = maxStock
    }

    var addedToast by remember(produk.id) { mutableStateOf(false) }
    LaunchedEffect(addedToast) {
        if (addedToast) {
            delay(SapaMartMotion.DETAIL_ADD_FLASH_MS)
            addedToast = false
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            DetailTopBar(
                cartCount = cartCount,
                onBack = onBack,
                onOpenCart = onOpenCart,
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = SapaMartSpacing.screenHorizontal)
                    .padding(bottom = SapaMartSpacing.scrollBottomNavPadding)
                    .navigationBarsPadding(),
            ) {
                ProductHeroImage(produk = produk)

                Spacer(modifier = Modifier.height(16.dp))

                ProductMainInfoCard(produk = produk)

                Spacer(modifier = Modifier.height(14.dp))

                AskAssistantProductCard(
                    onClick = { onAskAssistantAboutProduct(produk) },
                )
            }
        }

        StickyAddToCartBar(
            qty = qty,
            maxStock = maxStock,
            addedToast = addedToast,
            onDecrease = { qty = (qty - 1).coerceAtLeast(1) },
            onIncrease = { qty = (qty + 1).coerceAtMost(maxStock) },
            onAddToCart = {
                onAddToCartWithQty(produk, qty)
                addedToast = true
            },
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}

@Composable
private fun DetailTopBar(
    cartCount: Int,
    onBack: () -> Unit,
    onOpenCart: () -> Unit,
) {
    val backInteraction = remember { MutableInteractionSource() }
    val isBackPressed by backInteraction.collectIsPressedAsState()
    val backScale by animateFloatAsState(
        targetValue = if (isBackPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "detailBackScale",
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
            contentAlignment = Alignment.Center,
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
            text = stringResource(R.string.detail_title),
            style = SapaMartTextStyles.headerTitleCompact,
        )

        CartHeaderButton(count = cartCount, onClick = onOpenCart)
    }
}

@Composable
private fun ProductHeroImage(produk: Produk) {
    val imageShape = SapaMartCustomShapes.detailImage
    val placeholderPainter = remember { ColorPainter(SurfaceSoftCool) }
    val isInPreview = LocalInspectionMode.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(236.dp)
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = imageShape,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(imageShape)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = SurfaceWhite, shape = imageShape),
    ) {
        if (isInPreview) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(SurfaceSoftCool),
            ) {
                Icon(
                    imageVector = SapaMartIcons.ShoppingBag,
                    contentDescription = produk.nama,
                    tint = Primary.copy(alpha = 0.35f),
                    modifier = Modifier.size(48.dp),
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

        if (produk.badge != null) {
            PromoBadge(
                badge = produk.badge,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(14.dp),
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp)
                .shadow(
                    elevation = 2.dp,
                    shape = CircleShape,
                    ambientColor = ShadowInk.copy(alpha = 0.12f),
                    spotColor = ShadowInk.copy(alpha = 0.12f),
                )
                .clip(CircleShape)
                .background(SurfaceWhite.copy(alpha = 0.90f))
                .padding(horizontal = 12.dp, vertical = 4.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.StarFilled,
                contentDescription = null,
                tint = Accent,
                modifier = Modifier.size(14.dp),
            )
            Text(
                text = produk.rating.toString(),
                style = SapaMartTextStyles.label,
                color = Ink,
            )
            Text(
                text = pluralStringResource(R.plurals.detail_sold_format, produk.terjual, produk.terjual),
                style = SapaMartTextStyles.label.copy(fontWeight = FontWeight.Normal),
                color = Muted,
            )
        }
    }
}

@Composable
private fun ProductMainInfoCard(produk: Produk) {
    val lowStock = produk.stok <= 10
    val stockBg = if (lowStock) StatusDiprosesBg else StatusSelesaiBg
    val stockColor = if (lowStock) LowStock else Success

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = SapaMartCustomShapes.contentCardLarge,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(SapaMartCustomShapes.contentCardLarge)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = BorderSoft, shape = SapaMartCustomShapes.contentCardLarge)
            .padding(16.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(SurfaceTint)
                    .padding(horizontal = 12.dp, vertical = 4.dp),
            ) {
                Text(
                    text = produk.kategoriNama,
                    style = SapaMartTextStyles.pillText,
                    color = Primary,
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .clip(CircleShape)
                    .background(stockBg)
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(stockColor),
                )
                Text(
                    text = pluralStringResource(R.plurals.detail_stock_available_format, produk.stok, produk.stok),
                    style = SapaMartTextStyles.pillText,
                    color = stockColor,
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = produk.nama,
            style = SapaMartTextStyles.productDetailTitle,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = formatRupiah(produk.harga),
                style = SapaMartTextStyles.productDetailPrice,
            )
            if (produk.hargaCoret != null) {
                Text(
                    text = formatRupiah(produk.hargaCoret),
                    style = SapaMartTextStyles.itemSubtitle.copy(fontWeight = FontWeight.Normal),
                    color = Muted,
                    textDecoration = TextDecoration.LineThrough,
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            produk.keunggulan.forEach { fitur ->
                Box(
                    modifier = Modifier
                        .clip(SapaMartCustomShapes.chipSmall)
                        .background(SurfaceSoftAlt)
                        .border(width = 1.dp, color = BorderSoftTint, shape = SapaMartCustomShapes.chipSmall)
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                ) {
                    Text(
                        text = fitur,
                        style = SapaMartTextStyles.pillText.copy(fontWeight = FontWeight.Medium),
                        color = Ink,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(thickness = 1.dp, color = BorderSoftDivider)
        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = stringResource(R.string.detail_description_title),
            style = SapaMartTextStyles.buttonMd,
            color = Ink,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = produk.deskripsi,
            style = SapaMartTextStyles.productDescription,
            color = Muted,
        )

        Spacer(modifier = Modifier.height(14.dp))

        val warrantyShape = SapaMartCustomShapes.buttonSmall
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clip(warrantyShape)
                .background(SurfaceMintSoft)
                .padding(horizontal = 12.dp, vertical = 8.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.ShieldCheck,
                contentDescription = null,
                tint = Success,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = produk.garansi,
                style = SapaMartTextStyles.label.copy(fontWeight = FontWeight.Medium),
                color = Success,
            )
        }
    }
}

@Composable
private fun AskAssistantProductCard(
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_CARD else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "askAssistantCardScale",
    )
    val borderColor by animateColorAsState(
        targetValue = if (isPressed) Primary else BorderCardFocus,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "askAssistantCardBorder",
    )

    val cardBrush = Brush.horizontalGradient(
        colors = listOf(SurfaceTint, SurfaceTintPale, SurfaceWhite),
    )
    val cardShape = SapaMartCustomShapes.contentCard
    val mascotBoxShape = SapaMartCustomShapes.buttonMedium

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = cardShape,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(cardShape)
            .background(cardBrush)
            .border(width = 1.dp, color = borderColor, shape = cardShape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(14.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .shadow(
                        elevation = 2.dp,
                        shape = mascotBoxShape,
                        ambientColor = ShadowInk.copy(alpha = 0.08f),
                        spotColor = ShadowInk.copy(alpha = 0.08f),
                    )
                    .clip(mascotBoxShape)
                    .background(SurfaceWhite),
            ) {
                SapaBotMascot(size = MascotSize.Sm)
            }

            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = stringResource(R.string.detail_ask_assistant_title),
                        style = SapaMartTextStyles.cardSectionTitle,
                        color = Ink,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    Icon(
                        imageVector = SapaMartIcons.Sparkles,
                        contentDescription = null,
                        tint = Primary,
                        modifier = Modifier.size(14.dp),
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = stringResource(R.string.detail_ask_assistant_subtitle),
                    style = SapaMartTextStyles.caption,
                )
            }
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(Primary),
        ) {
            Icon(
                imageVector = SapaMartIcons.ChevronRight,
                contentDescription = null,
                tint = SurfaceWhite,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun StickyAddToCartBar(
    qty: Int,
    maxStock: Int,
    addedToast: Boolean,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
    onAddToCart: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val ctaInteraction = remember { MutableInteractionSource() }
    val isCtaPressed by ctaInteraction.collectIsPressedAsState()
    val ctaScale by animateFloatAsState(
        targetValue = if (isCtaPressed && !addedToast) SapaMartMotion.PRESS_SCALE_LARGE else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "detailAddCtaScale",
    )
    val ctaBg by animateColorAsState(
        targetValue = when {
            addedToast -> Success
            isCtaPressed -> PrimaryButtonDark
            else -> Primary
        },
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "detailAddCtaBg",
    )

    val stepperShape = SapaMartCustomShapes.buttonMedium
    val ctaShape = SapaMartCustomShapes.buttonMedium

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
        HorizontalDivider(thickness = 1.dp, color = BorderSoftTint)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = SapaMartSpacing.screenHorizontal)
                .padding(top = 12.dp, bottom = 20.dp)
                .navigationBarsPadding(),
        ) {
            // Quantity Stepper (1..stok)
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
                        .height(48.dp)
                        .padding(horizontal = 4.dp),
                ) {
                    StepperMiniButton(
                        icon = SapaMartIcons.Minus,
                        description = stringResource(R.string.cd_decrease_qty),
                        enabled = qty > 1,
                        onClick = onDecrease,
                    )
                    Text(
                        text = qty.toString(),
                        style = SapaMartTextStyles.buttonLg,
                        color = Ink,
                        modifier = Modifier.widthIn(min = 20.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    )
                    StepperMiniButton(
                        icon = SapaMartIcons.Plus,
                        description = stringResource(R.string.cd_increase_qty),
                        enabled = qty < maxStock,
                        onClick = onIncrease,
                    )
                }
            }

            // Primary CTA: "Tambah ke Keranjang" -> hijau "Masuk Keranjang!" 1400 ms
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .graphicsLayer {
                        scaleX = ctaScale
                        scaleY = ctaScale
                    }
                    .then(
                        if (addedToast) {
                            Modifier
                        } else {
                            Modifier.shadow(
                                elevation = SapaMartElevation.blueGlow,
                                shape = ctaShape,
                                ambientColor = ShadowBlue.copy(alpha = 0.45f),
                                spotColor = ShadowBlue.copy(alpha = 0.45f),
                            )
                        },
                    )
                    .clip(ctaShape)
                    .background(ctaBg)
                    .clickable(
                        interactionSource = ctaInteraction,
                        indication = null,
                        role = Role.Button,
                        onClick = onAddToCart,
                    ),
            ) {
                AnimatedContent(
                    targetState = addedToast,
                    transitionSpec = {
                        (scaleIn(tween(180)) + fadeIn(tween(180)))
                            .togetherWith(scaleOut(tween(140)) + fadeOut(tween(140)))
                    },
                    label = "detailAddContent",
                ) { isAdded ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(
                            imageVector = if (isAdded) SapaMartIcons.Check else SapaMartIcons.ShoppingCart,
                            contentDescription = null,
                            tint = SurfaceWhite,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = stringResource(
                                if (isAdded) R.string.detail_added_toast else R.string.detail_add_to_cart,
                            ),
                            style = SapaMartTextStyles.buttonLg,
                            color = SurfaceWhite,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StepperMiniButton(
    icon: ImageVector,
    description: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val btnShape = SapaMartCustomShapes.chipSmall

    CompactTouchTarget(
        visualWidth = 40.dp,
        visualHeight = 48.dp,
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
                .size(32.dp)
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
                modifier = Modifier.size(14.dp),
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ProductDetailScreenPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            ProductDetailScreen(
                produk = MockSeedData.produkList[0],
                cartCount = 2,
                onBack = {},
                onOpenCart = {},
                onAddToCartWithQty = { _, _ -> },
                onAskAssistantAboutProduct = {},
            )
        }
    }
}
