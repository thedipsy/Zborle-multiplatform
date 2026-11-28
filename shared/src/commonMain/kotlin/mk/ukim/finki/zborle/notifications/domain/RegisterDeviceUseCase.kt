package mk.ukim.finki.zborle.notifications.domain

import mk.ukim.finki.zborle.core.data.utils.safeCall

/**
 * Use case responsible for registering the current device to receive push notifications.
 *
 * @property repository Repository used to manage device notification registration.
 */
class RegisterDeviceUseCase(
    private val repository: NotificationRepository,
) {

    /**
     * Registers the current device with the backend.
     */
    suspend operator fun invoke() =
        safeCall {
            repository.registerDevice()
        }
}