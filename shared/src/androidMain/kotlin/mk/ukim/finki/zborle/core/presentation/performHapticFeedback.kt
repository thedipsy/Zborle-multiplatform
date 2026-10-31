package mk.ukim.finki.zborle.core.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback

@Composable
actual fun rememberKeyboardHaptic(): () -> Unit {
    val haptic = LocalHapticFeedback.current

    return {
        haptic.performHapticFeedback(HapticFeedbackType.KeyboardTap)
    }
}