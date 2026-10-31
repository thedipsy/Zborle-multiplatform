package mk.ukim.finki.zborle.core.presentation

import androidx.compose.runtime.Composable

/**
 * Provides a platform-specific callback for keyboard haptic feedback.
 *
 * @return A callback that triggers haptic feedback when invoked.
 */
@Composable
expect fun rememberKeyboardHaptic(): () -> Unit