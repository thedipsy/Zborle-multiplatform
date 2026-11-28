package mk.ukim.finki.zborle.core.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import mk.ukim.finki.zborle.core.data.local.createIosDataStore
import mk.ukim.finki.zborle.notifications.IosNotificationRepository
import mk.ukim.finki.zborle.notifications.domain.NotificationRepository
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module

/**
 * Provides iOS-specific dependencies for dependency injection.
 *
 * Creates and remembers a Koin module containing a singleton DataStore
 * instance initialized with the iOS application documents directory.
 *
 * @return The iOS-specific Koin module.
 */
@Composable
actual fun platformModule(): Module =
    remember {
        module {
            single(named("gameDataStore")) {
                createIosDataStore()
            }
            single<NotificationRepository> {
                IosNotificationRepository()
            }
        }
    }