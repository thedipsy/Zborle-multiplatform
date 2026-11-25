package mk.ukim.finki.zborle.game.presentation.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.question_mark
import zborle.shared.generated.resources.statistics
import zborle.shared.generated.resources.zborle_title

val ToolbarPadding = 84.dp

/**
 * Displays the toolbar with the Zborle title and icons for the how-to-play
 * instructions and game statistics.
 *
 * @param onHowToIconClick callback invoked when the how-to-play icon is clicked.
 * @param onStatisticsIconClick callback invoked when the statistics icon is clicked.
 * @param onProfileShow callback invoked when the profile icon is clicked.
 */
@Composable
fun ZborleToolbar(
    onHowToIconClick: () -> Unit,
    onStatisticsIconClick: () -> Unit,
    onProfileShow: () -> Unit,
) = Box(
    modifier = Modifier
        .heightIn(ToolbarPadding)
        .fillMaxWidth()
        .statusBarsPadding()
) {
    Icon(
        modifier = Modifier
            .padding(16.dp)
            .size(28.dp)
            .clip(RoundedCornerShape(2.dp))
            .clickable { onHowToIconClick() }
            .align(Alignment.CenterStart),
        painter = painterResource(Res.drawable.question_mark),
        contentDescription = null,
        tint = ZborleTheme.iconColors.default,
    )

    Text(
        modifier = Modifier
            .padding(8.dp)
            .align(Alignment.Center),
        text = stringResource(Res.string.zborle_title).uppercase(),
        fontSize = 36.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )

    Icon(
        modifier = Modifier
            .padding(end = 64.dp, top = 16.dp, start = 16.dp, bottom = 16.dp)
            .size(28.dp)
            .clip(RoundedCornerShape(2.dp))
            .clickable { onProfileShow() }
            .align(Alignment.CenterEnd),
        imageVector = Icons.Outlined.AccountCircle,
        contentDescription = null,
        tint = ZborleTheme.iconColors.default,
    )

    Icon(
        modifier = Modifier
            .padding(16.dp)
            .size(28.dp)
            .clip(RoundedCornerShape(2.dp))
            .clickable { onStatisticsIconClick() }
            .align(Alignment.CenterEnd),
        painter = painterResource(Res.drawable.statistics),
        contentDescription = null,
        tint = ZborleTheme.iconColors.default,
    )
}