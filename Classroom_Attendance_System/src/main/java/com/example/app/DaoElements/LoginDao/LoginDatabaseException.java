package com.example.app.DaoElements.LoginDao;

import java.sql.SQLException;

public class LoginDatabaseException extends RuntimeException {
    public LoginDatabaseException(String message, SQLException cause) {
        super(message, cause);
    }
}
