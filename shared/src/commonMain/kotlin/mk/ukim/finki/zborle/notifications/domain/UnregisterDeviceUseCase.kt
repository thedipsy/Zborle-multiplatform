package mk.ukim.finki.zborle.notifications.domain

import mk.ukim.finki.zborle.core.data.utils.safeCall

/**
 * Use case responsible for unregistering the current device from receiving push notifications.
 *
 * @property repository Repository used to manage device notification registration.
 */
class UnregisterDeviceUseCase(
    private val repository: NotificationRepository,
) {

    /**
     * Unregisters the current device from the backend.
     */
    suspend operator fun invoke() =
        safeCall {
            repository.unregisterDevice()
        }
}