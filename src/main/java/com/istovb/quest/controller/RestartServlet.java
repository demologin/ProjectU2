package com.istovb.quest.controller;

import com.istovb.quest.model.QuestEngine;   // <-- добавлен импорт
import com.istovb.quest.util.Constants;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/restart")
public class RestartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        session.setAttribute(Constants.CURRENT_STEP, QuestEngine.START);
        resp.sendRedirect("game");
    }
}