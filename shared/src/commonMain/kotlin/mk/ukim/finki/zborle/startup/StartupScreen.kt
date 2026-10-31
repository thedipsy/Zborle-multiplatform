package mk.ukim.finki.zborle.startup

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.zborle_logo

/**
 * Displays the Zborle logo centered on the screen during app initialization.
 */
@Composable
fun StartupScreen() =
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            modifier = Modifier.size(128.dp)
                .clip(RoundedCornerShape(12.dp)),
            painter = painterResource(Res.drawable.zborle_logo),
            contentDescription = null,
            tint = Color.Unspecified
        )
    }