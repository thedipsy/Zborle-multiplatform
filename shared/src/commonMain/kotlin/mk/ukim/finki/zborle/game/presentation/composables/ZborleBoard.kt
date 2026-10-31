package mk.ukim.finki.zborle.game.presentation.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.composables.ZborleWord
import mk.ukim.finki.zborle.game.domain.models.GuessAttempts

/**
 * Displays the board containing all guess attempts.
 *
 * @param guessAttempts the list of guesses to display on the board.
 */
@Composable
fun ZborleBoard(
    guessAttempts: GuessAttempts,
    modifier: Modifier = Modifier,
) = Column(
    modifier = modifier
        .fillMaxWidth(),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(2.dp, Alignment.CenterVertically),
) {
    guessAttempts.forEach { guess ->
        ZborleWord( modifier = Modifier.weight(1f), guessState = guess)
    }
}

@Preview
@Composable
fun ZborleBoardPreview() =
    ZborleTheme {
        Surface {
            ZborleBoard(
                modifier = Modifier.fillMaxWidth()
                    .height(400.dp),
                guessAttempts = guessAttemptsPreview
            )
        }
    }