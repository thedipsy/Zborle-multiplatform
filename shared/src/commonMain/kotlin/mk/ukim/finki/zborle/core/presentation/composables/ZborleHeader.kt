package mk.ukim.finki.zborle.core.presentation.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.zborle_logo
import zborle.shared.generated.resources.zborle_title

/**
 * Displays the Zborle logo and title in a vertically centered header.
 */
@Composable
fun ZborleHeader() =
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            modifier = Modifier.size(128.dp)
                .padding(8.dp)
                .clip(RoundedCornerShape(12.dp)),
            painter = painterResource(Res.drawable.zborle_logo),
            contentDescription = null,
            tint = Color.Unspecified,
        )
        Text(
            text = stringResource(Res.string.zborle_title).uppercase(),
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = ZborleTheme.textColors.default,
        )
    }