package com.javarush.zimina.cmd;

import com.javarush.zimina.entity.GameState;
import com.javarush.zimina.entity.Question;
import com.javarush.zimina.entity.User;
import com.javarush.zimina.service.QuestService;
import com.javarush.zimina.util.Go;
import com.javarush.zimina.util.Key;
import jakarta.servlet.http.HttpServletRequest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EditQuest implements Command {
    private final QuestService questService;

    public EditQuest(QuestService questService) {
        this.questService = questService;
    }

    @Override
    public String doGet(HttpServletRequest request) {
        Long questId = findEditableQuestId(request);
        if (questId == null) {
            return Go.LIST_QUEST;
        }

        List<Question> questions = questService.getQuestions(questId);
        Map<Long, String> titles = new HashMap<>();
        for (Question question : questions) {
            titles.put(question.getId(), question.getTitle());
        }

        request.setAttribute(Key.QUEST, questService.getQuest(questId));
        request.setAttribute(Key.QUESTIONS, questions);
        request.setAttribute(Key.TITLES, titles);
        return getView();
    }

    @Override
    public String doPost(HttpServletRequest request) {
        Long questId = findEditableQuestId(request);
        if (questId == null) {
            return Go.LIST_QUEST;
        }

        String action = request.getParameter(Key.ACTION);
        String text = request.getParameter(Key.TEXT);

        switch (action) {
            case "deleteQuestion" -> {
                Long questionId = Long.valueOf(request.getParameter(Key.QUESTION_ID));
                questService.deleteQuestion(questId, questionId);
            }
            case "deleteAnswer" -> {
                Long questionId = Long.valueOf(request.getParameter(Key.QUESTION_ID));
                int answerIndex = Integer.parseInt(request.getParameter(Key.ANSWER));
                questService.deleteAnswer(questId, questionId, answerIndex);
            }
            case "answer" -> {
                Long questionId = Long.valueOf(request.getParameter(Key.QUESTION_ID));
                Long next = Long.valueOf(request.getParameter(Key.NEXT));
                if (text != null && !text.isBlank()) {
                    questService.addAnswer(questId, questionId, text.trim(), next);
                }
            }
            case "question" -> {
                String title = request.getParameter(Key.TITLE);
                String stateName = request.getParameter(Key.STATE);
                if (stateName == null) {
                    return Go.EDIT_QUEST + "?" + Key.QUEST_ID + "=" + questId;
                }
                GameState state;
                try {
                    state = GameState.valueOf(stateName);
                } catch (IllegalArgumentException e) {
                    return Go.EDIT_QUEST + "?" + Key.QUEST_ID + "=" + questId;
                }
                if (title != null && !title.isBlank()) {
                    questService.addQuestion(questId, title.trim(), text, state);
                }
            }
            case null, default -> {
            }
        }
        return Go.EDIT_QUEST + "?" + Key.QUEST_ID + "=" + questId;
    }

    private Long findEditableQuestId(HttpServletRequest request) {
        User user = (User) request.getSession().getAttribute(Key.USER);
        Long questId;
        try {
            questId = Long.valueOf(request.getParameter(Key.QUEST_ID));
        } catch (NumberFormatException e) {
            return null;
        }

        if (!questService.canEdit(questId, user)) {
            return null;
        }
        return questId;
    }
}