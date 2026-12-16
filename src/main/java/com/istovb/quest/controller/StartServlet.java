package com.istovb.quest.controller;

import com.istovb.quest.model.QuestEngine;
import com.istovb.quest.util.Constants;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/start")
public class StartServlet extends HttpServlet {
    private final QuestEngine engine = new QuestEngine();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/welcome.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String playerName = req.getParameter("playerName");
        HttpSession session = req.getSession();
        session.setAttribute(Constants.PLAYER_NAME, playerName != null && !playerName.isBlank() ? playerName.trim() : "Игрок");
        session.setAttribute(Constants.GAMES_PLAYED, 0);
        session.setAttribute(Constants.CURRENT_STEP, QuestEngine.START);
        session.setAttribute(Constants.QUEST_ENGINE, engine);
        resp.sendRedirect("game");
    }
}
