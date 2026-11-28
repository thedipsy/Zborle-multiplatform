package mk.ukim.finki.zborle.notifications.domain

/**
 * Defines the operations for managing the current device's registration
 * for push notifications.
 */
interface NotificationRepository {

    /**
     * Registers the current device with the backend to receive push notifications.
     */
    suspend fun registerDevice()

    /**
     * Unregisters the current device from push notifications on the backend.
     */
    suspend fun unregisterDevice()
}