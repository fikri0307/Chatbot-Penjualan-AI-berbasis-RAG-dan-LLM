package com.fikri.chatbotpenjualan.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/**
 * Token radius dan spasi layout dari desain SapaMart (Bagian 5).
 */
object SapaMartRadius {
    val chatTail = 6.dp
    val stepperInner = 8.dp
    val iconBox = 10.dp
    val profileMenuIcon = 11.dp
    val chipSmall = 12.dp
    val inlineImage = 13.dp
    val buttonSmall = 14.dp
    val chatHistoryAvatar = 15.dp
    val categoryTileIcon = 16.dp
    val ragDetailCard = 16.dp
    val buttonMedium = 18.dp
    val inlineProductCard = 18.dp
    val typingBubble = 20.dp
    val buttonLarge = 20.dp
    val productCard = 22.dp
    val chatBubble = 22.dp
    val contentCard = 24.dp
    val contentCardLarge = 26.dp
    val heroBanner = 26.dp
    val detailImage = 28.dp
    val bottomNav = 28.dp
}

object SapaMartSpacing {
    val screenHorizontal = 20.dp
    val chatStreamHorizontal = 16.dp
    val chatStreamGap = 16.dp
    val productGridGap = 12.dp
    val categoryGridGap = 10.dp
    val scrollBottomNavPadding = 112.dp
    val scrollCheckoutBarPadding = 128.dp
    val minTouchTarget = 48.dp
}

object SapaMartElevation {
    val soft = 6.dp
    val float = 12.dp
    val blueGlow = 10.dp
}

object SapaMartCustomShapes {
    val sharp: Shape = RectangleShape
    val pill = CircleShape
    val ragTypeBadge = RoundedCornerShape(SapaMartRadius.chatTail)
    val stepperInner = RoundedCornerShape(SapaMartRadius.stepperInner)
    val iconBox = RoundedCornerShape(SapaMartRadius.iconBox)
    val profileMenuIcon = RoundedCornerShape(SapaMartRadius.profileMenuIcon)
    val chipSmall = RoundedCornerShape(SapaMartRadius.chipSmall)
    val inlineImage = RoundedCornerShape(SapaMartRadius.inlineImage)
    val buttonSmall = RoundedCornerShape(SapaMartRadius.buttonSmall)
    val chatHistoryAvatar = RoundedCornerShape(SapaMartRadius.chatHistoryAvatar)
    val categoryTileIcon = RoundedCornerShape(SapaMartRadius.categoryTileIcon)
    val ragDetailCard = RoundedCornerShape(SapaMartRadius.ragDetailCard)
    val buttonMedium = RoundedCornerShape(SapaMartRadius.buttonMedium)
    val inlineProductCard = RoundedCornerShape(SapaMartRadius.inlineProductCard)
    val buttonLarge = RoundedCornerShape(SapaMartRadius.buttonLarge)
    val productCard = RoundedCornerShape(SapaMartRadius.productCard)
    val contentCard = RoundedCornerShape(SapaMartRadius.contentCard)
    val contentCardLarge = RoundedCornerShape(SapaMartRadius.contentCardLarge)
    val heroBanner = RoundedCornerShape(SapaMartRadius.heroBanner)
    val detailImage = RoundedCornerShape(SapaMartRadius.detailImage)
    val bottomNav = RoundedCornerShape(SapaMartRadius.bottomNav)

    val userChatBubble = RoundedCornerShape(
        topStart = SapaMartRadius.chatBubble,
        topEnd = SapaMartRadius.chatBubble,
        bottomStart = SapaMartRadius.chatBubble,
        bottomEnd = SapaMartRadius.chatTail,
    )

    val botChatBubble = RoundedCornerShape(
        topStart = SapaMartRadius.chatTail,
        topEnd = SapaMartRadius.chatBubble,
        bottomStart = SapaMartRadius.chatBubble,
        bottomEnd = SapaMartRadius.chatBubble,
    )

    val typingBubble = RoundedCornerShape(
        topStart = SapaMartRadius.chatTail,
        topEnd = SapaMartRadius.typingBubble,
        bottomStart = SapaMartRadius.typingBubble,
        bottomEnd = SapaMartRadius.typingBubble,
    )
}

val SapaMartShapes = Shapes(
    extraSmall = SapaMartCustomShapes.chipSmall,
    small = SapaMartCustomShapes.buttonSmall,
    medium = SapaMartCustomShapes.buttonMedium,
    large = SapaMartCustomShapes.contentCard,
    extraLarge = SapaMartCustomShapes.detailImage,
)
