package com.fikri.chatbotpenjualan.ui.components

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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.navigation.ScreenId
import com.fikri.chatbotpenjualan.ui.theme.Accent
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
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintHover
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import com.fikri.chatbotpenjualan.ui.theme.WhiteGlass95

/**
 * Navigasi bawah pil mengambang 5 slot dengan tombol tengah "Chat AI" yang menonjol
 * (`54.dp`, ring putih/biru saat aktif, skala `1.05f` saat aktif) sesuai `Primitives.tsx`.
 */
@Composable
fun FloatingBottomNav(
    activeScreen: ScreenId,
    onNavigate: (ScreenId) -> Unit,
    modifier: Modifier = Modifier,
    activeOrderCount: Int = 0,
) {
    val isHome = activeScreen == ScreenId.Home || activeScreen == ScreenId.ProductDetail
    val isOrders = activeScreen == ScreenId.Orders
    val isChat = activeScreen == ScreenId.Chatbot
    val isHistory = activeScreen == ScreenId.ChatHistory
    val isProfile = activeScreen == ScreenId.Profile

    Box(
        contentAlignment = Alignment.BottomCenter,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(bottom = 14.dp)
            .navigationBarsPadding(),
    ) {
        // Latar pil putih semi-transparan (alpha 0.95 pengganti backdrop-blur)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(62.dp)
                .shadow(
                    elevation = SapaMartElevation.float,
                    shape = SapaMartCustomShapes.bottomNav,
                    ambientColor = ShadowInk.copy(alpha = 0.13f),
                    spotColor = ShadowBlue.copy(alpha = 0.10f),
                )
                .clip(SapaMartCustomShapes.bottomNav)
                .background(WhiteGlass95)
                .border(
                    width = 1.dp,
                    color = BorderSoftBlue,
                    shape = SapaMartCustomShapes.bottomNav,
                ),
        )

        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 7.dp),
        ) {
            BottomNavTabItem(
                icon = SapaMartIcons.Home,
                label = stringResource(R.string.nav_beranda),
                active = isHome,
                showBadgeDot = false,
                onClick = { onNavigate(ScreenId.Home) },
                modifier = Modifier.weight(1f),
            )

            BottomNavTabItem(
                icon = SapaMartIcons.Package,
                label = stringResource(R.string.nav_pesanan),
                active = isOrders,
                showBadgeDot = activeOrderCount > 0,
                onClick = { onNavigate(ScreenId.Orders) },
                modifier = Modifier.weight(1f),
            )

            CenterChatAiNavItem(
                active = isChat,
                onClick = { onNavigate(ScreenId.Chatbot) },
                modifier = Modifier.weight(1f),
            )

            BottomNavTabItem(
                icon = SapaMartIcons.Clock,
                label = stringResource(R.string.nav_riwayat),
                active = isHistory,
                showBadgeDot = false,
                onClick = { onNavigate(ScreenId.ChatHistory) },
                modifier = Modifier.weight(1f),
            )

            BottomNavTabItem(
                icon = SapaMartIcons.User,
                label = stringResource(R.string.nav_profil),
                active = isProfile,
                showBadgeDot = false,
                onClick = { onNavigate(ScreenId.Profile) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun BottomNavTabItem(
    icon: ImageVector,
    label: String,
    active: Boolean,
    showBadgeDot: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val tintColor by animateColorAsState(
        targetValue = if (active) Primary else Muted,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "navTabColor",
    )
    val pressScale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "navTabScale",
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp, Alignment.CenterVertically),
        modifier = modifier
            .defaultMinSize(minHeight = SapaMartSpacing.minTouchTarget)
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Tab,
                onClick = onClick,
            ),
    ) {
        Box {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tintColor,
                modifier = Modifier.size(19.dp),
            )
            if (showBadgeDot) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(8.dp)
                        .border(width = 1.5.dp, color = SurfaceWhite, shape = CircleShape)
                        .clip(CircleShape)
                        .background(Accent),
                )
            }
        }
        Text(
            text = label,
            style = SapaMartTextStyles.labelMicro.copy(
                fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
            ),
            color = tintColor,
            maxLines = 1,
        )
    }
}

@Composable
private fun CenterChatAiNavItem(
    active: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val chatDescription = stringResource(R.string.cd_open_chat_ai)

    val buttonScale by animateFloatAsState(
        targetValue = when {
            isPressed -> SapaMartMotion.PRESS_SCALE_SMALL
            active -> SapaMartMotion.ACTIVE_POP_SCALE
            else -> 1f
        },
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "chatAiNavScale",
    )
    val ringColor by animateColorAsState(
        targetValue = if (active) SurfaceTintHover else SurfaceWhite,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "chatAiNavRing",
    )
    val labelColor by animateColorAsState(
        targetValue = if (active) Primary else Ink,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "chatAiLabelColor",
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.Bottom),
        modifier = modifier
            .defaultMinSize(minHeight = SapaMartSpacing.minTouchTarget)
            .semantics { contentDescription = chatDescription }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Tab,
                onClick = onClick,
            ),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(54.dp)
                .graphicsLayer {
                    scaleX = buttonScale
                    scaleY = buttonScale
                }
                .shadow(
                    elevation = SapaMartElevation.blueGlow,
                    shape = CircleShape,
                    ambientColor = ShadowBlue.copy(alpha = 0.45f),
                    spotColor = ShadowBlue.copy(alpha = 0.45f),
                )
                .border(width = 4.dp, color = ringColor, shape = CircleShape)
                .clip(CircleShape)
                .background(SapaMartGradients.chatAiButton),
        ) {
            Icon(
                imageVector = SapaMartIcons.Sparkles,
                contentDescription = null,
                tint = SurfaceWhite,
                modifier = Modifier.size(24.dp),
            )
        }
        Text(
            text = stringResource(R.string.nav_chat_ai),
            style = SapaMartTextStyles.labelMicro.copy(
                fontWeight = if (active) FontWeight.Bold else FontWeight.SemiBold,
            ),
            color = labelColor,
            maxLines = 1,
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun FloatingBottomNavPreview() {
    SapaMartTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(SapaMartGradients.appSkyBg)
                .padding(top = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            FloatingBottomNav(
                activeScreen = ScreenId.Home,
                onNavigate = {},
                activeOrderCount = 2,
            )
            FloatingBottomNav(
                activeScreen = ScreenId.Chatbot,
                onNavigate = {},
                activeOrderCount = 0,
            )
        }
    }
}
