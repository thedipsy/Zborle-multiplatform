package mk.ukim.finki.zborle.auth.domain

import kotlinx.coroutines.flow.Flow
import mk.ukim.finki.zborle.auth.domain.models.AuthUser

/**
 * Defines authentication operations and provides access to the current user.
 *
 * Handles email and Google authentication, account verification,
 * password recovery, and sign-out.
 */
interface AuthRepository {

    /**
     * Observes the currently authenticated user.
     */
    val currentUser: Flow<AuthUser?>

    /**
     * Signs in an existing user with email and password.
     *
     * @param email User's email address.
     * @param password User's password.
     */
    suspend fun signInWithEmail(email: String, password: String)

    /**
     * Registers a new user with email and password.
     *
     * @param email User's email address.
     * @param password User's password.
     */
    suspend fun registerWithEmail(email: String, password: String)

    /**
     * Sends a verification email to the currently authenticated user.
     */
    suspend fun sendEmailVerification()

    /**
     * Refreshes the current user's email verification status.
     */
    suspend fun verifyEmail()

    /**
     * Sends a password reset email to the specified address.
     *
     * @param email Email address associated with the account.
     */
    suspend fun sendPasswordResetEmail(email: String)

    /**
     * Signs out the currently authenticated user.
     */
    suspend fun signOut()

    /**
     * Authenticates a user using Google credentials.
     *
     * @param idToken Google ID token.
     * @param accessToken Optional Google access token.
     */
    suspend fun signInWithGoogle(
        idToken: String,
        accessToken: String? = null,
    )
}
