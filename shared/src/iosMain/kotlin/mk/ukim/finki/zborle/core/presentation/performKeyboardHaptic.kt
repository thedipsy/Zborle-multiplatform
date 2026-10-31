package mk.ukim.finki.zborle.core.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import platform.UIKit.UIImpactFeedbackGenerator
import platform.UIKit.UIImpactFeedbackStyle

@Composable
actual fun rememberKeyboardHaptic(): () -> Unit {
    val generator =
        remember { UIImpactFeedbackGenerator(style = UIImpactFeedbackStyle.UIImpactFeedbackStyleLight) }

    return {
        generator.impactOccurred()
        generator.prepare()
    }
}