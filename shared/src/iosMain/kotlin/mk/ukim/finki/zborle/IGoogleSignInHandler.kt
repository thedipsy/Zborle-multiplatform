package mk.ukim.finki.zborle

/**
 * Defines the interface for retrieving Google authentication tokens on iOS.
 */
interface IGoogleSignInHandler {

    /**
     * Retrieves Google authentication tokens using the native iOS SDK.
     *
     * @param onStarted Called when the sign-in process starts.
     * @param onSuccess Called with the Google ID token and optional access token.
     * @param onCancelled Called when the user cancels sign-in.
     * @param onError Called with an error message if sign-in fails.
     */
    fun getGoogleIdToken(
        onStarted: () -> Unit,
        onSuccess: (String, String?) -> Unit,
        onCancelled: () -> Unit,
        onError: (String) -> Unit,
    )
}
