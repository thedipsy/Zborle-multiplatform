//
//  GoogleSignInHandler.swift
//  iosApp
//
//  Created by Angela Milosheska on 29/10/2026.
//

import Foundation
import Shared

/// Bridges the shared Kotlin Google Sign-In interface with the native iOS implementation.
final class GoogleSignInHandler: NSObject, IGoogleSignInHandler {

    private let manager = GoogleSignInManager()

    /// Starts the Google Sign-In flow.
    /// - Parameters:
    ///   - onStarted: Called when the sign-in process starts.
    ///   - onSuccess: Called with the Google ID token and optional access token.
    ///   - onCancelled: Called when the user cancels sign-in.
    ///   - onError: Called with an error message if sign-in fails.
    func getGoogleIdToken(
        onStarted: @escaping () -> Void,
        onSuccess: @escaping (String, String?) -> Void,
        onCancelled: @escaping () -> Void,
        onError: @escaping (String) -> Void
    ) {
        manager.getGoogleIdToken(
            onStarted: onStarted,
            onSuccess: onSuccess,
            onCancelled: onCancelled,
            onError: onError
        )
    }
}
