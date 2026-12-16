package com.istovb.quest.controller;

import com.istovb.quest.model.*;
import com.istovb.quest.util.Constants;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {
    private final QuestEngine engine = new QuestEngine();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        String step = (String) session.getAttribute(Constants.CURRENT_STEP);
        if (step == null || !engine.isFinal(step)) {
            resp.sendRedirect("game");
            return;
        }

        PageData data = new PageData();
        data.setPlayerName((String) session.getAttribute(Constants.PLAYER_NAME));
        data.setResultText(engine.getResultText(step));

        int gamesPlayed = (int) session.getAttribute(Constants.GAMES_PLAYED);
        gamesPlayed++;
        session.setAttribute(Constants.GAMES_PLAYED, gamesPlayed);
        data.setGamesPlayed(gamesPlayed);
        data.setIsWin(engine.isWin(step));

        req.setAttribute("pageData", data);
        req.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(req, resp);
    }
}
