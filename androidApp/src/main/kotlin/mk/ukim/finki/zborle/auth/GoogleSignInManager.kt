package mk.ukim.finki.zborle.auth

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import mk.ukim.finki.zborle.R

/**
 * Handles Google Sign-In on Android using Credential Manager.
 */
class GoogleSignInManager(private val context: Context) {
    private val credentialManager by lazy { CredentialManager.create(context) }

    /**
     * Retrieves a Google ID token using the native Android credential picker.
     *
     * @param onStarted Called when the sign-in process starts.
     * @return The Google ID token used for Firebase authentication.
     */
    suspend fun getGoogleIdToken(onStarted: () -> Unit): String {
        val googleIdOption = GetGoogleIdOption.Builder()
            .setServerClientId(context.getString(R.string.default_web_client_id))
            .setFilterByAuthorizedAccounts(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        onStarted()

        val result = credentialManager.getCredential(
            context = context,
            request = request,
        )
        val credential = result.credential

        if (credential !is CustomCredential && credential.type != GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            throw IllegalStateException("Unexpected credential type")
        }
        return GoogleIdTokenCredential.createFrom(credential.data).idToken
    }
}