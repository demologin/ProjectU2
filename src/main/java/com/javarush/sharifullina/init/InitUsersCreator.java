package com.javarush.sharifullina.init;

import com.javarush.sharifullina.entity.Role;
import com.javarush.sharifullina.service.UserService;

public class InitUsersCreator {

    private final UserService userService;

    public InitUsersCreator(UserService userService) {
        this.userService = userService;
    }

    public void createUsers() {
        userService.createUser("Alisa", "qwerty", Role.USER, 15);
        userService.createUser("Bob", "", Role.GUEST, 5);
        userService.createUser("Carl", "admin", Role.ADMIN, 100);
        userService.createUser("Khmelov", "admin", Role.ADMIN, 3);
    }
}
