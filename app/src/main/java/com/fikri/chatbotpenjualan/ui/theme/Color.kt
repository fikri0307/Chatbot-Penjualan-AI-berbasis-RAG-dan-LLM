package com.fikri.chatbotpenjualan.ui.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Core brand & semantic colors
val Primary = Color(0xFF2F80ED)
val PrimaryDark = Color(0xFF1E64C8)
val PrimaryButtonDark = Color(0xFF236FD6)
val PrimaryDisabled = Color(0xFFB7D2F7)

val Accent = Color(0xFFFFB84D)
val AccentHover = Color(0xFFF5AA3B)

val Success = Color(0xFF27AE60)
val Ink = Color(0xFF1F2A44)
val Muted = Color(0xFF6B7A99)
val SkyTop = Color(0xFF8FB8E8)
val AppBackground = Color(0xFFEBF2FA)

// Surface & container colors
val SurfaceWhite = Color(0xFFFFFFFF)
val SurfaceTint = Color(0xFFEAF3FF)
val SurfaceTintHover = Color(0xFFDCEBFC)
val SurfaceTintCard = Color(0xFFF6FAFF)
val SurfaceTintSubtle = Color(0xFFF3F8FF)
val SurfaceSoft = Color(0xFFF7FAFE)
val SurfaceSoftAlt = Color(0xFFF5F8FD)
val SurfaceSoftCool = Color(0xFFF3F7FC)
val SurfaceSoftInput = Color(0xFFF3F7FD)
val SurfaceTintPale = Color(0xFFF2F7FF)
val SurfaceActiveTile = Color(0xFFF5F9FF)
val SurfaceMintSoft = Color(0xFFF2FBF6)

// Semi-transparent white replacements for CSS backdrop-blur (alpha 0.95 / 0.85)
val WhiteGlass95 = Color(0xF2FFFFFF)
val WhiteGlass85 = Color(0xD9FFFFFF)
val WhiteGlass80 = Color(0xCCFFFFFF)

// Borders & dividers
val BorderSoft = Color(0xFFEEF3FA)
val BorderSoftBlue = Color(0xFFE6EEF8)
val BorderSoftInput = Color(0xFFE2ECF9)
val BorderSoftDivider = Color(0xFFF0F4FA)
val BorderCardFocus = Color(0xFFCFE2FC)
val BorderRag = Color(0xFFDCE8F8)
val BorderOutline = Color(0xFFDCE6F5)
val BorderInputFocus = Color(0xFFE1ECFA)
val BorderSoftTint = Color(0xFFE7EFFA)
val BorderBarTop = Color(0xFFE6EFFB)
val DividerSoft = Color(0xFFF1F5FB)
val BorderChatHeader = Color(0xFFE5EEF9)
val BorderBotBubble = Color(0xFFECF2FB)
val BorderButtonSubtle = Color(0xFFD7E6FA)
val BorderQuickReply = Color(0xFFD4E6FC)
val DividerOrderDetail = Color(0xFFF2F6FC)

// Stock, error, switch & timeline states
val LowStock = Color(0xFFD97706)
val Error = Color(0xFFE53935)
val ErrorSoft = Color(0xFFFEECEC)
val TrackOff = Color(0xFFCBD6E8)
val TimelineDoneLine = Color(0xFFBFE5CE)

// Status chip tokens (pesanan & percakapan)
val StatusDiprosesBg = Color(0xFFFFF4E0)
val StatusDiprosesText = Color(0xFFB86E00)
val StatusDiprosesBorder = Color(0xFFFFE1B0)
val StatusDiprosesDot = Accent

val StatusDikirimBg = SurfaceTint
val StatusDikirimText = Primary
val StatusDikirimBorder = Color(0xFFC9E0FC)
val StatusDikirimDot = Primary

val StatusSelesaiBg = Color(0xFFE7F7EE)
val StatusSelesaiText = Success
val StatusSelesaiBorder = Color(0xFFBCE8CE)
val StatusSelesaiDot = Success

// Pastel category tile gradients
val PastelSkyFrom = Color(0xFFDCEBFE)
val PastelSkyTo = Color(0xFFC2DCFA)

val PastelMintFrom = Color(0xFFD6F7E6)
val PastelMintTo = Color(0xFFB6EED1)

val PastelPeachFrom = Color(0xFFFFE6D1)
val PastelPeachTo = Color(0xFFFFD2B0)

val PastelLavenderFrom = Color(0xFFEAE2FF)
val PastelLavenderTo = Color(0xFFD6C7FF)

val PastelYellowFrom = Color(0xFFFFF2C6)
val PastelYellowTo = Color(0xFFFFE394)

// Shadow tint references
val ShadowInk = Ink
val ShadowBlue = Primary

// Sky background gradient stops
val SkyBgStop20 = Color(0xFFB9D5F4)
val SkyBgStop38 = Color(0xFFE3EFFC)
val SkySubtleStop18 = Color(0xFFC6DDF7)
val SkySubtleStop34 = Color(0xFFEDF4FD)
val SkySubtleStop48 = Color(0xFFF8FAFE)

// Hero, Nav CTA & Profile Avatar gradient stops
val HeroGradientStart = Color(0xFF3C8FF8)
val HeroGradientEnd = Color(0xFF1D62C4)
val ChatAiButtonStart = Color(0xFF4D97F7)
val ProfileAvatarEnd = Color(0xFF63A8FF)

/**
 * Koleksi gradient standar SapaMart dari `index.css` dan `Primitives.tsx`.
 */
object SapaMartGradients {
    val appSkyBg: Brush = Brush.verticalGradient(
        0.00f to SkyTop,
        0.20f to SkyBgStop20,
        0.38f to SkyBgStop38,
        0.48f to SurfaceSoft,
        0.55f to SurfaceWhite,
        1.00f to SurfaceWhite,
    )

    val appSkySubtleBg: Brush = Brush.verticalGradient(
        0.00f to SkyTop,
        0.18f to SkySubtleStop18,
        0.34f to SkySubtleStop34,
        0.48f to SkySubtleStop48,
        1.00f to SkySubtleStop48,
    )

    val heroBanner: Brush = Brush.linearGradient(
        0.00f to HeroGradientStart,
        0.52f to Primary,
        1.00f to HeroGradientEnd,
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
    )

    val chatAiButton: Brush = Brush.linearGradient(
        colors = listOf(ChatAiButtonStart, Primary),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
    )

    val profileAvatar: Brush = Brush.linearGradient(
        colors = listOf(Primary, ProfileAvatarEnd),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
    )
}
