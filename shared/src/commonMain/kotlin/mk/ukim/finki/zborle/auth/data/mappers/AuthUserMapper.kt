package mk.ukim.finki.zborle.auth.data.mappers

import dev.gitlive.firebase.auth.FirebaseUser
import mk.ukim.finki.zborle.auth.domain.models.AuthUser

/**
 * Maps [FirebaseUser] to domain [AuthUser] models.
 */
class AuthUserMapper {

    /**
     * Converts a [FirebaseUser] into a domain user model.
     *
     * @param dto [FirebaseUser] containing authentication data.
     * @return An [AuthUser] containing the mapped user information.
     */
    fun fromDto(dto: FirebaseUser) =
        AuthUser(
            uid = dto.uid,
            email = dto.email,
            displayName = dto.displayName,
            isEmailVerified = dto.isEmailVerified,
        )
}
