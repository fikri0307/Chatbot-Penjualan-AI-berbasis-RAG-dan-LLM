package com.fikri.chatbotpenjualan.ui.theme

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.unit.dp

/**
 * Konstanta durasi, skala tekan, dan transisi animasi SapaMart (Bagian 8).
 */
object SapaMartMotion {
    const val GENTLE_FLOAT_HALF_CYCLE_MS = 1800
    const val GENTLE_FLOAT_PEAK_DP = -4f

    const val TYPING_BOUNCE_DURATION_MS = 1200
    const val TYPING_DOT_STAGGER_MS = 180
    const val TYPING_BOUNCE_PEAK_DP = -4f
    const val TYPING_MIN_ALPHA = 0.4f

    const val BOT_TYPING_SIMULATION_MS = 750L
    const val INLINE_ORDER_FLASH_MS = 450L
    const val PRODUCT_ADD_FLASH_MS = 900L
    const val DETAIL_ADD_FLASH_MS = 1400L
    const val PROFILE_SAVED_FLASH_MS = 1500L

    const val TRANSITION_FAST_MS = 150
    const val TRANSITION_COLOR_MS = 200
    const val TRANSITION_MEDIUM_MS = 300

    const val PRESS_SCALE_LARGE = 0.98f
    const val PRESS_SCALE_SMALL = 0.95f
    const val PRESS_SCALE_CARD = 0.99f
    const val ACTIVE_POP_SCALE = 1.05f

    val toggleKnobTravel = 20.dp
}

/**
 * Animasi `gentleFloat` (0 dp ke -4 dp, 3,6 detik siklus bolak-balik) untuk SapaBotMascot.
 */
@Composable
fun rememberGentleFloatDp(enabled: Boolean): State<Float> {
    val transition = rememberInfiniteTransition(label = "gentleFloat")
    return transition.animateFloat(
        initialValue = 0f,
        targetValue = if (enabled) SapaMartMotion.GENTLE_FLOAT_PEAK_DP else 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = SapaMartMotion.GENTLE_FLOAT_HALF_CYCLE_MS,
                easing = FastOutSlowInEasing,
            ),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "gentleFloatOffset",
    )
}
