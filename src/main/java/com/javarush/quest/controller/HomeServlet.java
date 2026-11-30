package com.javarush.quest.controller;

import com.javarush.quest.config.annotation.Servlet;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.BaseServlet;
import com.javarush.quest.controller.base.Response;
import com.javarush.quest.service.QuestService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

/**
 * Handles requests to the application home page by loading all available quests for display.
 */
@Servlet(Url.ROOT)
@RequiredArgsConstructor
public class HomeServlet extends BaseServlet {
    private final QuestService questService;

    @Override
    protected Response handleGet(HttpServletRequest request) {
        request.setAttribute(Key.QUESTS, questService.getQuests());
        return Response.view();
    }
}
