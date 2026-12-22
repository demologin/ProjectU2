package com.javarush.khmelov.service;

import com.javarush.khmelov.dto.UserTo;
import com.javarush.khmelov.entity.User;
import com.javarush.khmelov.exception.AppException;
import com.javarush.khmelov.mapping.Dto;
import com.javarush.khmelov.repository.Repository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

import java.util.Collection;
import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
@Transactional
public class UserService {

    private final Repository<User> userRepository;
    private final Dto dto;

    public void create(UserTo user) {
        User loginPattern = User.builder().login(user.getLogin()).build();
        if (userRepository.find(loginPattern).findAny().isEmpty()) {
            userRepository.create(dto.from(user));
        } else {
            throw new AppException("User with login " + user.getLogin() + " already exists");
        }
    }

    public void update(UserTo user) {
        userRepository.update(dto.from(user));
    }

    public void delete(UserTo user) {
        userRepository.delete(dto.from(user));
    }

    public Collection<UserTo> getAll() {
        return userRepository.getAll()
                .stream()
                .map(dto::from)
                .collect(Collectors.toList());
    }

    public Optional<UserTo> get(long id) {
        return Optional
                .ofNullable(userRepository.get(id))
                .map(dto::from);
    }

    public Optional<UserTo> get(String login, String password) {
        User patternUser = User
                .builder()
                .login(login)
                .password(password)
                .build();
        return userRepository
                .find(patternUser)
                .findAny()
                .map(dto::from);
    }
}
