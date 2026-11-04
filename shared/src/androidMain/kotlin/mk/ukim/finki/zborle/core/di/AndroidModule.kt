package mk.ukim.finki.zborle.core.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import mk.ukim.finki.zborle.core.data.local.createAndroidDataStore
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Provides Android-specific dependencies for dependency injection.
 *
 * Creates and remembers a Koin module containing a singleton DataStore
 * instance initialized with the application context.
 *
 * @return The Android-specific Koin module.
 */
@Composable
actual fun platformModule(): Module {
    val context = LocalContext.current.applicationContext

    return remember(context) {
        module {
            single {
                createAndroidDataStore(context)
            }
        }
    }
}