package com.fikri.chatbotpenjualan.ui.illustration

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.SkyTop
import com.fikri.chatbotpenjualan.ui.theme.StatusSelesaiBg
import com.fikri.chatbotpenjualan.ui.theme.Success
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTintHover
import com.fikri.chatbotpenjualan.ui.theme.SurfaceWhite

private val EmptyCardBorder = Color(0xFFCBE0F8)
private val EmptyBarStrong = Color(0xFFBFD8F7)
private val SuccessMiddleRing = Color(0xFFC7EED8)

/**
 * Ilustrasi keadaan kosong pada Riwayat Percakapan (viewBox 132x116).
 */
@Composable
fun EmptyChatIllustration(
    modifier: Modifier = Modifier,
) {
    val description = stringResource(R.string.cd_empty_chat_illustration)

    Canvas(
        modifier = modifier
            .size(width = 132.dp, height = 116.dp)
            .semantics { contentDescription = description },
    ) {
        val s = size.width / 132f

        drawCircle(color = SurfaceTint, radius = 46f * s, center = Offset(66f * s, 58f * s))

        drawRoundRect(
            color = SurfaceWhite,
            topLeft = Offset(24f * s, 30f * s),
            size = Size(64f * s, 44f * s),
            cornerRadius = CornerRadius(16f * s, 16f * s),
        )
        drawRoundRect(
            color = EmptyCardBorder,
            topLeft = Offset(24f * s, 30f * s),
            size = Size(64f * s, 44f * s),
            cornerRadius = CornerRadius(16f * s, 16f * s),
            style = Stroke(width = 2f * s),
        )

        drawRoundRect(
            color = EmptyBarStrong,
            topLeft = Offset(36f * s, 43f * s),
            size = Size(34f * s, 6f * s),
            cornerRadius = CornerRadius(3f * s, 3f * s),
        )
        drawRoundRect(
            color = SurfaceTintHover,
            topLeft = Offset(36f * s, 55f * s),
            size = Size(22f * s, 6f * s),
            cornerRadius = CornerRadius(3f * s, 3f * s),
        )

        drawRoundRect(
            color = Primary,
            topLeft = Offset(56f * s, 54f * s),
            size = Size(52f * s, 36f * s),
            cornerRadius = CornerRadius(14f * s, 14f * s),
        )
        drawCircle(color = SurfaceWhite, radius = 3f * s, center = Offset(73f * s, 72f * s))
        drawCircle(color = SurfaceWhite, radius = 3f * s, center = Offset(82f * s, 72f * s))
        drawCircle(color = Accent, radius = 3f * s, center = Offset(91f * s, 72f * s))

        drawCircle(color = Accent, radius = 6f * s, center = Offset(100f * s, 28f * s))
        drawCircle(color = SkyTop, radius = 4f * s, center = Offset(22f * s, 76f * s))
    }
}

/**
 * Ilustrasi perayaan sukses checkout (viewBox 136x136).
 */
@Composable
fun OrderSuccessIllustration(
    modifier: Modifier = Modifier,
) {
    val description = stringResource(R.string.cd_order_success_illustration)

    Canvas(
        modifier = modifier
            .size(136.dp)
            .semantics { contentDescription = description },
    ) {
        val s = size.width / 136f

        drawCircle(color = StatusSelesaiBg, radius = 56f * s, center = Offset(68f * s, 68f * s))
        drawCircle(
            color = SuccessMiddleRing.copy(alpha = 0.65f),
            radius = 42f * s,
            center = Offset(68f * s, 68f * s),
        )
        drawCircle(color = Success, radius = 31f * s, center = Offset(68f * s, 68f * s))

        val checkPath = Path().apply {
            moveTo(54f * s, 68.5f * s)
            lineTo(63.5f * s, 78f * s)
            lineTo(83f * s, 58.5f * s)
        }
        drawPath(
            path = checkPath,
            color = SurfaceWhite,
            style = Stroke(width = 6f * s, cap = StrokeCap.Round, join = StrokeJoin.Round),
        )

        // Decorative confetti sparkles
        drawCircle(color = Accent, radius = 5f * s, center = Offset(24f * s, 36f * s))
        drawCircle(color = Primary, radius = 4f * s, center = Offset(112f * s, 42f * s))
        drawCircle(color = Accent, radius = 5.5f * s, center = Offset(106f * s, 100f * s))
        drawCircle(color = Success, radius = 4f * s, center = Offset(28f * s, 96f * s))

        val sparklePath = Path().apply {
            moveTo(98f * s, 20f * s)
            lineTo(100f * s, 25f * s)
            lineTo(105f * s, 27f * s)
            lineTo(100f * s, 29f * s)
            lineTo(98f * s, 34f * s)
            lineTo(96f * s, 29f * s)
            lineTo(91f * s, 27f * s)
            lineTo(96f * s, 25f * s)
            close()
        }
        drawPath(path = sparklePath, color = Accent)
    }
}
