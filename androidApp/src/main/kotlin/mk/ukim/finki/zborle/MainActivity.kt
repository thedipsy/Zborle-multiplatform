package mk.ukim.finki.zborle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import mk.ukim.finki.zborle.auth.GoogleSignInManager

class MainActivity : ComponentActivity() {

    private val googleSignInManager by lazy { GoogleSignInManager(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(
                onGoogleSignIn = { onStarted, onSuccess, onCancelled, onError ->
                    lifecycleScope.launch {
                        try {
                            val idToken = googleSignInManager.getGoogleIdToken(onStarted)
                            onSuccess(idToken, null)
                        } catch (_: GetCredentialCancellationException) {
                            onCancelled()
                        } catch (exception: Exception) {
                            onError(exception.message.orEmpty())
                        }
                    }
                },
            )
        }
    }
}