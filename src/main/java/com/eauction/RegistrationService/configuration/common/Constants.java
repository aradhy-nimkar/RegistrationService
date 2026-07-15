package com.eauction.RegistrationService.configuration.common;

import java.security.PublicKey;

public class Constants {

    public interface STATUS {
        String PENDING = "P";
        String APPROVED = "A";
        String Active = "T";
    }

    public interface ERROR_CODES{
        long NO_ERROR = 200000;
        long TRANSACTION_FAILED = 101;
        long UserAlreadyExists = 409;
    }

    public interface ERROR_MESSAGE{
        String USER_ALREADY_WITH_MOBILE_NUMBER = "USER ALREADY EXIST WITH MOBILE NUMBER";
        String USER_ALREADY_WITH_EMAIL_ID = "USER ALREADY EXIST WITH EMAIL ID";
    }
}
