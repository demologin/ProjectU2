package com.javarush.lesson12.hibernate;

import jakarta.persistence.Convert;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Password {

    String password;

    @Override
    public String toString() {
        return "<" + password + '>';
    }
}
