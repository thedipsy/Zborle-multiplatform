package mk.ukim.finki.zborle.core.presentation

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryGreen,
    secondary = DarkGreen,
    onSurface = White,
    background = NewDarkGray,
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    secondary = DarkGreen,
    onSurface = Black,
    background = White,
)

@Composable
fun ZborleTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val buttonColors = if (darkTheme) ButtonDarkColorScheme else ButtonLightColorScheme
    val statusColors =
        if (darkTheme) StatusColorsDarkColorScheme else StatusColorsLightColorScheme
    val textColors =
        if (darkTheme) TextColorsDarkColorScheme else TextColorsLightColorScheme
    val iconColors =
        if (darkTheme) IconColorsDarkColorScheme else IconColorsLightColorScheme

    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    CompositionLocalProvider(
        LocalButtonColors provides buttonColors,
        LocalStatusColors provides statusColors,
        LocalTextColors provides textColors,
        LocalIconColors provides iconColors,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content,
        )
    }
}

val ButtonLightColorScheme = ButtonColors(
    background = Black,
    text = White,
    buttonText = DarkGray,
)

val ButtonDarkColorScheme = ButtonColors(
    background = DarkGreen,
    text = White,
    buttonText = VeryLightGray,
)

val StatusColorsLightColorScheme = StatusColors(
    correctBackground = LightGreen,
    partiallyCorrectBackground = Orange,
    incorrectBackground = Gray,
    defaultBoardBackground = White,
    defaultKeyboardBackground = LightGray,
    defaultBoardBorder = LightGray,
    activeBoardBorder = DarkGray,

)

val StatusColorsDarkColorScheme = StatusColors(
    correctBackground = LightGreen,
    partiallyCorrectBackground = Orange,
    incorrectBackground = Gray,
    defaultBoardBackground = NewDarkGray,
    defaultKeyboardBackground = MediumGray,
    defaultBoardBorder = MediumGray,
    activeBoardBorder = VeryLightGray,
)

val TextColorsDarkColorScheme = TextColors(
    success = LightGreen,
    default = VeryLightGray,
    onContrast = White,
    error = LightRed,
)

val TextColorsLightColorScheme = TextColors(
    success = LightGreen,
    default = NewDarkGray,
    onContrast = White,
    error = Red,
)

val IconColorsDarkColorScheme = IconColors(
    default = VeryLightGray,
    red = LightRed,
)

val IconColorsLightColorScheme = IconColors(
    default = NewDarkGray,
    red = Red,
)

val LocalButtonColors = staticCompositionLocalOf { ButtonColors() }
val LocalStatusColors = staticCompositionLocalOf { StatusColors() }
val LocalTextColors = staticCompositionLocalOf { TextColors() }
val LocalIconColors = staticCompositionLocalOf { IconColors() }

object ZborleTheme {
    val buttonColors: ButtonColors
        @Composable
        get() = LocalButtonColors.current

    val statusColors: StatusColors
        @Composable
        get() = LocalStatusColors.current

    val textColors: TextColors
        @Composable
        get() = LocalTextColors.current

    val iconColors: IconColors
        @Composable
        get() = LocalIconColors.current
}