package com.javarush.quest.controller;

import com.javarush.quest.config.annotation.Servlet;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.BaseServlet;
import com.javarush.quest.controller.base.Response;
import jakarta.servlet.http.HttpServletRequest;

/**
 * Handles user logout requests by invalidating the current HTTP session.
 */
@Servlet(Url.LOGOUT)
public class LogoutServlet extends BaseServlet {

    @Override
    protected Response handleGet(HttpServletRequest request) {
        request.getSession().invalidate();
        return Response.redirect(Url.LOGIN);
    }
}
