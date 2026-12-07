package com.javarush.zimina.cmd;

import com.javarush.zimina.service.UserService;
import com.javarush.zimina.util.Go;
import com.javarush.zimina.util.Key;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

import java.nio.charset.StandardCharsets;

@Slf4j
public class Signup implements Command{
    private final UserService userService;

    public Signup(UserService userService) {
        this.userService = userService;
    }

    @Override
    public String doPost(HttpServletRequest request) {
        String login = request.getParameter(Key.LOGIN);
        String password = request.getParameter(Key.PASSWORD);
        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            return Go.SIGNUP + "?error=empty";
        }
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            log.info("Signup rejected because password exceeds 72 UTF-8 bytes");
            return Go.SIGNUP + "?error=passwordTooLong";
        }
        if(userService.register(login, password)){
            return Go.LOGIN;
        }
        return Go.SIGNUP + "?error=taken";
    }
}
