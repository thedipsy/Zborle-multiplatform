package mk.ukim.finki.zborle.game.presentation.composables.dialogs

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.composables.Dialog
import mk.ukim.finki.zborle.core.presentation.composables.ZborleWord
import mk.ukim.finki.zborle.core.presentation.utils.parseBold
import mk.ukim.finki.zborle.game.domain.models.GuessExamples
import mk.ukim.finki.zborle.game.domain.models.GuessState
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.correct_position_example
import zborle.shared.generated.resources.descriptionOne
import zborle.shared.generated.resources.descriptionTitle
import zborle.shared.generated.resources.descriptionTwo
import zborle.shared.generated.resources.examples
import zborle.shared.generated.resources.how_to_play
import zborle.shared.generated.resources.incorrect_example
import zborle.shared.generated.resources.new_zborle_daily
import zborle.shared.generated.resources.partially_correct_example

/**
 * Displays a dialog explaining how to play Zborle.
 *
 * @param guessExamples the examples used to illustrate how guess results are evaluated.
 * @param onDismissRequest callback invoked when the dialog is dismissed.
 */
@Composable
fun HowToPlayDialog(
    guessExamples: GuessExamples,
    onDismissRequest: () -> Unit
) = Dialog(
    title = Res.string.how_to_play,
    onDismissRequest = { onDismissRequest() },
) {
    HowToPlayDescription()
    Spacer(modifier = Modifier.size(8.dp))

    HowToPlayExample(guessExamples)
    Spacer(modifier = Modifier.size(8.dp))

    DescriptionText(Res.string.new_zborle_daily)
}

@Composable
private fun HowToPlayExample(guessExamples: GuessExamples) {
    HorizontalDivider(color = ZborleTheme.statusColors.defaultBoardBorder)
    Text(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        text = stringResource(Res.string.examples),
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        textAlign = TextAlign.Center
    )

    if (guessExamples.size == 3) {
        PositionExample(guessExamples[0], Res.string.correct_position_example)
        PositionExample(guessExamples[1], Res.string.partially_correct_example)
        PositionExample(guessExamples[2], Res.string.incorrect_example)
    }
    HorizontalDivider(color = ZborleTheme.statusColors.defaultBoardBorder)
}

@Composable
private fun PositionExample(guessState: GuessState, text: StringResource) {
    ZborleWord(guessState)

    Text(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 12.dp),
        text = stringResource(text).parseBold(),
        fontSize = 14.sp,
        textAlign = TextAlign.Center,
        color = ZborleTheme.textColors.default,
    )
}

@Composable
private fun HowToPlayDescription() {
    DescriptionText(text = Res.string.descriptionTitle)
    DescriptionText(text = Res.string.descriptionOne)
    DescriptionText(text = Res.string.descriptionTwo)
}

@Composable
private fun DescriptionText(text: StringResource) = Text(
    modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 4.dp),
    text = stringResource(text).parseBold(),
    fontSize = 16.sp,
    textAlign = TextAlign.Center,
    color = ZborleTheme.textColors.default,
)