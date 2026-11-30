package com.javarush.quest.controller;

import com.javarush.quest.config.annotation.Servlet;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.BaseServlet;
import com.javarush.quest.controller.base.Response;
import com.javarush.quest.controller.base.Response.Redirect;
import com.javarush.quest.entity.User;
import com.javarush.quest.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

/**
 * Handles new user registration requests and automatically logs in newly created users.
 */
@Servlet(Url.SIGNUP)
@RequiredArgsConstructor
public class SignupServlet extends BaseServlet {
    private final UserService userService;

    @Override
    protected Redirect handlePost(HttpServletRequest request) {
        String login = request.getParameter(Key.LOGIN);
        String password = request.getParameter(Key.PASSWORD);
        User user = userService.createUser(login, password);

        request.getSession().setAttribute(Key.USER, user);
        return Response.redirect(Url.PROFILE).withParam(Key.ID, user.getId());
    }
}
