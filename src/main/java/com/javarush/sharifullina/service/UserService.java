package com.javarush.sharifullina.service;

import com.javarush.sharifullina.entity.Role;
import com.javarush.sharifullina.entity.User;
import com.javarush.sharifullina.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

import java.util.Collection;
import java.util.Comparator;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Collection<User> getAll() {
        return userRepository.getAll();
    }

    public Collection<User> getSortedLimit(int limit) {
            Collection<User> users = userRepository.getAll();

            return users.stream()
                    .sorted(Comparator.comparingInt(User::getScore).reversed())
                    .limit(limit)
                    .toList();
    }

    public User getUser(long id) {
        return userRepository.get(id).orElse(null);
    }

    public User getUser(String login, String rawPassword) {
        if (login == null || rawPassword == null) {
            return null;
        }
        User userPattern = User.builder().login(login).build();
        User user = userRepository.find(userPattern).findAny().orElse(null);
        if (user != null && BCrypt.checkpw(rawPassword, user.getPassword())) {
            return user;
        }
        return null;
    }

    public boolean existsByLogin(String login) {
        User userPattern = User.builder().login(login).build();
        return userRepository.find(userPattern).findAny().isPresent();
    }


    public Long createUser(String login, String rawPassword, Role role, int score) {
        String hashedPassword = BCrypt.hashpw(rawPassword, BCrypt.gensalt());

        User user = User.builder()
                .login(login)
                .password(hashedPassword)
                .role(role)
                .score(score)
                .build();

        return userRepository.create(user);
    }

    public Long createUser(String login, String rawPassword) {
        String hashedPassword = BCrypt.hashpw(rawPassword, BCrypt.gensalt());

        User user = User.builder()
                .login(login)
                .password(hashedPassword)
                .role(Role.USER)
                .build();

        return userRepository.create(user);
    }

    public Long createUser(User user) {
        return userRepository.create(user);
    }

    public void deleteUser(User user) {
        userRepository.delete(user);
    }

    public void updateUser(User user) {
        userRepository.update(user);
    }
}





























