package com.fikri.chatbotpenjualan.ui.components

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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.data.formatRupiah
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.BorderSoft
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftDivider
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.LowStock
import com.fikri.chatbotpenjualan.ui.theme.Muted
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.PrimaryDark
import com.fikri.chatbotpenjualan.ui.theme.SapaMartCustomShapes
import com.fikri.chatbotpenjualan.ui.theme.SapaMartElevation
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartRadius
import com.fikri.chatbotpenjualan.ui.theme.SapaMartSpacing
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk
import com.fikri.chatbotpenjualan.ui.theme.Success
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoftCool
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import kotlinx.coroutines.delay

/**
 * Kartu produk 2-kolom dengan gambar 124 dp, badge promo, status stok, rating,
 * harga + harga coret, serta tombol tambah yang berubah hijau 900 ms saat ditekan.
 */
@Composable
fun ProductCard(
    produk: Produk,
    onSelect: (Produk) -> Unit,
    onAddToCart: (Produk) -> Unit,
    modifier: Modifier = Modifier,
) {
    val cardInteraction = remember { MutableInteractionSource() }
    val isCardPressed by cardInteraction.collectIsPressedAsState()
    val cardScale by animateFloatAsState(
        targetValue = if (isCardPressed) SapaMartMotion.PRESS_SCALE_CARD else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "productCardScale",
    )

    var justAdded by remember(produk.id) { mutableStateOf(false) }
    LaunchedEffect(justAdded) {
        if (justAdded) {
            delay(SapaMartMotion.PRODUCT_ADD_FLASH_MS)
            justAdded = false
        }
    }

    val lowStock = produk.stok <= 10
    val imageShape = RoundedCornerShape(SapaMartRadius.categoryTileIcon)
    val placeholderPainter = remember { ColorPainter(SurfaceSoftCool) }
    val isInPreview = LocalInspectionMode.current

    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .graphicsLayer {
                scaleX = cardScale
                scaleY = cardScale
            }
            .shadow(
                elevation = SapaMartElevation.soft,
                shape = SapaMartCustomShapes.productCard,
                ambientColor = ShadowInk.copy(alpha = 0.08f),
                spotColor = ShadowInk.copy(alpha = 0.08f),
            )
            .clip(SapaMartCustomShapes.productCard)
            .background(SurfaceWhite)
            .border(width = 1.dp, color = BorderSoft, shape = SapaMartCustomShapes.productCard)
            .clickable(
                interactionSource = cardInteraction,
                indication = null,
                onClick = { onSelect(produk) },
            )
            .padding(10.dp),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(124.dp)
                    .clip(imageShape)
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
                            modifier = Modifier.size(32.dp),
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
                            .padding(8.dp),
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Column(modifier = Modifier.padding(horizontal = 2.dp)) {
                Text(
                    text = produk.nama,
                    style = SapaMartTextStyles.productCardTitle,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.defaultMinSize(minHeight = 34.dp),
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.stock_label_format, produk.stok),
                        style = SapaMartTextStyles.metaMedium,
                        color = if (lowStock) LowStock else Success,
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Icon(
                            imageVector = SapaMartIcons.StarFilled,
                            contentDescription = null,
                            tint = Accent,
                            modifier = Modifier.size(12.dp),
                        )
                        Text(
                            text = produk.rating.toString(),
                            style = SapaMartTextStyles.meta,
                            color = Muted,
                        )
                    }
                }
            }
        }

        Column(modifier = Modifier.padding(top = 8.dp)) {
            HorizontalDivider(thickness = 1.dp, color = BorderSoftDivider)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, start = 2.dp),
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = formatRupiah(produk.harga),
                        style = SapaMartTextStyles.buttonLg,
                        color = Primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (produk.hargaCoret != null) {
                        Text(
                            text = formatRupiah(produk.hargaCoret),
                            style = SapaMartTextStyles.priceStrikethrough,
                            textDecoration = TextDecoration.LineThrough,
                            maxLines = 1,
                        )
                    }
                }

                AddToCartMiniButton(
                    productName = produk.nama,
                    justAdded = justAdded,
                    onClick = {
                        onAddToCart(produk)
                        justAdded = true
                    },
                )
            }
        }
    }
}

@Composable
private fun AddToCartMiniButton(
    productName: String,
    justAdded: Boolean,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val addDescription = if (justAdded) {
        stringResource(R.string.cd_added_to_cart)
    } else {
        stringResource(R.string.cd_add_to_cart, productName)
    }

    val scale by animateFloatAsState(
        targetValue = when {
            justAdded -> SapaMartMotion.ACTIVE_POP_SCALE
            isPressed -> SapaMartMotion.PRESS_SCALE_SMALL
            else -> 1f
        },
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "addMiniButtonScale",
    )

    val bgColor by animateColorAsState(
        targetValue = when {
            justAdded -> Success
            isPressed -> PrimaryDark
            else -> Primary
        },
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "addMiniButtonBg",
    )

    val buttonShape = RoundedCornerShape(SapaMartRadius.chipSmall)

    Box(
        contentAlignment = Alignment.CenterEnd,
        modifier = Modifier
            .defaultMinSize(
                minWidth = SapaMartSpacing.minTouchTarget,
                minHeight = SapaMartSpacing.minTouchTarget,
            )
            .semantics { contentDescription = addDescription }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            ),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(32.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .shadow(
                    elevation = 2.dp,
                    shape = buttonShape,
                    ambientColor = ShadowInk.copy(alpha = 0.14f),
                    spotColor = ShadowInk.copy(alpha = 0.14f),
                )
                .clip(buttonShape)
                .background(bgColor),
        ) {
            AnimatedContent(
                targetState = justAdded,
                transitionSpec = {
                    (scaleIn(tween(150)) + fadeIn(tween(150)))
                        .togetherWith(scaleOut(tween(120)) + fadeOut(tween(120)))
                },
                label = "addMiniIcon",
            ) { added ->
                Icon(
                    imageVector = if (added) SapaMartIcons.Check else SapaMartIcons.Plus,
                    contentDescription = null,
                    tint = SurfaceWhite,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ProductCardPreview() {
    SapaMartTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(SapaMartSpacing.productGridGap),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(SapaMartSpacing.productGridGap),
            ) {
                // Badge Terlaris + harga coret + stok normal (>10)
                ProductCard(
                    produk = MockSeedData.produkList[0],
                    onSelect = {},
                    onAddToCart = {},
                    modifier = Modifier.weight(1f),
                )
                // Badge Promo + stok rendah (<=10)
                ProductCard(
                    produk = MockSeedData.produkList[3],
                    onSelect = {},
                    onAddToCart = {},
                    modifier = Modifier.weight(1f),
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(SapaMartSpacing.productGridGap),
            ) {
                // Tanpa badge & tanpa harga coret
                ProductCard(
                    produk = MockSeedData.produkList[4].copy(badge = null),
                    onSelect = {},
                    onAddToCart = {},
                    modifier = Modifier.weight(1f),
                )
                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}
