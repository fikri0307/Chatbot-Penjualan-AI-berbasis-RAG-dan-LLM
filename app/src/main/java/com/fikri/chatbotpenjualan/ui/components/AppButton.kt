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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.AccentHover
import com.fikri.chatbotpenjualan.ui.theme.BorderOutline
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.Muted
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.PrimaryButtonDark
import com.fikri.chatbotpenjualan.ui.theme.SapaMartElevation
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartRadius
import com.fikri.chatbotpenjualan.ui.theme.SapaMartSpacing
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.ShadowBlue
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk
import com.fikri.chatbotpenjualan.ui.theme.SurfaceSoft
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintHover
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite

enum class AppButtonVariant {
    Primary,
    Secondary,
    Amber,
    Outline,
    Ghost,
}

enum class AppButtonSize {
    Sm,
    Md,
    Lg,
}

/**
 * Tombol utama aplikasi SapaMart sesuai `Primitives.tsx`, dengan animasi tekan `0.98f`
 * dan target sentuh minimal `48.dp`.
 */
@Composable
fun AppButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AppButtonVariant = AppButtonVariant.Primary,
    size: AppButtonSize = AppButtonSize.Md,
    fullWidth: Boolean = false,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) SapaMartMotion.PRESS_SCALE_LARGE else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "appButtonScale",
    )

    val (restBg, pressedBg, contentColor) = when (variant) {
        AppButtonVariant.Primary -> Triple(Primary, PrimaryButtonDark, SurfaceWhite)
        AppButtonVariant.Secondary -> Triple(SurfaceTint, SurfaceTintHover, Primary)
        AppButtonVariant.Amber -> Triple(Accent, AccentHover, Ink)
        AppButtonVariant.Outline -> Triple(SurfaceWhite, SurfaceSoft, Ink)
        AppButtonVariant.Ghost -> Triple(Color.Transparent, Ink.copy(alpha = 0.05f), Muted)
    }

    val backgroundColor by animateColorAsState(
        targetValue = if (isPressed && enabled) pressedBg else restBg,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "appButtonBg",
    )

    val (cornerRadius, contentPadding, labelStyle) = when (size) {
        AppButtonSize.Sm -> Triple(
            SapaMartRadius.buttonSmall,
            PaddingValues(horizontal = 12.dp, vertical = 6.dp),
            SapaMartTextStyles.label,
        )
        AppButtonSize.Md -> Triple(
            SapaMartRadius.buttonMedium,
            PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            SapaMartTextStyles.buttonMd,
        )
        AppButtonSize.Lg -> Triple(
            SapaMartRadius.buttonLarge,
            PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            SapaMartTextStyles.buttonLg,
        )
    }

    val shape = RoundedCornerShape(cornerRadius)
    val contentAlpha = if (enabled) 1f else 0.5f

    val shadowModifier = when {
        !enabled -> Modifier
        variant == AppButtonVariant.Primary -> Modifier.shadow(
            elevation = SapaMartElevation.blueGlow,
            shape = shape,
            ambientColor = ShadowBlue.copy(alpha = 0.45f),
            spotColor = ShadowBlue.copy(alpha = 0.45f),
        )
        variant == AppButtonVariant.Amber -> Modifier.shadow(
            elevation = 2.dp,
            shape = shape,
            ambientColor = ShadowInk.copy(alpha = 0.12f),
            spotColor = ShadowInk.copy(alpha = 0.12f),
        )
        else -> Modifier
    }

    val borderModifier = if (variant == AppButtonVariant.Outline) {
        Modifier.border(width = 1.dp, color = BorderOutline, shape = shape)
    } else {
        Modifier
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .then(if (fullWidth) Modifier.fillMaxWidth() else Modifier)
            .defaultMinSize(minWidth = SapaMartSpacing.minTouchTarget, minHeight = SapaMartSpacing.minTouchTarget)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                alpha = contentAlpha
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                role = Role.Button,
                onClick = onClick,
            ),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            modifier = Modifier
                .then(if (fullWidth) Modifier.fillMaxWidth() else Modifier)
                .then(shadowModifier)
                .clip(shape)
                .background(backgroundColor)
                .then(borderModifier)
                .padding(contentPadding),
        ) {
            CompositionLocalProvider(
                LocalContentColor provides contentColor,
                LocalTextStyle provides labelStyle.copy(color = contentColor),
            ) {
                content()
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun AppButtonPreview() {
    SapaMartTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppButton(onClick = {}, variant = AppButtonVariant.Primary, size = AppButtonSize.Sm) {
                    Text("Primary Sm")
                }
                AppButton(onClick = {}, variant = AppButtonVariant.Secondary, size = AppButtonSize.Sm) {
                    Text("Secondary")
                }
                AppButton(onClick = {}, variant = AppButtonVariant.Amber, size = AppButtonSize.Sm) {
                    Text("Amber")
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AppButton(onClick = {}, variant = AppButtonVariant.Outline, size = AppButtonSize.Md) {
                    Text("Outline Md")
                }
                AppButton(onClick = {}, variant = AppButtonVariant.Ghost, size = AppButtonSize.Md) {
                    Text("Ghost Md")
                }
                AppButton(onClick = {}, variant = AppButtonVariant.Primary, size = AppButtonSize.Md, enabled = false) {
                    Text("Disabled")
                }
            }
            AppButton(
                onClick = {},
                variant = AppButtonVariant.Primary,
                size = AppButtonSize.Lg,
                fullWidth = true,
            ) {
                Icon(
                    imageVector = SapaMartIcons.ShoppingBag,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
                Text("Buat Pesanan (Lg Full)")
            }
        }
    }
}
