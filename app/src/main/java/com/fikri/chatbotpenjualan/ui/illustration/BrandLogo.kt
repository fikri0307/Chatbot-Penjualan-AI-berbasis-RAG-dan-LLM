package com.fikri.chatbotpenjualan.ui.illustration

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite

private val LogoGradientStart = Color(0xFF4B96F8)

/**
 * Logo lingkaran SapaMart untuk header dan profil, digambar ulang dari `Mascot.tsx` (viewBox 48x48).
 */
@Composable
fun BrandLogo(
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
) {
    val description = stringResource(R.string.cd_brand_logo)

    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = description },
    ) {
        val s = this.size.width / 48f
        val circleBrush = Brush.linearGradient(
            colors = listOf(LogoGradientStart, Primary),
            start = Offset(4f * s, 4f * s),
            end = Offset(44f * s, 44f * s),
        )

        drawCircle(
            brush = circleBrush,
            radius = 22f * s,
            center = Offset(24f * s, 24f * s),
        )
        drawCircle(
            color = SurfaceWhite.copy(alpha = 0.35f),
            radius = 21f * s,
            center = Offset(24f * s, 24f * s),
            style = Stroke(width = 1.5f * s),
        )

        // Stylized smiling AI shopping bag
        val handlePath = Path().apply {
            moveTo(18.5f * s, 18f * s)
            lineTo(18.5f * s, 15.5f * s)
            cubicTo(18.5f * s, 12.4624f * s, 20.9624f * s, 10f * s, 24f * s, 10f * s)
            cubicTo(27.0376f * s, 10f * s, 29.5f * s, 12.4624f * s, 29.5f * s, 15.5f * s)
            lineTo(29.5f * s, 18f * s)
        }
        drawPath(
            path = handlePath,
            color = Accent,
            style = Stroke(width = 3f * s, cap = StrokeCap.Round),
        )

        drawRoundRect(
            color = SurfaceWhite,
            topLeft = Offset(13f * s, 17f * s),
            size = Size(22f * s, 19f * s),
            cornerRadius = CornerRadius(7f * s, 7f * s),
        )

        drawCircle(color = Ink, radius = 1.8f * s, center = Offset(20f * s, 25f * s))
        drawCircle(color = Ink, radius = 1.8f * s, center = Offset(28f * s, 25f * s))

        val smilePath = Path().apply {
            moveTo(21f * s, 29f * s)
            cubicTo(22.4f * s, 30.6f * s, 25.6f * s, 30.6f * s, 27f * s, 29f * s)
        }
        drawPath(
            path = smilePath,
            color = Primary,
            style = Stroke(width = 2.2f * s, cap = StrokeCap.Round),
        )

        // AI Sparkle star
        val sparklePath = Path().apply {
            moveTo(35.5f * s, 11f * s)
            lineTo(36.5f * s, 13.5f * s)
            lineTo(39f * s, 14.5f * s)
            lineTo(36.5f * s, 15.5f * s)
            lineTo(35.5f * s, 18f * s)
            lineTo(34.5f * s, 15.5f * s)
            lineTo(32f * s, 14.5f * s)
            lineTo(34.5f * s, 13.5f * s)
            close()
        }
        drawPath(path = sparklePath, color = Accent)
    }
}
