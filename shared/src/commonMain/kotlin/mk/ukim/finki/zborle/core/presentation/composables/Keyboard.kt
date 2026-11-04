package mk.ukim.finki.zborle.core.presentation.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.rememberKeyboardHaptic
import mk.ukim.finki.zborle.game.domain.models.LetterStatus
import mk.ukim.finki.zborle.game.presentation.composables.letterInputStatePreview
import org.jetbrains.compose.resources.painterResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.remove_keyboard

private val cornerRadius = 8.dp

/**
 * Displays a custom Macedonian keyboard with letter status indicators and haptic feedback.
 *
 * @param letterInputState List of letters and their current evaluation statuses.
 * @param onEnterClicked Called when the Enter key is pressed.
 * @param onLetterEntered Called when a letter key is pressed.
 * @param onBackspaceClicked Called when the Backspace key is pressed.
 * @param modifier Modifier applied to the keyboard.
 */
@Composable
fun MacedonianKeyboard(
    letterInputState: List<Pair<String, LetterStatus>>,
    onEnterClicked: () -> Unit,
    onLetterEntered: (String) -> Unit,
    onBackspaceClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(6.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (letterInputState.size < 31) return

        // Split the list into three parts
        val firstRow = letterInputState.subList(0, 13)
        val secondRow = letterInputState.subList(13, 24)
        val thirdRow = letterInputState.subList(24, 31)

        listOf(firstRow, secondRow, thirdRow).forEachIndexed { index, row ->
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                if (index == 2) {
                    EnterButton(onEnterClicked)
                }

                for (letterState in row) {
                    LetterButton(letterState = letterState, onLetterSelected = onLetterEntered)
                }

                if (index == 2) {
                    BackspaceButton(onBackspaceClicked)
                }
            }
        }
    }
}

@Composable
private fun EnterButton(onEnterClicked: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxHeight()
            .background(
                ZborleTheme.statusColors.defaultKeyboardBackground,
                RoundedCornerShape(cornerRadius)
            )
            .clip(RoundedCornerShape(cornerRadius))
            .keyboardClickable {
                onEnterClicked()
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            modifier = Modifier.padding(4.dp),
            text = "ENTER",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = ZborleTheme.textColors.default,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun RowScope.LetterButton(
    letterState: Pair<String, LetterStatus>,
    onLetterSelected: (String) -> Unit
) {
    val (letter, letterStatus) = letterState

    //TODO extract repeating  color logic
    val textColor =
        if (letterStatus == LetterStatus.DEFAULT) ZborleTheme.textColors.default else ZborleTheme.textColors.onContrast
    val backgroundColor = when (letterStatus) {
        LetterStatus.CORRECT -> ZborleTheme.statusColors.correctBackground
        LetterStatus.PARTIALLY_CORRECT -> ZborleTheme.statusColors.partiallyCorrectBackground
        LetterStatus.NOT_CORRECT -> ZborleTheme.statusColors.incorrectBackground
        LetterStatus.DEFAULT -> ZborleTheme.statusColors.defaultKeyboardBackground
    }

    Box(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .background(backgroundColor, RoundedCornerShape(cornerRadius))
            .clip(RoundedCornerShape(cornerRadius))
            .keyboardClickable {
                onLetterSelected(letter)
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            modifier = Modifier.padding(2.dp),
            text = letter,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = textColor,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun BackspaceButton(onBackspaceClicked: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxHeight()
            .background(
                ZborleTheme.statusColors.defaultKeyboardBackground,
                RoundedCornerShape(cornerRadius)
            )
            .clip(RoundedCornerShape(cornerRadius))
            .keyboardClickable {
                onBackspaceClicked()
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = Modifier.padding(12.dp).size(36.dp),
            painter = painterResource(Res.drawable.remove_keyboard),
            contentDescription = null,
            tint = ZborleTheme.textColors.default,
        )
    }
}

@Composable
fun Modifier.keyboardClickable(onClick: () -> Unit): Modifier {
    val performHaptic = rememberKeyboardHaptic()

    return clickable {
        performHaptic()
        onClick()
    }
}

@Preview
@Composable
fun KeyboardPreview() =
    ZborleTheme {
        Surface {
            MacedonianKeyboard(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                letterInputState = letterInputStatePreview,
                onEnterClicked = {},
                onLetterEntered = {},
                onBackspaceClicked = {},
            )
        }
    }