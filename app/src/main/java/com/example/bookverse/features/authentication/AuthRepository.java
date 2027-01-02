package com.example.bookverse.features.authentication;



import androidx.annotation.NonNull;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;


public class AuthRepository {

    public interface AuthCallback {
        void onSuccess(FirebaseUser user);
        void onError(String message);
    }

    private final FirebaseAuth firebaseAuth;

    public AuthRepository() {
        firebaseAuth = FirebaseAuth.getInstance();
    }

    public void register(String name, String email, String password, AuthCallback callback) {

        firebaseAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {
                        callback.onError(getErrorMessage(task.getException()));
                        return;
                    }

                    FirebaseUser user = firebaseAuth.getCurrentUser();

                    if (user == null) {
                        callback.onError("Account created, but user information is unavailable.");
                        return;
                    }

                    UserProfileChangeRequest profileUpdates = new UserProfileChangeRequest.Builder().setDisplayName(name).build();

                    user.updateProfile(profileUpdates).addOnCompleteListener(profileTask -> {

                                if (!profileTask.isSuccessful()) {
                                    callback.onError(getErrorMessage(profileTask.getException()));
                                    return;
                                }

                                user.sendEmailVerification().addOnCompleteListener(verificationTask -> {

                                            if (verificationTask.isSuccessful()) {
                                                callback.onSuccess(user);
                                            } else {
                                                callback.onError(getErrorMessage(verificationTask.getException()));
                                            }
                                        });
                            });
                });
    }

    public void login(String email, String password, AuthCallback callback) {

        firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {
                        callback.onError(getErrorMessage(task.getException()));
                        return;
                    }

                    FirebaseUser user = firebaseAuth.getCurrentUser();

                    if (user == null) {
                        callback.onError("Unable to retrieve your account.");
                        return;
                    }

                    user.reload().addOnCompleteListener(reloadTask -> {

                        if (!reloadTask.isSuccessful()) {
                            callback.onError("Unable to check your account. Try again.");
                            return;
                        }

                        FirebaseUser refreshedUser = firebaseAuth.getCurrentUser();

                        if (refreshedUser != null && refreshedUser.isEmailVerified()) {
                            callback.onSuccess(refreshedUser);
                        } else {
                            firebaseAuth.signOut();
                            callback.onError(
                                    "Please verify your email before logging in."
                            );
                        }
                    });
                });
    }

    public void resendVerificationEmail(AuthCallback callback) {

        FirebaseUser user = firebaseAuth.getCurrentUser();

        if (user == null) {
            callback.onError("No account is currently signed in.");
            return;
        }

        user.sendEmailVerification().addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {
                        callback.onSuccess(user);
                    } else {
                        callback.onError(getErrorMessage(task.getException()));
                    }
                });
    }

    public void reloadAndCheckVerification(AuthCallback callback) {

        FirebaseUser user = firebaseAuth.getCurrentUser();

        if (user == null) {
            callback.onError("No account is currently signed in.");
            return;
        }

        user.reload().addOnCompleteListener(task -> {

            if (!task.isSuccessful()) {
                callback.onError("Unable to refresh account status.");
                return;
            }

            FirebaseUser refreshedUser = firebaseAuth.getCurrentUser();

            if (refreshedUser != null && refreshedUser.isEmailVerified()) {
                callback.onSuccess(refreshedUser);
            } else {
                callback.onError("Your email has not been verified yet.");
            }
        });
    }

    public void sendPasswordResetEmail(String email, AuthCallback callback) {

        firebaseAuth.sendPasswordResetEmail(email).addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {
                        callback.onSuccess(null);
                    } else {
                        callback.onError(getErrorMessage(task.getException()));
                    }
                });
    }

    public void logout() {
        firebaseAuth.signOut();
    }

    public FirebaseUser getCurrentUser() {
        return firebaseAuth.getCurrentUser();
    }

    private String getErrorMessage(Exception exception) {

        if (exception == null || exception.getMessage() == null) {
            return "Something went wrong. Please try again.";
        }

        return exception.getMessage();
    }
}
