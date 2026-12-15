package com.fikri.chatbotpenjualan.ui.screens.history

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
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
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.data.model.PengirimPesan
import com.fikri.chatbotpenjualan.data.model.Percakapan
import com.fikri.chatbotpenjualan.data.repository.MockSeedData
import com.fikri.chatbotpenjualan.ui.components.CompactTouchTarget
import com.fikri.chatbotpenjualan.ui.components.SapaMartIcons
import com.fikri.chatbotpenjualan.ui.components.StatusChip
import com.fikri.chatbotpenjualan.ui.illustration.EmptyChatIllustration
import com.fikri.chatbotpenjualan.ui.illustration.MascotSize
import com.fikri.chatbotpenjualan.ui.illustration.SapaBotMascot
import com.fikri.chatbotpenjualan.ui.screens.chat.ChatHistoryFilter
import com.fikri.chatbotpenjualan.ui.theme.BorderCardFocus
import com.fikri.chatbotpenjualan.ui.theme.BorderSoft
import com.fikri.chatbotpenjualan.ui.theme.BorderSoftBlue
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
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoft
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite

/**
 * Layar Riwayat Percakapan SapaMart sesuai `ChatHistoryScreen.tsx`:
 * pencarian sesi chat, 4 chip filter (termasuk "Contoh Kosong"), keadaan kosong
 * dengan `EmptyChatIllustration`, dan daftar kartu percakapan.
 */
@Composable
fun ChatHistoryScreen(
    filteredPercakapan: List<Percakapan>,
    query: String,
    activeFilter: ChatHistoryFilter,
    onQueryChange: (String) -> Unit,
    onSelectFilter: (ChatHistoryFilter) -> Unit,
    onSelectPercakapan: (String) -> Unit,
    onStartNewChat: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .padding(bottom = SapaMartSpacing.scrollBottomNavPadding)
            .navigationBarsPadding(),
    ) {
        ChatHistoryHeader(onStartNewChat = onStartNewChat)

        ChatHistorySearchBar(
            query = query,
            onQueryChange = onQueryChange,
        )

        Spacer(modifier = Modifier.height(14.dp))

        ChatHistoryFilterRow(
            activeFilter = activeFilter,
            onSelectFilter = onSelectFilter,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = SapaMartSpacing.screenHorizontal),
        ) {
            if (filteredPercakapan.isEmpty()) {
                EmptyChatHistoryCard(
                    query = query,
                    onStartNewChat = {
                        onQueryChange("")
                        onSelectFilter(ChatHistoryFilter.Semua)
                        onStartNewChat()
                    },
                )
            } else {
                filteredPercakapan.forEach { conv ->
                    ConversationHistoryCard(
                        percakapan = conv,
                        onClick = { onSelectPercakapan(conv.id) },
                    )
                }
            }
        }
    }
}

@Composable
private fun ChatHistoryHeader(
    onStartNewChat: () -> Unit,
) {
    val newInteraction = remember { MutableInteractionSource() }
    val isPressed by newInteraction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "historyNewChatScale",
    )
    val newChatLabel = stringResource(R.string.cd_new_chat)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = SapaMartSpacing.screenHorizontal)
            .padding(top = 8.dp, bottom = 12.dp),
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(R.string.chat_history_title),
                style = SapaMartTextStyles.screenTitle,
            )
            Text(
                text = stringResource(R.string.chat_history_subtitle),
                style = SapaMartTextStyles.caption,
            )
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .defaultMinSize(
                    minWidth = SapaMartSpacing.minTouchTarget,
                    minHeight = SapaMartSpacing.minTouchTarget,
                )
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .semantics { contentDescription = newChatLabel }
                .clickable(
                    interactionSource = newInteraction,
                    indication = null,
                    role = Role.Button,
                    onClick = onStartNewChat,
                ),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .shadow(
                        elevation = SapaMartElevation.blueGlow,
                        shape = CircleShape,
                        ambientColor = ShadowBlue.copy(alpha = 0.45f),
                        spotColor = ShadowBlue.copy(alpha = 0.45f),
                    )
                    .clip(CircleShape)
                    .background(Primary),
            ) {
                Icon(
                    imageVector = SapaMartIcons.MessageSquarePlus,
                    contentDescription = null,
                    tint = SurfaceWhite,
                    modifier = Modifier.size(19.dp),
                )
            }
        }
    }
}

@Composable
private fun ChatHistorySearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
) {
    val searchShape = SapaMartCustomShapes.buttonLarge
    val clearLabel = stringResource(R.string.cd_clear_search)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = SapaMartSpacing.screenHorizontal),
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .shadow(
                    elevation = SapaMartElevation.soft,
                    shape = searchShape,
                    ambientColor = ShadowInk.copy(alpha = 0.08f),
                    spotColor = ShadowInk.copy(alpha = 0.08f),
                )
                .clip(searchShape)
                .background(SurfaceWhite)
                .border(width = 1.dp, color = SurfaceWhite, shape = searchShape),
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 44.dp)
                .padding(horizontal = 14.dp, vertical = 10.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.Search,
                contentDescription = null,
                tint = Muted,
                modifier = Modifier.size(16.dp),
            )

            BasicTextField(
                value = query,
                onValueChange = onQueryChange,
                singleLine = true,
                textStyle = SapaMartTextStyles.body,
                cursorBrush = SolidColor(Primary),
                decorationBox = { innerTextField ->
                    Box(contentAlignment = Alignment.CenterStart) {
                        if (query.isEmpty()) {
                            Text(
                                text = stringResource(R.string.chat_history_search_placeholder),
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
                CompactTouchTarget(
                    visualWidth = 28.dp,
                    visualHeight = 28.dp,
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
            }
        }
    }
}

@Composable
private fun ChatHistoryFilterRow(
    activeFilter: ChatHistoryFilter,
    onSelectFilter: (ChatHistoryFilter) -> Unit,
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = SapaMartSpacing.screenHorizontal),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(items = ChatHistoryFilter.entries, key = { it.name }) { tab ->
            val isActive = activeFilter == tab
            val label = when (tab) {
                ChatHistoryFilter.Semua -> stringResource(R.string.chat_history_filter_all)
                ChatHistoryFilter.Berlangsung -> stringResource(R.string.status_berlangsung)
                ChatHistoryFilter.Selesai -> stringResource(R.string.status_selesai)
                ChatHistoryFilter.Kosong -> stringResource(R.string.chat_history_filter_empty)
            }
            val bgColor by animateColorAsState(
                targetValue = if (isActive) Primary else SurfaceWhite,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                label = "historyTabBg",
            )
            val textColor by animateColorAsState(
                targetValue = if (isActive) SurfaceWhite else Muted,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                label = "historyTabText",
            )
            val borderColor by animateColorAsState(
                targetValue = if (isActive) Color.Transparent else BorderSoftBlue,
                animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
                label = "historyTabBorder",
            )

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(bgColor)
                    .border(width = 1.dp, color = borderColor, shape = CircleShape)
                    .clickable(role = Role.Tab, onClick = { onSelectFilter(tab) })
                    .padding(horizontal = 14.dp, vertical = 7.dp),
            ) {
                Text(
                    text = label,
                    style = SapaMartTextStyles.label.copy(
                        fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Medium,
                    ),
                    color = textColor,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun EmptyChatHistoryCard(
    query: String,
    onStartNewChat: () -> Unit,
) {
    val ctaInteraction = remember { MutableInteractionSource() }
    val isPressed by ctaInteraction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "emptyChatCtaScale",
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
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
            .padding(horizontal = 24.dp, vertical = 32.dp),
    ) {
        EmptyChatIllustration()

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = stringResource(R.string.chat_history_empty_title),
            style = SapaMartTextStyles.cardTitleLarge,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = if (query.isNotBlank()) {
                stringResource(R.string.chat_history_empty_query, query)
            } else {
                stringResource(R.string.chat_history_empty_default)
            },
            style = SapaMartTextStyles.emptyBody,
            color = Muted,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 240.dp),
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .defaultMinSize(minHeight = SapaMartSpacing.minTouchTarget)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
                .shadow(
                    elevation = SapaMartElevation.blueGlow,
                    shape = SapaMartCustomShapes.buttonMedium,
                    ambientColor = ShadowBlue.copy(alpha = 0.45f),
                    spotColor = ShadowBlue.copy(alpha = 0.45f),
                )
                .clip(SapaMartCustomShapes.buttonMedium)
                .background(Primary)
                .clickable(
                    interactionSource = ctaInteraction,
                    indication = null,
                    role = Role.Button,
                    onClick = onStartNewChat,
                )
                .padding(horizontal = 16.dp, vertical = 10.dp),
        ) {
            Icon(
                imageVector = SapaMartIcons.Sparkles,
                contentDescription = null,
                tint = SurfaceWhite,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = stringResource(R.string.chat_history_empty_cta),
                style = SapaMartTextStyles.itemTitle,
                color = SurfaceWhite,
            )
        }
    }
}

@Composable
private fun ConversationHistoryCard(
    percakapan: Percakapan,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_CARD else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "convCardScale",
    )
    val borderColor by animateColorAsState(
        targetValue = if (isPressed) BorderCardFocus else BorderSoft,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "convCardBorder",
    )

    val firstPreview = remember(percakapan.pesan) {
        percakapan.pesan.firstOrNull { it.pengirim == PengirimPesan.User }?.teks
            ?: percakapan.pesan.firstOrNull()?.teks.orEmpty()
    }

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
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
            ) {
                val avatarShape = SapaMartCustomShapes.chatHistoryAvatar
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(avatarShape)
                        .background(SurfaceTint),
                ) {
                    SapaBotMascot(size = MascotSize.Xs)
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(
                            R.string.chat_history_date_id,
                            percakapan.tanggal,
                            percakapan.id,
                        ),
                        style = SapaMartTextStyles.metaMedium,
                        color = Muted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = percakapan.judul,
                        style = SapaMartTextStyles.cardTitle,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            StatusChip(status = percakapan.status)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(SapaMartCustomShapes.buttonSmall)
                .background(SurfaceSoft)
                .padding(horizontal = 12.dp, vertical = 8.dp),
        ) {
            Text(
                text = stringResource(R.string.chat_rag_quote, firstPreview),
                style = SapaMartTextStyles.historyPreview,
                color = Muted,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = pluralStringResource(
                    R.plurals.chat_history_footer,
                    percakapan.pesan.size,
                    percakapan.pesan.size,
                    percakapan.waktuTerakhir,
                ),
                style = SapaMartTextStyles.helper,
                color = Muted,
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = stringResource(R.string.chat_history_open_chat),
                    style = SapaMartTextStyles.pillText,
                    color = Primary,
                )
                Icon(
                    imageVector = SapaMartIcons.ChevronRight,
                    contentDescription = null,
                    tint = Primary,
                    modifier = Modifier.size(14.dp),
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ChatHistoryListPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            ChatHistoryScreen(
                filteredPercakapan = MockSeedData.initialPercakapan,
                query = "",
                activeFilter = ChatHistoryFilter.Semua,
                onQueryChange = {},
                onSelectFilter = {},
                onSelectPercakapan = {},
                onStartNewChat = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ChatHistoryEmptyPreview() {
    SapaMartTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(SapaMartGradients.appSkyBg),
        ) {
            ChatHistoryScreen(
                filteredPercakapan = emptyList(),
                query = "",
                activeFilter = ChatHistoryFilter.Kosong,
                onQueryChange = {},
                onSelectFilter = {},
                onSelectPercakapan = {},
                onStartNewChat = {},
            )
        }
    }
}
