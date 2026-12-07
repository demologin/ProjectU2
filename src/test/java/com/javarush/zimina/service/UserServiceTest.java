package com.javarush.zimina.service;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.javarush.zimina.entity.User;
import com.javarush.zimina.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(new UserRepository());
    }

    @Test
    void registerNewLoginReturnsTrue() {
        assertTrue(userService.register("maria", "secret"));
    }

    @Test
    void registerTakenLoginReturnsFalse() {
        userService.register("maria", "secret");

        assertFalse(userService.register("maria", "other"));
    }

    @Test
    void registeredUserCanLogin() {
        userService.register("maria", "secret");

        User user = userService.login("maria", "secret");

        assertNotNull(user);
        assertNotEquals("secret", user.getPassword());
        assertEquals("maria", user.getLogin());
    }

    @Test
    void loginWithWrongPasswordReturnsNull() {
        userService.register("maria", "secret");

        assertNull(userService.login("maria", "wrong"));
    }

    @Test
    void loginUnknownUserReturnsNull() {
        assertNull(userService.login("nobody", "secret"));
    }

    @Test
    void registeredUserGetsId() {
        userService.register("maria", "secret");

        User user = userService.login("maria", "secret");

        assertNotNull(user.getId());
    }
    @Test
    void demoAdminCanLogin() {
        assertNotNull(userService.login("Anna", "123"));
        assertNotNull(userService.login("Ilon", "Qwerty"));
        assertNotNull(userService.login("Daniel", "321"));
    }
}