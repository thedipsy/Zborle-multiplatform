package mk.ukim.finki.zborle.game.presentation.composables.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.composables.Dialog
import mk.ukim.finki.zborle.game.presentation.uistate.DialogState
import mk.ukim.finki.zborle.statistics.domain.model.PlayerStatistics
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.best_streak
import zborle.shared.generated.resources.current_streak
import zborle.shared.generated.resources.distribution
import zborle.shared.generated.resources.overall_attempts_text
import zborle.shared.generated.resources.statistics
import zborle.shared.generated.resources.success_rate

/**
 * Displays a dialog with the USER's game statistics.
 *
 * @param dialog the state containing the statistics to display.
 * @param onDismissRequest callback invoked when the dialog is dismissed.
 */
@Composable
fun StatisticsDialog(
    dialog: DialogState.Statistics,
    onDismissRequest: () -> Unit
) = Dialog(
    title = Res.string.statistics,
    onDismissRequest = onDismissRequest
) {
    when (dialog) {
        DialogState.Statistics.Loading -> LoadingStatistics()
        is DialogState.Statistics.Content -> StatisticsContent(dialog.statistics)
        is DialogState.Statistics.Error -> ErrorStatistics(dialog.message)
    }
}

@Composable
private fun StatisticsContent(
    statistics: PlayerStatistics
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            PercentageInfo(
                value = statistics.gamesPlayed,
                label = stringResource(Res.string.overall_attempts_text)
            )

            PercentageInfo(
                value = statistics.winPercentage,
                label = stringResource(Res.string.success_rate)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            PercentageInfo(
                value = statistics.currentStreak,
                label = stringResource(Res.string.current_streak)
            )

            PercentageInfo(
                value = statistics.maxStreak,
                label = stringResource(Res.string.best_streak)
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = stringResource(Res.string.distribution),
            modifier = Modifier.fillMaxWidth(),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            color = ZborleTheme.textColors.onContrast,
        )

        Spacer(modifier = Modifier.height(16.dp))

        GuessDistributionChart(
            distribution = statistics.guessDistribution
        )
    }
}


@Composable
private fun RowScope.PercentageInfo(
    value: String,
    label: String
) {
    Column(
        modifier = Modifier.weight(1f),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            modifier = Modifier.padding(bottom = 6.dp),
            text = value,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            textAlign = TextAlign.Center,
            color = ZborleTheme.textColors.onContrast,
        )

        Text(
            text = label,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            color = ZborleTheme.textColors.onContrast,
            lineHeight = 14.sp,
        )
    }
}

@Composable
private fun GuessDistributionChart(
    distribution: Map<String, Int>
) {
    val maxCount = (1..6)
        .maxOf { distribution[it.toString()] ?: 0 }
        .coerceAtLeast(1)

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        (1..6).forEach { attempt ->
            val count = distribution[attempt.toString()] ?: 0
            val fraction = count.toFloat() / maxCount

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = attempt.toString(),
                    modifier = Modifier.width(24.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = ZborleTheme.textColors.onContrast,
                )

                BoxWithConstraints(
                    modifier = Modifier
                        .weight(1f)
                        .height(26.dp)
                ) {
                    val barWidth = if (count == 0) {
                        28.dp
                    } else {
                        maxWidth * fraction
                    }

                    Box(
                        modifier = Modifier
                            .width(barWidth.coerceAtMost(maxWidth))
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(4.dp))
                            .background(ZborleTheme.statusColors.correctBackground),
                        contentAlignment = Alignment.CenterEnd
                    ) {
                        Text(
                            text = count.toString(),
                            modifier = Modifier.padding(horizontal = 8.dp),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LoadingStatistics() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = 40.dp),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorStatistics(errorMessage: StringResource) =
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(errorMessage),
            color = ZborleTheme.textColors.error,
            textAlign = TextAlign.Center
        )
    }