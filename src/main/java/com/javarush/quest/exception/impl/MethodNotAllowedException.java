package com.javarush.quest.exception.impl;

import com.javarush.quest.exception.AppException;

import java.net.HttpURLConnection;

import static com.javarush.quest.exception.ErrorMessage.*;

public class MethodNotAllowedException extends AppException {

    public MethodNotAllowedException(String message) {
        super(message, HttpURLConnection.HTTP_BAD_METHOD, METHOD_NOT_ALLOWED);
    }
}
