package mk.ukim.finki.zborle

import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController(
    googleSignInHandler: IGoogleSignInHandler,
) = ComposeUIViewController {
    App(
        onGoogleSignIn = { onStarted,
                           onSuccess,
                           onCancelled,
                           onError ->

            googleSignInHandler.getGoogleIdToken(
                onStarted = onStarted,
                onSuccess = onSuccess,
                onCancelled = onCancelled,
                onError = onError,
            )
        },
    )
}
