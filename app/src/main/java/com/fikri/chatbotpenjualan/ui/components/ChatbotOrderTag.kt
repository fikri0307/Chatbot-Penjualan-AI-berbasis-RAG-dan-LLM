package com.fikri.chatbotpenjualan.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fikri.chatbotpenjualan.R
import com.fikri.chatbotpenjualan.ui.theme.Primary
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTextStyles
import com.fikri.chatbotpenjualan.ui.theme.SapaMartTheme
import com.fikri.chatbotpenjualan.ui.theme.SurfaceTint

/**
 * Tag penanda pesanan yang dibuat melalui rekomendasi asisten AI.
 */
@Composable
fun ChatbotOrderTag(
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier
            .clip(CircleShape)
            .background(SurfaceTint)
            .padding(horizontal = 8.dp, vertical = 2.dp),
    ) {
        Icon(
            imageVector = SapaMartIcons.MessageSquareText,
            contentDescription = null,
            tint = Primary,
            modifier = Modifier.size(12.dp),
        )
        Text(
            text = stringResource(R.string.chatbot_order_tag),
            style = SapaMartTextStyles.labelMicro,
            color = Primary,
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ChatbotOrderTagPreview() {
    SapaMartTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            ChatbotOrderTag()
        }
    }
}
