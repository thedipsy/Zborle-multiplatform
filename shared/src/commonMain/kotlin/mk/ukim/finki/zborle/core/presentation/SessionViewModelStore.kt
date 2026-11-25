package mk.ukim.finki.zborle.core.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner

/**
 * Provides a session-scoped ViewModelStore for the given user.
 *
 * Retains ViewModels while the user session is active and clears them
 * when the user changes or the scope leaves composition.
 *
 * @param userId Unique identifier of the current user.
 * @param content Composable content that shares the session-scoped ViewModels.
 */
@Composable
fun SessionViewModelScope(
    userId: String,
    content: @Composable () -> Unit
) {
    val owner = remember(userId) {
        SessionViewModelStoreOwner()
    }

    DisposableEffect(owner) {
        onDispose {
            owner.clear()
        }
    }

    CompositionLocalProvider(
        LocalViewModelStoreOwner provides owner
    ) {
        content()
    }
}