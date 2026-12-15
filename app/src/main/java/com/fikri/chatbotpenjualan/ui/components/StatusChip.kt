package com.fikri.chatbotpenjualan.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.data.model.StatusPercakapan
import com.fikri.chatbotpenjualan.data.model.StatusPesanan
import com.fikri.chatbotpenjualan.ui.theme.SapaMartMotion
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.StatusDikirimBg
import com.fikri.chatbotpenjualan.ui.theme.StatusDikirimBorder
import com.fikri.chatbotpenjualan.ui.theme.StatusDikirimDot
import com.fikri.chatbotpenjualan.ui.theme.StatusDikirimText
import com.fikri.chatbotpenjualan.ui.theme.StatusDiprosesBg
import com.fikri.chatbotpenjualan.ui.theme.StatusDiprosesBorder
import com.fikri.chatbotpenjualan.ui.theme.StatusDiprosesDot
import com.fikri.chatbotpenjualan.ui.theme.StatusDiprosesText
import com.fikri.chatbotpenjualan.ui.theme.StatusSelesaiBg
import com.fikri.chatbotpenjualan.ui.theme.StatusSelesaiBorder
import com.fikri.chatbotpenjualan.ui.theme.StatusSelesaiDot
import com.fikri.chatbotpenjualan.ui.theme.StatusSelesaiText

private data class StatusChipColors(
    val background: Color,
    val text: Color,
    val border: Color,
    val dot: Color,
)

/**
 * Chip status untuk [StatusPesanan] (`Diproses`, `Dikirim`, `Selesai`).
 */
@Composable
fun StatusChip(
    status: StatusPesanan,
    modifier: Modifier = Modifier,
) {
    val label = when (status) {
        StatusPesanan.Diproses -> stringResource(R.string.status_diproses)
        StatusPesanan.Dikirim -> stringResource(R.string.status_dikirim)
        StatusPesanan.Selesai -> stringResource(R.string.status_selesai)
    }
    val colors = when (status) {
        StatusPesanan.Diproses -> StatusChipColors(
            StatusDiprosesBg, StatusDiprosesText, StatusDiprosesBorder, StatusDiprosesDot,
        )
        StatusPesanan.Dikirim -> StatusChipColors(
            StatusDikirimBg, StatusDikirimText, StatusDikirimBorder, StatusDikirimDot,
        )
        StatusPesanan.Selesai -> StatusChipColors(
            StatusSelesaiBg, StatusSelesaiText, StatusSelesaiBorder, StatusSelesaiDot,
        )
    }
    StatusChipContent(label = label, colors = colors, modifier = modifier)
}

/**
 * Chip status untuk [StatusPercakapan] (`Berlangsung`, `Selesai`).
 */
@Composable
fun StatusChip(
    status: StatusPercakapan,
    modifier: Modifier = Modifier,
) {
    val label = when (status) {
        StatusPercakapan.Berlangsung -> stringResource(R.string.status_berlangsung)
        StatusPercakapan.Selesai -> stringResource(R.string.status_selesai)
    }
    val colors = when (status) {
        StatusPercakapan.Berlangsung -> StatusChipColors(
            StatusDikirimBg, StatusDikirimText, StatusDikirimBorder, StatusDikirimDot,
        )
        StatusPercakapan.Selesai -> StatusChipColors(
            StatusSelesaiBg, StatusSelesaiText, StatusSelesaiBorder, StatusSelesaiDot,
        )
    }
    StatusChipContent(label = label, colors = colors, modifier = modifier)
}

@Composable
private fun StatusChipContent(
    label: String,
    colors: StatusChipColors,
    modifier: Modifier = Modifier,
) {
    val bgColor by animateColorAsState(
        targetValue = colors.background,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "statusChipBg",
    )
    val textColor by animateColorAsState(
        targetValue = colors.text,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "statusChipText",
    )
    val borderColor by animateColorAsState(
        targetValue = colors.border,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "statusChipBorder",
    )
    val dotColor by animateColorAsState(
        targetValue = colors.dot,
        animationSpec = tween(durationMillis = SapaMartMotion.TRANSITION_COLOR_MS),
        label = "statusChipDot",
    )

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = modifier
            .clip(CircleShape)
            .background(bgColor)
            .border(width = 1.dp, color = borderColor, shape = CircleShape)
            .padding(horizontal = 10.dp, vertical = 4.dp),
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(dotColor),
        )
        Text(
            text = label,
            style = SapaMartTextStyles.metaSemiBold,
            color = textColor,
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun StatusChipPreview() {
    SapaMartTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            StatusChip(status = StatusPesanan.Diproses)
            StatusChip(status = StatusPesanan.Dikirim)
            StatusChip(status = StatusPercakapan.Berlangsung)
            StatusChip(status = StatusPesanan.Selesai)
        }
    }
}
