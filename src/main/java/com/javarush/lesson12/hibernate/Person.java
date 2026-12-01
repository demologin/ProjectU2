package com.javarush.lesson12.hibernate;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Type;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
@ToString
// v3 @Convert(converter=PasswordConverter.class, attributeName = "password")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String login;

//  v1  @Convert(converter = PasswordConverter.class, disableConversion = true)
    @Type(value = PasswordType.class) //v4
    Password password;



}
