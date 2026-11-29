package com.example.app.Model.LoginComponents;

import java.util.Optional;

public record LoginResult(Optional<User> user, Status status) {
    public enum Status {
        SUCCESS,
        MISSING_EMAIL,
        MISSING_PASSWORD,
        INVALID_CREDENTIALS,
        NETWORK_ERROR,
        DATABASE_ERROR
    }

    public static LoginResult success(User user) {
        return new LoginResult(Optional.of(user), Status.SUCCESS);
    }

    public static LoginResult failure(Status status) {
        return new LoginResult(Optional.empty(), status);
    }
}
