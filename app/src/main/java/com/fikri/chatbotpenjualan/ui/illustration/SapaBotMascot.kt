package com.fikri.chatbotpenjualan.ui.illustration

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintHover
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite
import com.fikri.chatbotpenjualan.ui.theme.rememberGentleFloatDp

enum class MascotSize(val dp: Dp) {
    Xs(28.dp),
    Sm(36.dp),
    Md(44.dp),
    Lg(68.dp),
    Hero(108.dp),
}

private val BotBodyMidColor = Color(0xFFC9DFFA)
private val BotBlueStart = Color(0xFF56A0FF)
private val BotAmberStart = Color(0xFFFFD27D)
private val BotTipHighlight = Color(0xFFFFF7E6)
private val BotVisorStart = Color(0xFF273659)
private val BotVisorEnd = Color(0xFF162038)
private val BotCyanGlow = Color(0xFF63E6FF)
private val BotCheekPink = Color(0xFFFF9EB5)

/**
 * Ilustrasi maskot SapaBot yang digambar ulang dari `Mascot.tsx` (viewBox 120x120)
 * dengan opsi animasi melayang halus (`gentleFloat`).
 */
@Composable
fun SapaBotMascot(
    modifier: Modifier = Modifier,
    size: MascotSize = MascotSize.Md,
    animated: Boolean = false,
) {
    val description = stringResource(R.string.cd_sapabot_mascot)
    val floatOffsetDp by rememberGentleFloatDp(enabled = animated)

    Canvas(
        modifier = modifier
            .size(size.dp)
            .graphicsLayer {
                if (animated) {
                    translationY = floatOffsetDp.dp.toPx()
                }
            }
            .semantics { contentDescription = description },
    ) {
        val s = this.size.width / 120f

        drawGroundShadow(s)
        drawHandleAndAntenna(s)
        drawEarPods(s)
        drawRobotBody(s)
        drawHandleRivets(s)
        drawVisorAndFace(s)
        drawFrontPocket(s)
        drawWavingHand(s)
    }
}

private fun DrawScope.drawGroundShadow(s: Float) {
    drawOval(
        color = Ink.copy(alpha = 0.12f),
        topLeft = Offset(32f * s, 104f * s),
        size = Size(56f * s, 10f * s),
    )
}

private fun DrawScope.drawHandleAndAntenna(s: Float) {
    val handleBrush = Brush.linearGradient(
        colors = listOf(BotAmberStart, Accent),
        start = Offset(40f * s, 10f * s),
        end = Offset(80f * s, 36f * s),
    )
    val handlePath = Path().apply {
        moveTo(43f * s, 34f * s)
        lineTo(43f * s, 25f * s)
        cubicTo(43f * s, 16.7157f * s, 49.7157f * s, 10f * s, 58f * s, 10f * s)
        lineTo(62f * s, 10f * s)
        cubicTo(70.2843f * s, 10f * s, 77f * s, 16.7157f * s, 77f * s, 25f * s)
        lineTo(77f * s, 34f * s)
    }
    drawPath(
        path = handlePath,
        brush = handleBrush,
        style = Stroke(width = 7f * s, cap = StrokeCap.Round),
    )
    drawCircle(color = Accent, radius = 6f * s, center = Offset(84f * s, 20f * s))
    drawCircle(color = BotTipHighlight, radius = 2f * s, center = Offset(82f * s, 18f * s))
}

private fun DrawScope.drawEarPods(s: Float) {
    val earBrush = Brush.linearGradient(
        colors = listOf(BotBlueStart, Primary),
        start = Offset(30f * s, 30f * s),
        end = Offset(90f * s, 95f * s),
    )
    drawRoundRect(
        brush = earBrush,
        topLeft = Offset(16f * s, 52f * s),
        size = Size(10f * s, 22f * s),
        cornerRadius = CornerRadius(5f * s, 5f * s),
    )
    drawRoundRect(
        brush = earBrush,
        topLeft = Offset(94f * s, 52f * s),
        size = Size(10f * s, 22f * s),
        cornerRadius = CornerRadius(5f * s, 5f * s),
    )
}

private fun DrawScope.drawRobotBody(s: Float) {
    // Layered soft drop shadow matching feDropShadow(dx=0, dy=6, stdDeviation=5, opacity=0.16)
    val shadowSpreads = listOf(6f to 0.025f, 4.2f to 0.035f, 2.5f to 0.045f, 1f to 0.055f)
    shadowSpreads.forEach { (spread, alpha) ->
        drawRoundRect(
            color = Ink.copy(alpha = alpha),
            topLeft = Offset((23f - spread) * s, (30f + 6f - spread * 0.5f) * s),
            size = Size((74f + spread * 2f) * s, (68f + spread * 2f) * s),
            cornerRadius = CornerRadius((26f + spread) * s, (26f + spread) * s),
        )
    }

    val bodyBrush = Brush.linearGradient(
        0.00f to SurfaceWhite,
        0.58f to SurfaceTint,
        1.00f to BotBodyMidColor,
        start = Offset(26f * s, 28f * s),
        end = Offset(94f * s, 104f * s),
    )
    drawRoundRect(
        brush = bodyBrush,
        topLeft = Offset(23f * s, 30f * s),
        size = Size(74f * s, 68f * s),
        cornerRadius = CornerRadius(26f * s, 26f * s),
    )
    drawRoundRect(
        color = SurfaceWhite.copy(alpha = 0.9f),
        topLeft = Offset(23.75f * s, 30.75f * s),
        size = Size(72.5f * s, 66.5f * s),
        cornerRadius = CornerRadius(25.25f * s, 25.25f * s),
        style = Stroke(width = 1.5f * s),
    )
}

private fun DrawScope.drawHandleRivets(s: Float) {
    drawCircle(color = Primary, radius = 3.5f * s, center = Offset(43f * s, 36f * s))
    drawCircle(color = Primary, radius = 3.5f * s, center = Offset(77f * s, 36f * s))
}

private fun DrawScope.drawVisorAndFace(s: Float) {
    val visorBrush = Brush.linearGradient(
        colors = listOf(BotVisorStart, BotVisorEnd),
        start = Offset(34f * s, 44f * s),
        end = Offset(86f * s, 78f * s),
    )
    drawRoundRect(
        brush = visorBrush,
        topLeft = Offset(32f * s, 43f * s),
        size = Size(56f * s, 33f * s),
        cornerRadius = CornerRadius(15f * s, 15f * s),
    )

    // Visor glossy reflection
    val glossPath = Path().apply {
        moveTo(39f * s, 47f * s)
        lineTo(62f * s, 47f * s)
        cubicTo(64f * s, 47f * s, 64f * s, 50f * s, 61f * s, 50f * s)
        lineTo(39f * s, 50f * s)
        cubicTo(37f * s, 50f * s, 37f * s, 47f * s, 39f * s, 47f * s)
        close()
    }
    drawPath(path = glossPath, color = SurfaceWhite.copy(alpha = 0.14f))

    // Happy glowing eyes
    val leftEye = Path().apply {
        moveTo(43f * s, 58f * s)
        cubicTo(44.5f * s, 54.5f * s, 49.5f * s, 54.5f * s, 51f * s, 58f * s)
    }
    val rightEye = Path().apply {
        moveTo(69f * s, 58f * s)
        cubicTo(70.5f * s, 54.5f * s, 75.5f * s, 54.5f * s, 77f * s, 58f * s)
    }
    drawPath(path = leftEye, color = BotCyanGlow, style = Stroke(width = 3.8f * s, cap = StrokeCap.Round))
    drawPath(path = rightEye, color = BotCyanGlow, style = Stroke(width = 3.8f * s, cap = StrokeCap.Round))

    // Rosy pastel cheeks
    drawOval(
        color = BotCheekPink.copy(alpha = 0.65f),
        topLeft = Offset(37.5f * s, 62f * s),
        size = Size(7f * s, 4f * s),
    )
    drawOval(
        color = BotCheekPink.copy(alpha = 0.65f),
        topLeft = Offset(75.5f * s, 62f * s),
        size = Size(7f * s, 4f * s),
    )

    // Friendly smile
    val smilePath = Path().apply {
        moveTo(54f * s, 64.5f * s)
        cubicTo(56.2f * s, 67.5f * s, 63.8f * s, 67.5f * s, 66f * s, 64.5f * s)
    }
    drawPath(path = smilePath, color = BotCyanGlow, style = Stroke(width = 3.2f * s, cap = StrokeCap.Round))
}

private fun DrawScope.drawFrontPocket(s: Float) {
    drawRoundRect(
        color = SurfaceTintHover,
        topLeft = Offset(44f * s, 81f * s),
        size = Size(32f * s, 11f * s),
        cornerRadius = CornerRadius(5.5f * s, 5.5f * s),
    )
    drawCircle(color = Accent, radius = 3f * s, center = Offset(52f * s, 86.5f * s))
    drawRoundRect(
        color = Primary,
        topLeft = Offset(58f * s, 85f * s),
        size = Size(12f * s, 3f * s),
        cornerRadius = CornerRadius(1.5f * s, 1.5f * s),
    )
}

private fun DrawScope.drawWavingHand(s: Float) {
    val handPath = Path().apply {
        moveTo(97f * s, 74f * s)
        cubicTo(104f * s, 71f * s, 108f * s, 64f * s, 106f * s, 59f * s)
    }
    drawPath(path = handPath, color = Primary, style = Stroke(width = 5f * s, cap = StrokeCap.Round))
    drawCircle(color = Accent, radius = 4.5f * s, center = Offset(106f * s, 58f * s))
}
