//
//  GoogleSignInManager.swift
//  iosApp
//
//  Created by Angela Milosheska on 29/10/2026.
//


import Foundation
import FirebaseCore
import UIKit
import GoogleSignIn

/// Handles Google Sign-In on iOS using the GoogleSignIn SDK.
final class GoogleSignInManager {

    /// Starts the Google Sign-In flow and retrieves Google authentication tokens.
    ///
    /// - Parameters:
    ///   - onStarted: Called when the sign-in process starts.
    ///   - onSuccess: Called with the Google ID token and optional access token.
    ///   - onCancelled: Called when the USER cancels sign-in.
    ///   - onError: Called with an error message if sign-in fails.
    func getGoogleIdToken(
        onStarted: @escaping () -> Void,
        onSuccess: @escaping (String, String?) -> Void,
        onCancelled: @escaping () -> Void,
        onError: @escaping (String) -> Void
    ) {
        guard let clientID = FirebaseApp.app()?.options.clientID else {
            onError("Missing Google client ID.")
            return
        }

        guard let controller = Self.presentingViewController() else {
            onError("Unable to present Google Sign-In.")
            return
        }

        GIDSignIn.sharedInstance.configuration =
            GIDConfiguration(clientID: clientID)

        onStarted()

        GIDSignIn.sharedInstance.signIn(
            withPresenting: controller
        ) { result, error in

            if let error = error {
                let nsError = error as NSError

                if nsError.domain == kGIDSignInErrorDomain &&
                    nsError.code == GIDSignInError.Code.canceled.rawValue {
                    onCancelled()
                } else {
                    onError(error.localizedDescription)
                }
                return
            }

            guard let user = result?.user,
                  let idToken = user.idToken?.tokenString else {
                onError("Google did not return an ID token.")
                return
            }

            onSuccess(
                idToken,
                user.accessToken.tokenString
            )
        }
    }

    private static func presentingViewController() -> UIViewController? {
        let scene = UIApplication.shared.connectedScenes
            .compactMap { $0 as? UIWindowScene }
            .first { $0.activationState == .foregroundActive }

        var controller = scene?.windows
            .first(where: { $0.isKeyWindow })?
            .rootViewController

        while let presented = controller?.presentedViewController {
            controller = presented
        }

        return controller
    }
}
