package mk.ukim.finki.zborle.core.presentation

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

val LightGreen = Color(0xFF5ec16a)
val DarkGreen = Color(0xFF438A4B)

val Orange = Color(0xFFe2b43f)
val Black = Color(0xFF000000)
val White = Color(0xFFFFFFFF)
val Gray = Color(0xFF64758b)
val LightGray = Color(0xFFE2E8f0)
val VeryLightGray = Color(0xFFF0F2F6)
val NewDarkGray = Color(0xFF1E293B)
val MediumGray = Color(0xFF334156)
val DarkGray = Color(0xFF444444)
val LightRed =Color(0xFFFF9494)
val Red =Color(0xFFED4337)

val PrimaryGreen = LightGreen
val SecondaryGreen = DarkGreen

@Immutable
data class ButtonColors(
    val background: Color = Color.Unspecified,
    val text: Color = Color.Unspecified,
    val buttonText: Color = Color.Unspecified,
)

@Immutable
data class StatusColors(
    val correctBackground: Color = Color.Unspecified,
    val partiallyCorrectBackground: Color = Color.Unspecified,
    val incorrectBackground: Color = Color.Unspecified,

    val defaultKeyboardBackground: Color = Color.Unspecified,
    val defaultBoardBackground: Color = Color.Unspecified,

    val defaultBoardBorder: Color = Color.Unspecified,
    val activeBoardBorder: Color = Color.Unspecified
)

@Immutable
data class TextColors(
    val success: Color = Color.Unspecified,
    val default: Color = Color.Unspecified,
    val onContrast: Color = Color.Unspecified,
    val error: Color = Color.Unspecified,
)

@Immutable
data class IconColors(
    val default: Color = Color.Unspecified,
    val red: Color = Color.Unspecified,
)