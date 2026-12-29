package com.javarush.sharifullina.utils;

import com.javarush.sharifullina.entity.Answer;
import com.javarush.sharifullina.entity.Quest;
import com.javarush.sharifullina.entity.Question;
import com.javarush.sharifullina.entity.Statement;
import com.javarush.sharifullina.exception.CreateGameException;

import java.util.List;
import java.util.Map;

public class QuestValidator {

    public void validate(Quest quest) {
        Map<Long, Question> questions = quest.getQuestions();
        if (questions == null || questions.isEmpty()) {
            throw new CreateGameException("Квест '" + quest.getName() + "' должен содержать вопросы");
        }

        boolean hasWin = false;
        boolean hasLose = false;

        for (Question question : questions.values()) {
            Statement state = question.getStatement();

            if (state == Statement.WIN) {
                hasWin = true;
                continue;
            }
            if (state == Statement.LOOSE) {
                hasLose = true;
                continue;
            }

            validateQuestionAnswers(quest.getName(), question, questions);
        }

        if (!hasWin) {
            throw new CreateGameException("В квесте '" + quest.getName() + "' отсутствует победа.");
        }
        if (!hasLose) {
            throw new CreateGameException("В квесте '" + quest.getName() + "' отсутствует поражение.");
        }
    }

    private void validateQuestionAnswers(String questName, Question question, Map<Long, Question> allQuestions) {
        List<Answer> answers = question.getAnswers();
        if (answers == null || answers.size() < 2) {
            throw new CreateGameException("Квест '" + questName + "': вопрос id = " + question.getId() + " должен иметь минимум 2 ответа.");
        }

        for (Answer answer : answers) {
            Long nextId = answer.getNextId();
            if (nextId == null || !allQuestions.containsKey(nextId)) {
                throw new CreateGameException(
                        "Квест '" + questName + "': ответ '" + answer.getAnswer() + "' в вопросе id=" + question.getId() +
                                " ссылается на несуществующий вопрос с id=" + nextId
                );
            }
        }
    }
}
