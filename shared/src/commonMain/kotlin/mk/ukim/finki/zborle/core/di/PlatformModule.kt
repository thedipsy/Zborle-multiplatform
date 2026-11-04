package mk.ukim.finki.zborle.core.di

import androidx.compose.runtime.Composable
import org.koin.core.module.Module

/**
 * Provides platform-specific dependencies for dependency injection.
 *
 * Expects each platform to supply a Koin module containing
 * dependencies initialized using platform-specific implementations.
 *
 * @return The platform-specific Koin module.
 */
@Composable
expect fun platformModule(): Module