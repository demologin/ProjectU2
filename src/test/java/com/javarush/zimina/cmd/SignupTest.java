package com.javarush.zimina.cmd;

import com.javarush.zimina.service.UserService;
import com.javarush.zimina.util.Key;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class SignupTest {


    @Test
    void rejectsPasswordLongerThan72Bytes() {
        HttpServletRequest request = mock(HttpServletRequest.class);
        UserService userService = mock(UserService.class);
        Signup signup = new Signup(userService);
        when(request.getParameter(Key.LOGIN)).thenReturn("maria");
        when(request.getParameter(Key.PASSWORD)).thenReturn("я".repeat(37));

        String redirect = signup.doPost(request);
    }
}

