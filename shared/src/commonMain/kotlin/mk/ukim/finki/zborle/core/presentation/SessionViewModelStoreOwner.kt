package mk.ukim.finki.zborle.core.presentation

import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner

/**
 * Provides a ViewModelStore scoped to a session.
 *
 * Allows ViewModels to persist throughout the session and be cleared when it ends.
 */
class SessionViewModelStoreOwner : ViewModelStoreOwner {

    override val viewModelStore = ViewModelStore()

    /**
     * Clears all ViewModels associated with the session.
     */
    fun clear() {
        viewModelStore.clear()
    }
}