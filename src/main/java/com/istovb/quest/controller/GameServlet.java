package com.istovb.quest.controller;

import com.istovb.quest.model.*;
import com.istovb.quest.util.Constants;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/game")
public class GameServlet extends HttpServlet {
    private final QuestEngine engine = new QuestEngine();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        String step = (String) session.getAttribute(Constants.CURRENT_STEP);
        if (step == null) {
            // Игрок пришёл напрямую, минуя /start
            session.setAttribute(Constants.CURRENT_STEP, QuestEngine.START);
            session.setAttribute(Constants.GAMES_PLAYED, 0);
            step = QuestEngine.START;
        }

        if (engine.isFinal(step)) {
            resp.sendRedirect("result");
            return;
        }

        PageData data = new PageData();
        data.setPlayerName((String) session.getAttribute(Constants.PLAYER_NAME));
        data.setQuestionText(engine.getQuestionText(step));
        data.setLeftOption(engine.getLeftOption(step));
        data.setRightOption(engine.getRightOption(step));

        req.setAttribute("pageData", data);
        req.getRequestDispatcher("/WEB-INF/jsp/question.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        String answer = req.getParameter("answer");
        String currentStep = (String) session.getAttribute(Constants.CURRENT_STEP);
        if (currentStep == null) currentStep = QuestEngine.START;

        String nextStep = engine.getNextStep(currentStep, answer);
        if (nextStep == null) {
            // Незнакомый или пустой ответ — остаёмся на текущем шаге
            resp.sendRedirect("game");
            return;
        }

        session.setAttribute(Constants.CURRENT_STEP, nextStep);

        // Счётчик растёт один раз — в момент попадания на финал,
        // а не при каждом обновлении страницы результата
        if (engine.isFinal(nextStep)) {
            Integer gamesPlayed = (Integer) session.getAttribute(Constants.GAMES_PLAYED);
            session.setAttribute(Constants.GAMES_PLAYED, gamesPlayed == null ? 1 : gamesPlayed + 1);
        }

        resp.sendRedirect("game");
    }
}
