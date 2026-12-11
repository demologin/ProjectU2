package com.javarush.quest.exception.impl;

import com.javarush.quest.exception.AppException;

import java.net.HttpURLConnection;

import static com.javarush.quest.exception.ErrorMessage.*;

/**
 * Thrown when a requested domain entity cannot be found in the repository.
 */
public class EntityNotFoundException extends AppException {

    public EntityNotFoundException(String message) {
        super(message, HttpURLConnection.HTTP_NOT_FOUND, RESOURCE_NOT_FOUND);
    }

    /**
     * Creates a formatted {@code EntityNotFoundException} for the specified entity class.
     *
     * @param type the class of the missing entity
     * @return a new {@code EntityNotFoundException} instance with a standardized message
     */
    public static EntityNotFoundException of(Class<?> type) {
        return new EntityNotFoundException(
                String.format(ENTITY_NOT_FOUND, type.getSimpleName())
        );
    }
}
