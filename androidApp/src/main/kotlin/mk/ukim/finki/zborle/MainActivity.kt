package mk.ukim.finki.zborle

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.lifecycle.lifecycleScope
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.launch
import mk.ukim.finki.zborle.auth.GoogleSignInManager

class MainActivity : ComponentActivity() {

    private val googleSignInManager by lazy { GoogleSignInManager(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        requestNotificationPermission()
        FirebaseMessaging.getInstance().register()

        setContent {
            App(
                onGoogleSignIn = { onStarted, onSuccess, onCancelled, onError ->
                    lifecycleScope.launch {
                        try {
                            val idToken = googleSignInManager.getGoogleIdToken(onStarted)
                            onSuccess(idToken, null)
                        } catch (_: GetCredentialCancellationException) {
                            onCancelled()
                        } catch (_: Exception) {
                            onError()
                        }
                    }
                },
            )
        }
    }

    private val notificationPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                Log.d("FCM", "Notification permission granted")
            }
        }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                notificationPermissionLauncher.launch(
                    Manifest.permission.POST_NOTIFICATIONS
                )
            }
        }
    }
}