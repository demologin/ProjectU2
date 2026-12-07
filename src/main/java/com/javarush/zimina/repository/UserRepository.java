package com.javarush.zimina.repository;

import com.javarush.zimina.entity.Role;
import com.javarush.zimina.entity.User;

public class UserRepository extends BaseRepository<User> {

    public UserRepository() {
        save(new User(null, "Anna", "$2a$12$3fKPLxjuQd.WYgCfuHXnmuJawNkoGxcoYUFOW3OexOKYvS6kfVZ8e", Role.ADMIN));
        save(new User(null, "Ilon", "$2a$12$9GThPumqzympewoCArmIGORwv05zY50gu1Ls0F/fVbrCIl2HEr5/q", Role.USER));
        save(new User(null, "Daniel", "$2a$12$Nj7htrjCQ/9iw7.yHyqL5.X53O2MK/xol19I7v4vtaebXa.6IBrgG", Role.USER));
    }

    public User findByLogin(String login) {
        for (User user : findAll()) {
            if (user.getLogin().equals(login)) {
                return user;
            }
        }
        return null;
    }
}