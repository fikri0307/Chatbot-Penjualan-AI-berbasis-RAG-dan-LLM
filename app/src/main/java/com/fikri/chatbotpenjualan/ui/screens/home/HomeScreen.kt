package com.fikri.chatbotpenjualan.ui.screens.home

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.data.model.CategoryIconKey
import com.fikri.chatbotpenjualan.data.model.Kategori
import com.fikri.chatbotpenjualan.data.model.PastelTone
import com.fikri.chatbotpenjualan.data.model.Produk
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import com.fikri.chatbotpenjualan.ui.components.CartHeaderButton
import com.fikri.chatbotpenjualan.ui.components.CompactTouchTarget
import com.fikri.chatbotpenjualan.ui.components.ProductCard
import com.fikri.chatbotpenjualan.ui.components.SapaMartIcons
import com.fikri.chatbotpenjualan.ui.illustration.BrandLogo
import com.fikri.chatbotpenjualan.ui.illustration.CategoryTileIcon
import com.fikri.chatbotpenjualan.ui.illustration.MascotSize
import com.fikri.chatbotpenjualan.ui.illustration.SapaBotMascot
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.AccentHover
import com.fikri.chatbotpenjualan.ui.theme.BorderSoft
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftBlue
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
import com.fikri.chatbotpenjualan.ui.theme.ShadowBlue
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk
import com.fikri.chatbotpenjualan.ui.theme.SkyTop
import com.fikri.chatbotpenjualan.ui.theme.SurfaceActiveTile
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintHover
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import com.fikri.chatbotpenjualan.ui.illustration.CategoryIconKey as IllustrationIconKey
import com.fikri.chatbotpenjualan.ui.illustration.PastelTone as IllustrationPastelTone

/**
 * Layar Beranda SapaMart: header, search bar mengambang, banner hero SapaBot,
 * 4 ubin kategori pastel, chip kategori horizontal, grid produk 2 kolom, dan keadaan kosong.
 */
@Composable
fun HomeScreen(
    appName: String,
    userName: String,
    kategoriList: List<Kategori>,
    filteredProduk: List<Produk>,
    selectedKategoriId: String,
    searchQuery: String,
    cartCount: Int,
    onSelectKategori: (kategoriId: String, toggleIfActive: Boolean) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onOpenCart: () -> Unit,
    onSelectProduk: (Produk) -> Unit,
    onAddToCart: (Produk) -> Unit,
    onStartChat: (initialQuestion: String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val pastelTiles = remember(kategoriList) { kategoriList.filter { it.id != "semua" } }
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .statusBarsPadding()
            .padding(bottom = SapaMartSpacing.scrollBottomNavPadding)
            .navigationBarsPadding(),
    ) {
        HomeHeader(
            appName = appName,
            userName = userName,
            cartCount = cartCount,
            onOpenCart = onOpenCart,
        )

        Spacer(modifier = Modifier.height(4.dp))

        HomeSearchBar(
            query = searchQuery,
            onQueryChange = onSearchQueryChange,
            onStartChat = onStartChat,
        )

        Spacer(modifier = Modifier.height(16.dp))

        HeroBannerCard(
            onStartChat = { onStartChat(null) },
        )

        Spacer(modifier = Modifier.height(20.dp))

        PastelCategoryTilesGrid(
            tiles = pastelTiles,
            selectedKategoriId = selectedKategoriId,
            onTileClick = { id -> onSelectKategori(id, true) },
        )

        Spacer(modifier = Modifier.height(16.dp))

        CategoryChipsRow(
            kategoriList = kategoriList,
            selectedKategoriId = selectedKategoriId,
            onChipClick = { id -> onSelectKategori(id, false) },
        )

        Spacer(modifier = Modifier.height(20.dp))

        val emptyPrompt = stringResource(R.string.home_empty_ai_prompt, searchQuery.trim())
        BestSellersSection(
            filteredProduk = filteredProduk,
            selectedKategoriId = selectedKategoriId,
            searchQuery = searchQuery,
            onResetCategory = { onSelectKategori("semua", false) },
            onSelectProduk = onSelectProduk,
            onAddToCart = onAddToCart,
            onAskAssistant = {
                onStartChat(emptyPrompt)
            },
        )
    }
}

@Composable
private fun HomeHeader(
    appName: String,
    userName: String,
    cartCount: Int,
    onOpenCart: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = SapaMartSpacing.screenHorizontal)
            .padding(top = 8.dp, bottom = 12.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f),
        ) {
            Box(
                modifier = Modifier
                    .shadow(
                        elevation = SapaMartElevation.soft,
                        shape = CircleShape,
                        ambientColor = ShadowInk.copy(alpha = 0.08f),
                        spotColor = ShadowInk.copy(alpha = 0.08f),
                    )
                    .clip(CircleShape),
            ) {
                BrandLogo(size = 40.dp)
            }

            Column {
                Text(
                    text = stringResource(R.string.home_brand_subtitle, appName),
                    style = SapaMartTextStyles.brandSubtitle,
                    color = Ink.copy(alpha = 0.75f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = stringResource(R.string.home_greeting, userName),
                    style = SapaMartTextStyles.greeting,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        CartHeaderButton(count = cartCount, onClick = onOpenCart)
    }
}

@Composable
private fun HomeSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onStartChat: (String?) -> Unit,
) {
    val searchShape = SapaMartCustomShapes.productCard
    val trimmed = query.trim()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = SapaMartSpacing.screenHorizontal),
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .shadow(
                    elevation = SapaMartElevation.float,
                    shape = searchShape,
                    ambientColor = ShadowInk.copy(alpha = 0.13f),
                    spotColor = ShadowBlue.copy(alpha = 0.08f),
                )
                .clip(searchShape)
                .background(SurfaceWhite)
                .border(width = 1.dp, color = SurfaceWhite.copy(alpha = 0.8f), shape = searchShape),
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 48.dp)
                .padding(start = 16.dp, end = 8.dp, top = 6.dp, bottom = 6.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.Search,
                contentDescription = null,
                tint = Muted,
                modifier = Modifier.size(18.dp),
            )

            BasicTextField(
                value = query,
                onValueChange = onQueryChange,
                singleLine = true,
                textStyle = SapaMartTextStyles.body,
                cursorBrush = SolidColor(Primary),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        if (trimmed.isNotEmpty()) {
                            onStartChat(trimmed)
                        }
                    },
                ),
                decorationBox = { innerTextField ->
                    Box(contentAlignment = Alignment.CenterStart) {
                        if (query.isEmpty()) {
                            Text(
                                text = stringResource(R.string.home_search_placeholder),
                                style = SapaMartTextStyles.body.copy(color = Muted),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        innerTextField()
                    }
                },
                modifier = Modifier.weight(1f),
            )

            if (query.isNotEmpty()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    val clearLabel = stringResource(R.string.home_search_clear_cd)
                    CompactTouchTarget(
                        visualWidth = 36.dp,
                        visualHeight = 36.dp,
                        contentDescription = clearLabel,
                        onClick = { onQueryChange("") },
                    ) {
                        Icon(
                            imageVector = SapaMartIcons.X,
                            contentDescription = null,
                            tint = Muted,
                            modifier = Modifier.size(16.dp),
                        )
                    }

                    SearchAiPillButton(
                        label = stringResource(R.string.home_search_ask_ai),
                        backgroundColor = Primary,
                        contentColor = SurfaceWhite,
                        onClick = {
                            if (trimmed.isNotEmpty()) {
                                onStartChat(trimmed)
                            }
                        },
                    )
                }
            } else {
                SearchAiPillButton(
                    label = stringResource(R.string.home_search_ai_short),
                    backgroundColor = SurfaceTint,
                    contentColor = Primary,
                    pressedColor = SurfaceTintHover,
                    onClick = { onStartChat(null) },
                )
            }
        }
    }
}

@Composable
private fun SearchAiPillButton(
    label: String,
    backgroundColor: Color,
    contentColor: Color,
    pressedColor: Color = backgroundColor,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "searchAiPillScale",
    )
    val bg by animateColorAsState(
        targetValue = if (isPressed) pressedColor else backgroundColor,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "searchAiPillBg",
    )
    val shape = SapaMartCustomShapes.buttonSmall

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .background(bg)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(horizontal = 10.dp, vertical = 6.dp),
    ) {
        Icon(
            imageVector = SapaMartIcons.Sparkles,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(12.dp),
        )
        Text(
            text = label,
            style = SapaMartTextStyles.pillText,
            color = contentColor,
        )
    }
}

@Composable
private fun HeroBannerCard(
    onStartChat: () -> Unit,
) {
    val ctaInteraction = remember { MutableInteractionSource() }
    val isCtaPressed by ctaInteraction.collectIsPressedAsState()
    val ctaScale by animateFloatAsState(
        targetValue = if (isCtaPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "heroCtaScale",
    )
    val ctaBg by animateColorAsState(
        targetValue = if (isCtaPressed) AccentHover else Accent,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "heroCtaBg",
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = SapaMartSpacing.screenHorizontal)
            .shadow(
                elevation = SapaMartElevation.float,
                shape = SapaMartCustomShapes.heroBanner,
                ambientColor = ShadowInk.copy(alpha = 0.13f),
                spotColor = ShadowBlue.copy(alpha = 0.14f),
            )
            .clip(SapaMartCustomShapes.heroBanner)
            .background(SapaMartGradients.heroBanner),
    ) {
        // Orb cahaya lembut dekoratif (pengganti blur CSS tanpa memburamkan isi kartu)
        Canvas(modifier = Modifier.matchParentSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SurfaceWhite.copy(alpha = 0.18f), Color.Transparent),
                    center = Offset(size.width - 24.dp.toPx(), 12.dp.toPx()),
                    radius = 76.dp.toPx(),
                ),
                radius = 76.dp.toPx(),
                center = Offset(size.width - 24.dp.toPx(), 12.dp.toPx()),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SkyTop.copy(alpha = 0.28f), Color.Transparent),
                    center = Offset(size.width - 104.dp.toPx(), size.height - 10.dp.toPx()),
                    radius = 52.dp.toPx(),
                ),
                radius = 52.dp.toPx(),
                center = Offset(size.width - 104.dp.toPx(), size.height - 10.dp.toPx()),
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 6.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(SurfaceWhite.copy(alpha = 0.20f))
                        .padding(horizontal = 10.dp, vertical = 3.dp),
                ) {
                    Icon(
                        imageVector = SapaMartIcons.Sparkles,
                        contentDescription = null,
                        tint = Accent,
                        modifier = Modifier.size(12.dp),
                    )
                    Text(
                        text = stringResource(R.string.home_hero_badge),
                        style = SapaMartTextStyles.heroEyebrow,
                        color = SurfaceWhite,
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.home_hero_title),
                    style = SapaMartTextStyles.headerTitle,
                    color = SurfaceWhite,
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = stringResource(R.string.home_hero_subtitle),
                    style = SapaMartTextStyles.bannerBody,
                    color = SurfaceWhite.copy(alpha = 0.85f),
                )

                Spacer(modifier = Modifier.height(12.dp))

                val ctaShape = RoundedCornerShape(SapaMartRadius.ragDetailCard)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .graphicsLayer {
                            scaleX = ctaScale
                            scaleY = ctaScale
                        }
                        .shadow(
                            elevation = 3.dp,
                            shape = ctaShape,
                            ambientColor = ShadowInk.copy(alpha = 0.14f),
                            spotColor = ShadowInk.copy(alpha = 0.14f),
                        )
                        .clip(ctaShape)
                        .background(ctaBg)
                        .clickable(
                            interactionSource = ctaInteraction,
                            indication = null,
                            role = Role.Button,
                            onClick = onStartChat,
                        )
                        .padding(horizontal = 16.dp, vertical = 9.dp),
                ) {
                    Text(
                        text = stringResource(R.string.home_hero_cta),
                        style = SapaMartTextStyles.bodySmallBold,
                        color = Ink,
                    )
                    Icon(
                        imageVector = SapaMartIcons.ArrowRight,
                        contentDescription = null,
                        tint = Ink,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }

            SapaBotMascot(
                size = MascotSize.Hero,
                animated = true,
            )
        }
    }
}

@Composable
private fun PastelCategoryTilesGrid(
    tiles: List<Kategori>,
    selectedKategoriId: String,
    onTileClick: (String) -> Unit,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(SapaMartSpacing.categoryGridGap),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = SapaMartSpacing.screenHorizontal),
    ) {
        tiles.forEach { kat ->
            val isActive = selectedKategoriId == kat.id
            val interactionSource = remember { MutableInteractionSource() }
            val isPressed by interactionSource.collectIsPressedAsState()

            val scale by animateFloatAsState(
                targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
                label = "categoryTilePressScale",
            )
            val bgColor by animateColorAsState(
                targetValue = if (isActive) SurfaceActiveTile else SurfaceWhite,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                label = "categoryTileBg",
            )
            val borderColor by animateColorAsState(
                targetValue = if (isActive) Primary else BorderSoft,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                label = "categoryTileBorder",
            )
            val labelColor by animateColorAsState(
                targetValue = if (isActive) Primary else Ink,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                label = "categoryTileText",
            )

            val tileShape = RoundedCornerShape(SapaMartRadius.buttonLarge)

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .weight(1f)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                    }
                    .shadow(
                        elevation = SapaMartElevation.soft,
                        shape = tileShape,
                        ambientColor = ShadowInk.copy(alpha = 0.08f),
                        spotColor = ShadowInk.copy(alpha = 0.08f),
                    )
                    .clip(tileShape)
                    .background(bgColor)
                    .border(width = 1.dp, color = borderColor, shape = tileShape)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        role = Role.Tab,
                        onClick = { onTileClick(kat.id) },
                    )
                    .padding(vertical = 10.dp, horizontal = 6.dp),
            ) {
                CategoryTileIcon(
                    pastel = kat.pastel.toIllustrationTone(),
                    iconKey = kat.iconKey.toIllustrationKey(),
                    active = isActive,
                )
                Text(
                    text = kat.nama,
                    style = SapaMartTextStyles.categoryTileLabel.copy(
                        fontWeight = if (isActive) FontWeight.Bold else FontWeight.SemiBold,
                    ),
                    color = labelColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun CategoryChipsRow(
    kategoriList: List<Kategori>,
    selectedKategoriId: String,
    onChipClick: (String) -> Unit,
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = SapaMartSpacing.screenHorizontal),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(items = kategoriList, key = { it.id }) { kat ->
            val active = selectedKategoriId == kat.id
            val bgColor by animateColorAsState(
                targetValue = if (active) Primary else SurfaceWhite,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                label = "categoryChipBg",
            )
            val textColor by animateColorAsState(
                targetValue = if (active) SurfaceWhite else Muted,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                label = "categoryChipText",
            )
            val borderColor by animateColorAsState(
                targetValue = if (active) Color.Transparent else BorderSoftBlue,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                label = "categoryChipBorder",
            )

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(bgColor)
                    .border(width = 1.dp, color = borderColor, shape = CircleShape)
                    .clickable(
                        role = Role.Tab,
                        onClick = { onChipClick(kat.id) },
                    )
                    .padding(horizontal = 14.dp, vertical = 7.dp),
            ) {
                Text(
                    text = kat.nama,
                    style = SapaMartTextStyles.bodySmallSemiBold.copy(
                        fontWeight = if (active) FontWeight.SemiBold else FontWeight.Medium,
                    ),
                    color = textColor,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun BestSellersSection(
    filteredProduk: List<Produk>,
    selectedKategoriId: String,
    searchQuery: String,
    onResetCategory: () -> Unit,
    onSelectProduk: (Produk) -> Unit,
    onAddToCart: (Produk) -> Unit,
    onAskAssistant: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = SapaMartSpacing.screenHorizontal),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.home_best_sellers_title),
                    style = SapaMartTextStyles.sectionHeading,
                )
                Text(
                    text = stringResource(R.string.home_best_sellers_subtitle),
                    style = SapaMartTextStyles.caption,
                )
            }

            if (selectedKategoriId != "semua") {
                Box(
                    contentAlignment = Alignment.CenterEnd,
                    modifier = Modifier
                        .defaultMinSize(minHeight = SapaMartSpacing.minTouchTarget)
                        .clickable(role = Role.Button, onClick = onResetCategory)
                        .padding(start = 12.dp),
                ) {
                    Text(
                        text = stringResource(R.string.home_see_all),
                        style = SapaMartTextStyles.label,
                        color = Primary,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (filteredProduk.isEmpty()) {
            EmptySearchResultCard(
                searchQuery = searchQuery,
                onAskAssistant = onAskAssistant,
            )
        } else {
            val rows = remember(filteredProduk) { filteredProduk.chunked(2) }
            Column(verticalArrangement = Arrangement.spacedBy(SapaMartSpacing.productGridGap)) {
                rows.forEach { rowItems ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(SapaMartSpacing.productGridGap),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Max),
                    ) {
                        ProductCard(
                            produk = rowItems[0],
                            onSelect = onSelectProduk,
                            onAddToCart = onAddToCart,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                        )
                        if (rowItems.size > 1) {
                            ProductCard(
                                produk = rowItems[1],
                                onSelect = onSelectProduk,
                                onAddToCart = onAddToCart,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight(),
                            )
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptySearchResultCard(
    searchQuery: String,
    onAskAssistant: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "emptyCtaScale",
    )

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
            .padding(24.dp),
    ) {
        Text(
            text = stringResource(R.string.home_empty_title, searchQuery),
            style = SapaMartTextStyles.buttonMd,
            color = Ink,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = stringResource(R.string.home_empty_subtitle),
            style = SapaMartTextStyles.label.copy(fontWeight = FontWeight.Normal),
            color = Muted,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(12.dp))

        val ctaShape = RoundedCornerShape(SapaMartRadius.ragDetailCard)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .clip(ctaShape)
                .background(Primary)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    role = Role.Button,
                    onClick = onAskAssistant,
                )
                .padding(horizontal = 16.dp, vertical = 9.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.Sparkles,
                contentDescription = null,
                tint = SurfaceWhite,
                modifier = Modifier.size(14.dp),
            )
            Text(
                text = stringResource(R.string.home_empty_cta),
                style = SapaMartTextStyles.bodySmallSemiBold,
                color = SurfaceWhite,
            )
        }
    }
}

private fun PastelTone.toIllustrationTone(): IllustrationPastelTone = when (this) {
    PastelTone.Sky -> IllustrationPastelTone.Sky
    PastelTone.Mint -> IllustrationPastelTone.Mint
    PastelTone.Peach -> IllustrationPastelTone.Peach
    PastelTone.Lavender -> IllustrationPastelTone.Lavender
    PastelTone.Yellow -> IllustrationPastelTone.Yellow
}

private fun CategoryIconKey.toIllustrationKey(): IllustrationIconKey = when (this) {
    CategoryIconKey.All -> IllustrationIconKey.All
    CategoryIconKey.Audio -> IllustrationIconKey.Audio
    CategoryIconKey.Skincare -> IllustrationIconKey.Skincare
    CategoryIconKey.Home -> IllustrationIconKey.Home
    CategoryIconKey.Desk -> IllustrationIconKey.Desk
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun HomeScreenPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            HomeScreen(
                appName = "SapaMart",
                userName = "Nadia",
                kategoriList = MockSeedData.kategoriList,
                filteredProduk = MockSeedData.produkList,
                selectedKategoriId = "semua",
                searchQuery = "",
                cartCount = 2,
                onSelectKategori = { _, _ -> },
                onSearchQueryChange = {},
                onOpenCart = {},
                onSelectProduk = {},
                onAddToCart = {},
                onStartChat = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun HomeScreenEmptyPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            HomeScreen(
                appName = "SapaMart",
                userName = "Nadia",
                kategoriList = MockSeedData.kategoriList,
                filteredProduk = emptyList(),
                selectedKategoriId = "elektronik",
                searchQuery = "speaker bluetooth",
                cartCount = 0,
                onSelectKategori = { _, _ -> },
                onSearchQueryChange = {},
                onOpenCart = {},
                onSelectProduk = {},
                onAddToCart = {},
                onStartChat = {},
            )
        }
    }
}
