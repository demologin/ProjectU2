package com.javarush.sharifullina.utils;

import com.javarush.sharifullina.entity.Answer;
import com.javarush.sharifullina.entity.Quest;
import com.javarush.sharifullina.entity.Question;
import com.javarush.sharifullina.entity.Statement;
import com.javarush.sharifullina.exception.CreateGameException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuestValidatorTest {

    private final QuestValidator validator = new QuestValidator();

    @Test
    void validateShouldPassWhenQuestIsValid() {
        Quest quest = createValidQuest();
        assertDoesNotThrow(() -> validator.validate(quest));
    }

    @Test
    void validateShouldThrowWhenQuestionsAreEmpty() {
        Quest quest = new Quest();
        quest.setName("Пустой квест");
        assertThrows(CreateGameException.class, () -> validator.validate(quest));
    }

    @Test
    void validateShouldThrowWhenWinIsMissing() {
        Quest quest = createValidQuest();
        quest.getQuestions().remove(2L); // удаляем узел победы
        // поправим ссылку ответа, чтобы тест упал именно из-за отсутствия победы, а не битой ссылки
        quest.getAnswers(1L).get(0).setNextId(3L);

        assertThrows(CreateGameException.class, () -> validator.validate(quest));
    }

    @Test
    void validateShouldThrowWhenLoseIsMissing() {
        Quest quest = createValidQuest();
        quest.getQuestions().remove(3L); // удаляем узел поражения
        quest.getAnswers(1L).get(1).setNextId(2L);

        assertThrows(CreateGameException.class, () -> validator.validate(quest));
    }

    @Test
    void validateShouldThrowWhenQuestionHasLessThanTwoAnswers() {
        Quest quest = createValidQuest();
        quest.getAnswers(1L).remove(1); // оставляем только 1 ответ

        assertThrows(CreateGameException.class, () -> validator.validate(quest));
    }

    @Test
    void validateShouldThrowWhenAnswerPointsToNonExistentQuestion() {
        Quest quest = createValidQuest();
        quest.getAnswers(1L).get(0).setNextId(999L); // несуществующий ID

        assertThrows(CreateGameException.class, () -> validator.validate(quest));
    }

    // Вспомогательный метод для создания эталонного валидного квеста
    private Quest createValidQuest() {
        Quest quest = new Quest();
        quest.setName("Тестовый квест");

        Question q1 = new Question(1L, "Вопрос");
        q1.setStatement(Statement.PLAY);

        Answer a1 = new Answer();
        a1.setAnswer("К победе");
        a1.setNextId(2L);

        Answer a2 = new Answer();
        a2.setAnswer("К поражению");
        a2.setNextId(3L);

        q1.getAnswers().add(a1);
        q1.getAnswers().add(a2);

        Question win = new Question(2L, "Победа");
        win.setStatement(Statement.WIN);

        Question lose = new Question(3L, "Поражение");
        lose.setStatement(Statement.LOOSE);

        quest.getQuestions().put(1L, q1);
        quest.getQuestions().put(2L, win);
        quest.getQuestions().put(3L, lose);
        return quest;
    }
}
