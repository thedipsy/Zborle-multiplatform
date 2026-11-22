package mk.ukim.finki.zborle.auth.data

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.GoogleAuthProvider
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import mk.ukim.finki.zborle.auth.data.mappers.AuthUserMapper
import mk.ukim.finki.zborle.auth.domain.AuthRepository
import mk.ukim.finki.zborle.auth.domain.models.AuthUser

/**
 * Firebase implementation of [AuthRepository].
 *
 * Handles email and Google authentication, email verification,
 * password recovery, and sign-out using Firebase Authentication.
 *
 * @param authUserMapper Maps Firebase users to domain [AuthUser] models.
 */
class FirebaseAuthRepository(
    private val authUserMapper: AuthUserMapper = AuthUserMapper(),
) : AuthRepository {

    private val auth = Firebase.auth

    private val verifiedUser = MutableStateFlow<AuthUser?>(null)

    /**
     * Observes the currently authenticated USER.
     */
    override val currentUser: Flow<AuthUser?> = merge(
        auth.authStateChanged.map { user ->
            user?.let(authUserMapper::fromDto)
        },
        verifiedUser.filterNotNull(),
    ).distinctUntilChanged()

    /**
     * Signs in an existing USER with email and password.
     *
     * @param email User's email address.
     * @param password User's password.
     */
    override suspend fun signInWithEmail(email: String, password: String) {
        val result = auth.signInWithEmailAndPassword(
            email = email,
            password = password,
        )
        result.user?.let { user ->
            if (!user.isEmailVerified) {
                user.sendEmailVerification()
            }
        } ?: error("Sign-in succeeded but no USER was returned.")
    }

    /**
     * Registers a new USER with email and password.
     *
     * @param email User's email address.
     * @param password User's password.
     */
    override suspend fun registerWithEmail(email: String, password: String) {
        val result = auth.createUserWithEmailAndPassword(
            email = email,
            password = password,
        )
        result.user?.let { user ->
            if (!user.isEmailVerified) {
                user.sendEmailVerification()
            }
        } ?: error("Registration succeeded but no USER was returned.")
    }

    /**
     * Sends a verification email to the currently authenticated USER.
     */
    override suspend fun sendEmailVerification() {
        val user = auth.currentUser ?: error("No authenticated USER found.")

        user.sendEmailVerification()
    }

    /**
     * Refreshes the current USER's email verification status.
     */
    override suspend fun verifyEmail() {
        val user = auth.currentUser ?: error("No authenticated USER found.")

        user.reload()
        auth.currentUser?.let { user ->
            if (user.isEmailVerified) {
                verifiedUser.value = user.let(authUserMapper::fromDto)
            }
        }
    }

    /**
     * Sends a password reset email to the specified address.
     *
     * @param email Email address associated with the account.
     */
    override suspend fun sendPasswordResetEmail(email: String) {
        auth.sendPasswordResetEmail(email)
    }

    /**
     * Signs out the currently authenticated USER.
     */
    override suspend fun signOut() {
        auth.signOut()
        verifiedUser.value = null
    }

    /**
     * Authenticates a USER using Google credentials.
     *
     * @param idToken Google ID token.
     * @param accessToken Optional Google access token.
     */
    override suspend fun signInWithGoogle(
        idToken: String,
        accessToken: String?,
    ) {
        val credential = GoogleAuthProvider.credential(
            idToken = idToken,
            accessToken = accessToken,
        )

        val result = auth.signInWithCredential(credential)

        if (result.user == null) error("Google sign-in succeeded but no USER was returned.")
    }

    override suspend fun getIdToken(): String? {
        return auth.currentUser?.getIdToken(forceRefresh = false)
    }
}