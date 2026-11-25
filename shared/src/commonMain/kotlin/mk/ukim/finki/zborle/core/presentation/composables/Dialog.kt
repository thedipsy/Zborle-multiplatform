package mk.ukim.finki.zborle.core.presentation.composables


import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.zborle_title

/**
 * Displays a customizable dialog with a title, dismiss button, and scrollable content.
 *
 * @param title String resource used as the dialog title.
 * @param onDismissRequest Called when the dialog is dismissed.
 * @param content Composable content displayed inside the dialog.
 */
@Composable
fun Dialog(
    title: StringResource,
    onDismissRequest: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) = Dialog(
    onDismissRequest = { onDismissRequest() },
    properties = DialogProperties(usePlatformDefaultWidth = false)
) {
    Card(
        modifier = Modifier
            .wrapContentSize()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            DialogHeader(title = title, onDismissRequest = onDismissRequest)
            Spacer(modifier = Modifier.size(16.dp))

            content()
        }
    }
}

@Composable
private fun DialogHeader(title: StringResource, onDismissRequest: () -> Unit) =
    Box(modifier = Modifier.fillMaxWidth()) {
        Text(
            modifier = Modifier.align(Alignment.Center),
            text = stringResource(title),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = ZborleTheme.textColors.default,
        )

        Icon(
            modifier = Modifier
                .padding(4.dp)
                .size(32.dp)
                .align(Alignment.CenterEnd)
                .clip(RoundedCornerShape(4.dp))
                .clickable { onDismissRequest() },
            imageVector = Icons.Default.Close,
            contentDescription = null,
            tint = ZborleTheme.iconColors.default,
        )
    }

@Preview
@Composable
fun DialogHeaderPreview() =
    ZborleTheme {
        Surface {
            DialogHeader(title = Res.string.zborle_title, onDismissRequest = {})
        }
    }