package mk.ukim.finki.zborle.notifications

import mk.ukim.finki.zborle.notifications.domain.NotificationRepository

/**
 * iOS implementation of [NotificationRepository].
 *
 * Currently, provides no-op implementations of notification registration
 * and unregistration, as push notifications are only supported on Android.
 */
class IosNotificationRepository : NotificationRepository {

    /**
     * Does nothing because push notification registration is not implemented on iOS.
     */
    override suspend fun registerDevice() = Unit

    /**
     * Does nothing because push notification unregistration is not implemented on iOS.
     */
    override suspend fun unregisterDevice() = Unit
}