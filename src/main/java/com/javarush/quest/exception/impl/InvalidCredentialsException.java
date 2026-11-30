package com.javarush.quest.exception.impl;

import com.javarush.quest.exception.AppException;

import java.net.HttpURLConnection;

import static com.javarush.quest.exception.ErrorMessage.*;

/**
 * Thrown when user authentication fails due to an unrecognized login or password.
 */
public class InvalidCredentialsException extends AppException {

    public InvalidCredentialsException(String message) {
        super(message, HttpURLConnection.HTTP_UNAUTHORIZED, UNAUTHORIZED);
    }
}
