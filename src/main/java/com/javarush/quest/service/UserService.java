package com.javarush.quest.service;

import com.javarush.quest.config.annotation.Component;
import com.javarush.quest.entity.User;
import com.javarush.quest.exception.impl.InvalidCredentialsException;
import com.javarush.quest.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import static com.javarush.quest.exception.ErrorMessage.*;

/**
 * Provides business operations for user authentication and registration.
 */
@Component
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User getUser(String login, String password) {
        return userRepository.findFirstBy(login, password)
                .orElseThrow(() -> new InvalidCredentialsException(INVALID_CREDENTIALS));
    }

    public void createUser(User user) {
        userRepository.save(user);
    }

    public User createUser(String login, String password) {
        User user = User.builder().login(login).password(password).build();
        return userRepository.save(user);
    }
}
