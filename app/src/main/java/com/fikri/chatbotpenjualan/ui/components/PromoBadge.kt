package com.fikri.chatbotpenjualan.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.data.model.ProdukBadge
import com.fikri.chatbotpenjualan.ui.theme.Accent
import com.fikri.chatbotpenjualan.ui.theme.Ink
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.ShadowInk

/**
 * Badge promosi produk (`Terlaris` dengan ikon bintang, `Promo` tanpa ikon).
 */
@Composable
fun PromoBadge(
    badge: ProdukBadge,
    modifier: Modifier = Modifier,
) {
    val label = when (badge) {
        ProdukBadge.Terlaris -> stringResource(R.string.badge_terlaris)
        ProdukBadge.Promo -> stringResource(R.string.badge_promo)
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier
            .shadow(
                elevation = 2.dp,
                shape = CircleShape,
                ambientColor = ShadowInk.copy(alpha = 0.12f),
                spotColor = ShadowInk.copy(alpha = 0.12f),
            )
            .clip(CircleShape)
            .background(Accent)
            .padding(horizontal = 10.dp, vertical = 2.dp),
    ) {
        if (badge == ProdukBadge.Terlaris) {
            Icon(
                imageVector = SapaMartIcons.StarFilled,
                contentDescription = null,
                tint = Ink,
                modifier = Modifier.size(10.dp),
            )
        }
        Text(
            text = label,
            style = SapaMartTextStyles.promoBadge,
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun PromoBadgePreview() {
    SapaMartTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            PromoBadge(badge = ProdukBadge.Terlaris)
            PromoBadge(badge = ProdukBadge.Promo)
        }
    }
}
