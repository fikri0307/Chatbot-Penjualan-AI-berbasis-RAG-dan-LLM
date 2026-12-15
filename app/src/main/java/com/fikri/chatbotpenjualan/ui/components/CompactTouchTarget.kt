package com.fikri.chatbotpenjualan.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartSpacing
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint

/**
 * Membungkus tombol ikon kecil agar area sentuhnya minimal `48.dp x 48.dp`
 * sekaligus menerapkan skala tekan (`0.95f`), tanpa mengubah ukuran visual
 * atau posisi tata letak di induknya.
 */
@Composable
fun CompactTouchTarget(
    visualWidth: Dp,
    visualHeight: Dp,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    role: Role = Role.Button,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    pressScale: Float = SapaMartMotion.PRESS_SCALE_SMALL,
    content: @Composable BoxScope.() -> Unit,
) {
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) pressScale else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_FAST_MS),
        label = "compactTouchScale",
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(width = visualWidth, height = visualHeight)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .requiredSize(
                    width = maxOf(visualWidth, SapaMartSpacing.minTouchTarget),
                    height = maxOf(visualHeight, SapaMartSpacing.minTouchTarget),
                )
                .semantics { this.contentDescription = contentDescription }
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    enabled = enabled,
                    role = role,
                    onClick = onClick,
                ),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(width = visualWidth, height = visualHeight),
                content = content,
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun CompactTouchTargetPreview() {
    SapaMartTheme {
        Box(modifier = Modifier.padding(24.dp)) {
            CompactTouchTarget(
                visualWidth = 28.dp,
                visualHeight = 28.dp,
                contentDescription = "Contoh tombol kompak",
                onClick = {},
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(SurfaceTint),
                ) {
                    Icon(
                        imageVector = SapaMartIcons.X,
                        contentDescription = null,
                        tint = Primary,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }
        }
    }
}
