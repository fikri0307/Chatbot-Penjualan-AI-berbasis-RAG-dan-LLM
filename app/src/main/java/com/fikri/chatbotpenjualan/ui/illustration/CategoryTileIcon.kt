package com.fikri.chatbotpenjualan.ui.illustration

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.PastelLavenderFrom
import com.fikri.chatbotpenjualan.ui.theme.PastelLavenderTo
import com.fikri.chatbotpenjualan.ui.theme.PastelMintFrom
import com.fikri.chatbotpenjualan.ui.theme.PastelMintTo
import com.fikri.chatbotpenjualan.ui.theme.PastelPeachFrom
import com.fikri.chatbotpenjualan.ui.theme.PastelPeachTo
import com.fikri.chatbotpenjualan.ui.theme.PastelSkyFrom
import com.fikri.chatbotpenjualan.ui.theme.PastelSkyTo
import com.fikri.chatbotpenjualan.ui.theme.PastelYellowFrom
import com.fikri.chatbotpenjualan.ui.theme.PastelYellowTo
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartRadius
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite

enum class PastelTone {
    Sky,
    Mint,
    Peach,
    Lavender,
    Yellow,
}

enum class CategoryIconKey {
    All,
    Audio,
    Skincare,
    Home,
    Desk,
}

enum class CategoryTileSize(val boxDp: Dp, val iconDp: Dp, val radiusDp: Dp) {
    Sm(28.dp, 18.dp, SapaMartRadius.iconBox),
    Md(48.dp, 28.dp, SapaMartRadius.categoryTileIcon),
}

private val AllSquareLightBlue = Color(0xFF63A4FF)
private val MintStart = Color(0xFF34D399)
private val MintEnd = Color(0xFF059669)
private val PeachStart = Color(0xFFFB923C)
private val PeachEnd = Color(0xFFEA580C)
private val PeachCap = Color(0xFFFDBA74)
private val PeachLabel = Color(0xFFFFF7ED)
private val LavenderStart = Color(0xFFA78BFA)
private val LavenderEnd = Color(0xFF7C3AED)
private val LavenderLid = Color(0xFFC4B5FD)
private val YellowStart = Color(0xFFFBBF24)
private val YellowEnd = Color(0xFFD97706)
private val YellowClockHand = Color(0xFFFFD27D)

/**
 * Ubin ikon kategori 3D pastel (5 tone pastel, 5 ikon SVG) dari `Mascot.tsx`.
 */
@Composable
fun CategoryTileIcon(
    pastel: PastelTone,
    iconKey: CategoryIconKey,
    modifier: Modifier = Modifier,
    active: Boolean = false,
    size: CategoryTileSize = CategoryTileSize.Md,
) {
    val scale by animateFloatAsState(
        targetValue = if (active) SapaMartMotion.ACTIVE_POP_SCALE else 1f,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "categoryTileScale",
    )
    val ringColor by animateColorAsState(
        targetValue = if (active) Primary.copy(alpha = 0.4f) else Color.Transparent,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "categoryTileRing",
    )

    val tileShape = RoundedCornerShape(size.radiusDp)
    val pastelGradient = pastelGradientBrush(pastel)

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .size(size.boxDp)
            .shadow(
                elevation = 4.dp,
                shape = tileShape,
                ambientColor = ShadowInk.copy(alpha = 0.14f),
                spotColor = ShadowInk.copy(alpha = 0.14f),
            )
            .clip(tileShape)
            .background(pastelGradient)
            // Pengganti inset top highlight CSS: tepi atas putih lembut
            .border(width = 1.dp, color = SurfaceWhite.copy(alpha = 0.7f), shape = tileShape)
            .border(width = 2.dp, color = ringColor, shape = tileShape),
    ) {
        Canvas(modifier = Modifier.size(size.iconDp)) {
            val s = this.size.width / 28f
            when (iconKey) {
                CategoryIconKey.All -> drawAllIcon(s)
                CategoryIconKey.Audio -> drawAudioIcon(s)
                CategoryIconKey.Skincare -> drawSkincareIcon(s)
                CategoryIconKey.Home -> drawHomeIcon(s)
                CategoryIconKey.Desk -> drawDeskIcon(s)
            }
        }
    }
}

private fun pastelGradientBrush(pastel: PastelTone): Brush {
    val (from, to) = when (pastel) {
        PastelTone.Sky -> PastelSkyFrom to PastelSkyTo
        PastelTone.Mint -> PastelMintFrom to PastelMintTo
        PastelTone.Peach -> PastelPeachFrom to PastelPeachTo
        PastelTone.Lavender -> PastelLavenderFrom to PastelLavenderTo
        PastelTone.Yellow -> PastelYellowFrom to PastelYellowTo
    }
    return Brush.linearGradient(
        colors = listOf(from, to),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
    )
}

private fun DrawScope.drawAllIcon(s: Float) {
    val r = CornerRadius(3.5f * s, 3.5f * s)
    val box = Size(9f * s, 9f * s)
    drawRoundRect(color = Primary, topLeft = Offset(4f * s, 4f * s), size = box, cornerRadius = r)
    drawRoundRect(color = AllSquareLightBlue, topLeft = Offset(15f * s, 4f * s), size = box, cornerRadius = r)
    drawRoundRect(color = Accent, topLeft = Offset(4f * s, 15f * s), size = box, cornerRadius = r)
    drawRoundRect(color = Primary.copy(alpha = 0.7f), topLeft = Offset(15f * s, 15f * s), size = box, cornerRadius = r)
}

private fun DrawScope.drawAudioIcon(s: Float) {
    val mintBrush = Brush.linearGradient(
        colors = listOf(MintStart, MintEnd),
        start = Offset(6f * s, 5f * s),
        end = Offset(22f * s, 23f * s),
    )
    val bandPath = Path().apply {
        moveTo(7f * s, 15f * s)
        lineTo(7f * s, 13f * s)
        cubicTo(7f * s, 9.13401f * s, 10.134f * s, 6f * s, 14f * s, 6f * s)
        cubicTo(17.866f * s, 6f * s, 21f * s, 9.13401f * s, 21f * s, 13f * s)
        lineTo(21f * s, 15f * s)
    }
    drawPath(path = bandPath, brush = mintBrush, style = Stroke(width = 3f * s, cap = StrokeCap.Round))
    drawRoundRect(
        brush = mintBrush,
        topLeft = Offset(5f * s, 13.5f * s),
        size = Size(4.8f * s, 8f * s),
        cornerRadius = CornerRadius(2.4f * s, 2.4f * s),
    )
    drawRoundRect(
        brush = mintBrush,
        topLeft = Offset(18.2f * s, 13.5f * s),
        size = Size(4.8f * s, 8f * s),
        cornerRadius = CornerRadius(2.4f * s, 2.4f * s),
    )
    drawCircle(color = SurfaceWhite.copy(alpha = 0.65f), radius = 1f * s, center = Offset(7.2f * s, 16f * s))
}

private fun DrawScope.drawSkincareIcon(s: Float) {
    val peachBrush = Brush.linearGradient(
        colors = listOf(PeachStart, PeachEnd),
        start = Offset(8f * s, 5f * s),
        end = Offset(20f * s, 24f * s),
    )
    drawRoundRect(
        color = PeachCap,
        topLeft = Offset(11.5f * s, 4.5f * s),
        size = Size(5f * s, 3.5f * s),
        cornerRadius = CornerRadius(1.2f * s, 1.2f * s),
    )
    drawRoundRect(
        color = PeachLabel,
        topLeft = Offset(10.5f * s, 7.5f * s),
        size = Size(7f * s, 2.5f * s),
        cornerRadius = CornerRadius(1f * s, 1f * s),
    )
    drawRoundRect(
        brush = peachBrush,
        topLeft = Offset(8.5f * s, 10f * s),
        size = Size(11f * s, 13.5f * s),
        cornerRadius = CornerRadius(4.5f * s, 4.5f * s),
    )
    drawRoundRect(
        color = PeachLabel.copy(alpha = 0.88f),
        topLeft = Offset(10.5f * s, 13.5f * s),
        size = Size(7f * s, 6f * s),
        cornerRadius = CornerRadius(2f * s, 2f * s),
    )
}

private fun DrawScope.drawHomeIcon(s: Float) {
    val lavBrush = Brush.linearGradient(
        colors = listOf(LavenderStart, LavenderEnd),
        start = Offset(7f * s, 5f * s),
        end = Offset(21f * s, 24f * s),
    )
    drawRoundRect(
        brush = lavBrush,
        topLeft = Offset(8.5f * s, 8f * s),
        size = Size(11f * s, 15.5f * s),
        cornerRadius = CornerRadius(4f * s, 4f * s),
    )
    drawRoundRect(
        color = LavenderLid,
        topLeft = Offset(7.5f * s, 5.5f * s),
        size = Size(13f * s, 3.5f * s),
        cornerRadius = CornerRadius(1.75f * s, 1.75f * s),
    )
    drawLine(
        color = SurfaceWhite.copy(alpha = 0.8f),
        start = Offset(11.5f * s, 13.5f * s),
        end = Offset(16.5f * s, 13.5f * s),
        strokeWidth = 2f * s,
        cap = StrokeCap.Round,
    )
}

private fun DrawScope.drawDeskIcon(s: Float) {
    val yelBrush = Brush.linearGradient(
        colors = listOf(YellowStart, YellowEnd),
        start = Offset(6f * s, 6f * s),
        end = Offset(22f * s, 22f * s),
    )
    drawRoundRect(
        brush = yelBrush,
        topLeft = Offset(8f * s, 6.5f * s),
        size = Size(12f * s, 15f * s),
        cornerRadius = CornerRadius(4.5f * s, 4.5f * s),
    )
    drawRoundRect(
        color = Ink,
        topLeft = Offset(10f * s, 9f * s),
        size = Size(8f * s, 8f * s),
        cornerRadius = CornerRadius(2.5f * s, 2.5f * s),
    )
    val clockHands = Path().apply {
        moveTo(14f * s, 11f * s)
        lineTo(14f * s, 13.2f * s)
        lineTo(15.5f * s, 14.2f * s)
    }
    drawPath(
        path = clockHands,
        color = YellowClockHand,
        style = Stroke(width = 1.6f * s, cap = StrokeCap.Round),
    )
}
