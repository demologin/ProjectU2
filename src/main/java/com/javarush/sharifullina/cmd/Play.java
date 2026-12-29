package com.javarush.sharifullina.cmd;

import com.javarush.sharifullina.entity.*;
import com.javarush.sharifullina.exception.AppException;
import com.javarush.sharifullina.service.QuestService;
import com.javarush.sharifullina.service.UserService;
import com.javarush.sharifullina.utils.Go;
import com.javarush.sharifullina.utils.HelperRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Play implements Command {
    private final QuestService questService;
    private final UserService userService;

    public Play(QuestService questService, UserService userService) {
        this.userService = userService;
        this.questService = questService;
    }

    @Override
    public String doGet(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Long userId = (Long) session.getAttribute("userId");
        Game game = (Game) session.getAttribute("game");

        try {
            Long questId = getValidQuestId(request, session);
            if (questId == null && game == null) {
                return redirectHomeWithError(request, "Выберите квест", "Квест не выбран");
            }
            if (questId != null) {
                Quest quest = findQuestOrThrow(questId);
                game = resolveGameForUserOrGuest(quest, userId, session);
            }
        } catch (AppException e) {
            HelperRequest.setError(request, e.getMessage());
            log.info(e.getMessage());
            return "redirect:" + Go.HOME;
        }

        updateViewAttributes(request, session, game);
        return Go.PLAY;
    }

    private Quest findQuestOrThrow(Long questId) {
        return questService.get(questId)
                .orElseThrow(() -> new AppException("Квеста с id = " + questId + " не существует"));
    }

    private Game resolveGameForUserOrGuest(Quest quest, Long userId, HttpSession session) {
        if (userId == null) {
            return new Game(quest);
        }
        User enteredUser = userService.getUser(userId);
        if (enteredUser == null) {
            session.invalidate();
            throw new AppException("Игрока с id = " + userId + " не существует");
        }
        return enteredUser.getGameMap()
                .computeIfAbsent(quest, Game::new);
    }

    private void updateViewAttributes(HttpServletRequest request, HttpSession session, Game game) {
        session.setAttribute("game", game);
        request.setAttribute("question", game.getCurrentQuestion());
        request.setAttribute("statement", game.getStatement());
    }

    private String redirectHomeWithError(HttpServletRequest request, String userMessage, String logMessage) {
        HelperRequest.setError(request, userMessage);
        log.info(logMessage);
        return "redirect:" + Go.HOME;
    }

    @Override
    public String doPost(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Game game = (Game) session.getAttribute("game");

        if (game == null) {
            HelperRequest.setError(request, "Нет сохраненной игры");
            log.info("Нет сохраненной игры");
            return "redirect:" + Go.HOME;
        }
        Quest quest = game.getQuest();
        Statement statement = game.getStatement();
        Long userId = (Long) session.getAttribute("userId");
        session.removeAttribute("questId");
        if (statement == Statement.PLAY) {
            String nextQuestionIdStr = request.getParameter("nextQuestionId");
            if (nextQuestionIdStr != null && !nextQuestionIdStr.isEmpty()) {
                try {
                    Long nextQuestionId = Long.parseLong(nextQuestionIdStr);
                    game.setCurrentQuestionId(nextQuestionId);
                } catch (NumberFormatException e) {
                    HelperRequest.setError(request, "Что-то пошло не так");
                    log.error(e.getMessage());
                    return "redirect:" +  Go.HOME;
                }
            }
            game.updateStatement();
            if (userId != null) {
                User enteredUser = userService.getUser(userId);
                if (enteredUser == null) {
                    request.getSession().invalidate();
                    HelperRequest.setError(request, "Игрока с id = " + userId + " не существует");
                    log.warn("Игрока с id = {} не существует (удалён во время игры)", userId);
                    return "redirect:" + Go.HOME;
                }
                statement = game.getStatement();
                if (statement == Statement.WIN || statement == Statement.LOOSE) {
                    enteredUser.finishRound(quest, statement == Statement.WIN);
                } else {
                    enteredUser.getGameMap().put(quest, game);
                }
            }
        } else {
            session.setAttribute("questId", quest.getId());
        }
        return "redirect:" + Go.PLAY;
    }

    private Long getValidQuestId(HttpServletRequest request, HttpSession session) {
        String questIdReq = request.getParameter("questId");
        if (questIdReq != null && !questIdReq.isEmpty()) {
            try {
                return Long.parseLong(questIdReq);
            } catch (NumberFormatException e) {
                throw new AppException("Некорректный формат questId: " + questIdReq, e);
            }
        }
        Object sessionAttr = session.getAttribute("questId");
        return (sessionAttr instanceof Long) ? (Long) sessionAttr : null;
    }
}




































