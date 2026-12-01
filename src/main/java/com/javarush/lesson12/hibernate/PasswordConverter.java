package com.javarush.lesson12.hibernate;

import jakarta.persistence.AttributeConverter;

public class PasswordConverter implements AttributeConverter<Password, String> {
    @Override
    public String convertToDatabaseColumn(Password attribute) {
        return
                attribute == null
                        ? null
                        : new StringBuilder(attribute.getPassword()).reverse().toString();
    }

    @Override
    public Password convertToEntityAttribute(String dbData) {
        return dbData == null
                ? null
                : Password.builder().password(new StringBuilder(dbData).reverse().toString()).build();
    }
}
