package com.fikri.chatbotpenjualan.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.SapaMartElevation
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartSpacing
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import com.fikri.chatbotpenjualan.ui.theme.WhiteGlass95

/**
 * Tombol keranjang bulat di header dengan badge jumlah amber dan animasi tekan `0.95f`.
 */
@Composable
fun CartHeaderButton(
    count: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val description = stringResource(R.string.cd_cart_button)

    val scale by animateFloatAsState(
        targetValue = if (isPressed) SapaMartMotion.PRESS_SCALE_SMALL else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "cartHeaderScale",
    )
    val bgColor by animateColorAsState(
        targetValue = if (isPressed) SurfaceWhite else WhiteGlass95,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "cartHeaderBg",
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .defaultMinSize(
                minWidth = SapaMartSpacing.minTouchTarget,
                minHeight = SapaMartSpacing.minTouchTarget,
            )
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .semantics { contentDescription = description }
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
                .size(40.dp)
                .shadow(
                    elevation = SapaMartElevation.soft,
                    shape = CircleShape,
                    ambientColor = ShadowInk.copy(alpha = 0.08f),
                    spotColor = ShadowInk.copy(alpha = 0.08f),
                )
                .clip(CircleShape)
                .background(bgColor)
                .border(width = 1.dp, color = SurfaceWhite, shape = CircleShape),
        ) {
            Icon(
                imageVector = SapaMartIcons.ShoppingBag,
                contentDescription = null,
                tint = Ink,
                modifier = Modifier.size(19.dp),
            )
        }

        AnimatedVisibility(
            visible = count > 0,
            enter = scaleIn(tween(SapaMartMotion.TRANSITION_FAST_MS)) +
                fadeIn(tween(SapaMartMotion.TRANSITION_FAST_MS)),
            exit = scaleOut(tween(SapaMartMotion.TRANSITION_FAST_MS)) +
                fadeOut(tween(SapaMartMotion.TRANSITION_FAST_MS)),
            modifier = Modifier.align(Alignment.TopEnd),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .defaultMinSize(minWidth = 19.dp)
                    .height(19.dp)
                    .border(width = 2.dp, color = SurfaceWhite, shape = CircleShape)
                    .clip(CircleShape)
                    .background(Accent)
                    .padding(horizontal = 4.dp),
            ) {
                Text(
                    text = count.toString(),
                    style = SapaMartTextStyles.labelMicro.copy(fontWeight = FontWeight.ExtraBold),
                    color = Ink,
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun CartHeaderButtonPreview() {
    SapaMartTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CartHeaderButton(count = 0, onClick = {})
            CartHeaderButton(count = 2, onClick = {})
            CartHeaderButton(count = 12, onClick = {})
        }
    }
}
