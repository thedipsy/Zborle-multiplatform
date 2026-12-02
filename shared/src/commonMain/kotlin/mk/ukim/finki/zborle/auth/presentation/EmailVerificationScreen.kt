package mk.ukim.finki.zborle.auth.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.LightGreen
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.composables.LogoutButton
import mk.ukim.finki.zborle.core.presentation.utils.parseBold
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.check_inbox
import zborle.shared.generated.resources.check_spam
import zborle.shared.generated.resources.continue_button
import zborle.shared.generated.resources.email_verification_link_sent
import zborle.shared.generated.resources.email_verification_link_sent_email
import zborle.shared.generated.resources.send_again

/**
 * Displays the email verification screen for users awaiting account verification.
 *
 * @param email Email address to which the verification link was sent.
 * @param onVerifyEmail Called when the USER attempts to confirm email verification.
 * @param onSendAgain Called when the USER requests another verification email.
 * @param onSignOut Called when the USER chooses to sign out.
 */
@Composable
fun EmailVerificationScreen(
    email: String?,
    onVerifyEmail: () -> Unit,
    onSendAgain: () -> Unit,
    onSignOut: () -> Unit,
) = Column(
    modifier = Modifier
        .fillMaxSize()
        .padding(all = 16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
) {
    Icon(
        modifier = Modifier.padding(16.dp).size(68.dp),
        imageVector = Icons.Default.Email,
        tint = LightGreen,
        contentDescription = null,
    )

    Text(
        text = stringResource(Res.string.check_inbox),
        modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        color = MaterialTheme.colorScheme.onSurface,
    )

    val verificationText =
        email?.let { stringResource(Res.string.email_verification_link_sent_email, it) }
            ?: stringResource(Res.string.email_verification_link_sent)

    Text(
        text = verificationText.parseBold(),
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        textAlign = TextAlign.Center,
        color = MaterialTheme.colorScheme.onSurface,
    )

    Text(
        text = stringResource(Res.string.check_spam),
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        textAlign = TextAlign.Center,
        fontSize = 12.sp,
        softWrap = false,
        color = MaterialTheme.colorScheme.onSurface,
    )

    Button(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        onClick = onVerifyEmail,
    ) {
        Text(text = stringResource(Res.string.continue_button))
    }

    TextButton(
        modifier = Modifier.padding(top = 4.dp),
        onClick = onSendAgain,
    ) {
        Text(text = stringResource(Res.string.send_again))
    }

    LogoutButton(onSignOut = onSignOut)
}

@Preview
@Composable
fun EmailVerificationScreenPreview() =
    ZborleTheme {
        Surface {
            EmailVerificationScreen(
                email = "email@gmail.com",
                onVerifyEmail = {},
                onSendAgain = {},
                onSignOut = {},
            )
        }
    }