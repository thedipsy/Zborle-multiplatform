package mk.ukim.finki.zborle.core.presentation.composables

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.game.domain.models.GuessState
import mk.ukim.finki.zborle.game.domain.models.LetterStatus
import kotlin.time.Duration.Companion.milliseconds

/**
 * Displays a row of letter tiles representing a word guess.
 *
 * @param guessState Current guess containing letters and their statuses.
 * @param modifier Modifier applied to the word container.
 */
@Composable
fun ZborleWord(guessState: GuessState, modifier: Modifier = Modifier) =
    BoxWithConstraints(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        val rowWidth = minOf(
            maxWidth,
            maxHeight * 5,
        )
        Row(
            modifier = Modifier.width(rowWidth),
            horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
        ) {
            guessState.results.forEachIndexed { index, result ->
                ZborleTile(letter = result.letter, letterStatus = result.status, index = index)
            }
        }

    }

@Composable
fun RowScope.ZborleTile(
    letter: Char,
    letterStatus: LetterStatus,
    index: Int,
) {
    val rotationX = remember { Animatable(0f) }
    val scale = remember { Animatable(1f) }

    var currentStatus by remember { mutableStateOf(LetterStatus.DEFAULT) }

    val backgroundColor = backgroundColor(letterStatus = currentStatus)

    val textColor = if (currentStatus == LetterStatus.DEFAULT) {
        ZborleTheme.textColors.default
    } else {
        ZborleTheme.textColors.onContrast
    }

    val cornerRadius = 12.dp

    val borderModifier = if (currentStatus == LetterStatus.DEFAULT) {
        Modifier.border(
            width = 2.dp,
            color = if (letter.isLetter()) {
                ZborleTheme.statusColors.activeBoardBorder
            } else {
                ZborleTheme.statusColors.defaultBoardBorder
            },
            shape = RoundedCornerShape(cornerRadius)
        )
    } else {
        Modifier
    }

    Box(
        modifier = Modifier
            .weight(1f)
            .aspectRatio(1f)
            .graphicsLayer {
                this.rotationX = rotationX.value
                this.scaleX = scale.value
                this.scaleY = scale.value
            }
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(cornerRadius)
            )
            .then(borderModifier),
        contentAlignment = Alignment.Center
    ) {
        Text(
            modifier = Modifier.graphicsLayer {
                // rotate text in opposite direction so the USER does not see the letters flipped.
                this.rotationX = -rotationX.value
            },
            text = letter.uppercase(),
            fontSize = 24.sp,
            color = textColor,
            fontWeight = FontWeight.Bold
        )
    }

    // Bounce when entering a letter.
    LaunchedEffect(letter) {
        if (letter.isLetter() && letterStatus == LetterStatus.DEFAULT) {
            scale.snapTo(1.1f)
            scale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow,
                )
            )
        }
    }

    // Flip when submitting a guess.
    LaunchedEffect(letterStatus) {
        if (letterStatus == LetterStatus.DEFAULT) {
            rotationX.snapTo(0f)
            currentStatus = LetterStatus.DEFAULT
            return@LaunchedEffect
        }

        // Delay based on tile position.
        delay((index * 200L).milliseconds)

        rotationX.snapTo(0f)

        // Animate to 90f
        rotationX.animateTo(
            targetValue = 90f,
            animationSpec = tween(
                durationMillis = 250,
                easing = LinearEasing
            )
        )

        // Update status when reaching 90f
        currentStatus = letterStatus

        // Animate to 180f after updating status
        rotationX.animateTo(
            targetValue = 180f,
            animationSpec = tween(
                durationMillis = 250,
                easing = LinearEasing
            )
        )
    }
}

@Composable
private fun backgroundColor(letterStatus: LetterStatus) = when (letterStatus) {
    LetterStatus.CORRECT -> ZborleTheme.statusColors.correctBackground
    LetterStatus.PARTIALLY_CORRECT -> ZborleTheme.statusColors.partiallyCorrectBackground
    LetterStatus.NOT_CORRECT -> ZborleTheme.statusColors.incorrectBackground
    LetterStatus.DEFAULT -> ZborleTheme.statusColors.defaultBoardBackground
}