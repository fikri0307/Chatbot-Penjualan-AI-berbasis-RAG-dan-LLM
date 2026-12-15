package com.fikri.chatbotpenjualan.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SapaMartLightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = SurfaceWhite,
    primaryContainer = SurfaceTint,
    onPrimaryContainer = Ink,
    secondary = Accent,
    onSecondary = Ink,
    secondaryContainer = StatusDiprosesBg,
    onSecondaryContainer = StatusDiprosesText,
    tertiary = Success,
    onTertiary = SurfaceWhite,
    tertiaryContainer = StatusSelesaiBg,
    onTertiaryContainer = StatusSelesaiText,
    background = AppBackground,
    onBackground = Ink,
    surface = SurfaceWhite,
    onSurface = Ink,
    surfaceVariant = SurfaceSoft,
    onSurfaceVariant = Muted,
    outline = BorderSoftBlue,
    outlineVariant = BorderSoft,
    error = Error,
    onError = SurfaceWhite,
    errorContainer = ErrorSoft,
    onErrorContainer = Error,
)

/**
 * Tema utama aplikasi SapaMart (mode terang mengikuti referensi desain).
 */
@Composable
fun SapaMartTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = SapaMartLightColorScheme,
        typography = SapaMartTypography,
        shapes = SapaMartShapes,
        content = content,
    )
}

/**
 * Alias sementara agar titik masuk template yang ada tetap terkompilasi sebelum layar Home dirakit.
 */
@Composable
fun ChatbotpenjualanTheme(
    content: @Composable () -> Unit,
) {
    SapaMartTheme(content = content)
}
